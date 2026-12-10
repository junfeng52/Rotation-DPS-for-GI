package com.github.junfeng52.rotationdpsforgi.calc

import com.github.junfeng52.rotationdpsforgi.enumerator.ArtifactType
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType
import com.github.junfeng52.rotationdpsforgi.model.ArtifactItem
import com.github.junfeng52.rotationdpsforgi.model.ArtifactTables
import com.github.junfeng52.rotationdpsforgi.model.Character
import com.github.junfeng52.rotationdpsforgi.model.GameData
import com.github.junfeng52.rotationdpsforgi.model.Inventory

/** Opciones del optimizador de builds. */
class OptConfig(
    val setFilter: String?, val minEr: Float, val minCr: Float, val minEm: Float,
    val pool: Int, val useOthers: Boolean, val topN: Int = 5
)

class OptBuild(val items: List<ArtifactItem>, val dps: Float)

class OptOutput(val builds: List<OptBuild>, val currentDps: Float, val evaluated: Long)

class SubstatPlan(val rolls: List<Pair<StatType, Int>>, val dps: Float, val baseDps: Float)
/**
object Optimizer {

    private class Cand(val item: ArtifactItem?, val vec: FloatArray, val setIdx: Int)
    private class Plan(val need: Int, val pools: Array<List<Cand>>) {
        val size: Long get() = pools.fold(1L) { a, p -> a * p.size }
    }

    /** Lee todo el estado de Compose en el hilo que llama; [Prepared.run] ya no toca estados. */
    fun prepare(c: Character, cfg: OptConfig): Prepared {
        val base = DamageCalculator.baseTotals(c)
        val bctx = DamageCalculator.baseCtx(c)
        val ectx = DamageCalculator.evalCtx(c)
        val hits = DamageCalculator.hitParams(c)
        val sets = GameData.sets
        val nSets = sets.size
        val idx = sets.withIndex().associate { it.value.name to it.index }
        val set2 = Array(nSets) { DamageCalculator.setTotals(c, sets[it].name, 2) }
        val set4 = Array(nSets) { DamageCalculator.setTotals(c, sets[it].name, 4) }
        val hasEffects = BooleanArray(nSets) { sets[it].twoPiece.isNotEmpty() || sets[it].fourPiece.isNotEmpty() }
        val current = DamageCalculator.calculate(c).dps

        val source = Inventory.items.filter { cfg.useOthers || it.location.isEmpty() || it.location == c.name }
        val slots = ArtifactType.entries
        val cands = slots.map { slot ->
            source.filter { it.slot == slot }.map { Cand(it, it.statVector(NSTAT), idx[it.set] ?: nSets) }
        }
        // puntuación individual: DPS con solo esa pieza
        val tmp = Totals()
        fun score(cd: Cand): Float {
            tmp.copyFrom(base); tmp.addVector(cd.vec)
            val fs = DamageCalculator.finalize(bctx, tmp)
            var t = 0f
            for (h in hits) t += DamageCalculator.damage(ectx, fs, h)
            return t
        }
        val scored = cands.map { list -> list.map { it to score(it) }.sortedByDescending { it.second } }
        val filler = Cand(null, FloatArray(NSTAT), nSets)
        fun pick(slot: Int, k: Int, pred: (Cand) -> Boolean = { true }): List<Cand> =
            scored[slot].filter { pred(it.first) }.take(k).map { it.first }

        val plans = mutableListOf<Plan>()
        val k = cfg.pool
        if (cfg.setFilter == null) {
            plans += Plan(-1, Array(5) { pick(it, k).ifEmpty { listOf(filler) } })
        }
        sets.forEachIndexed { s, set ->
            if (cfg.setFilter != null && cfg.setFilter != set.name) return@forEachIndexed
            if (cfg.setFilter == null && !hasEffects[s]) return@forEachIndexed
            val slotsWith = (0 until 5).count { sl -> cands[sl].any { it.setIdx == s } }
            if (slotsWith < 4) return@forEachIndexed
            val pools = Array(5) { sl ->
                val inSet = pick(sl, maxOf(4, k - 2)) { it.setIdx == s }
                val other = pick(sl, maxOf(2, k / 2)) { it.setIdx != s }
                (inSet + other).ifEmpty { listOf(filler) }
            }
            plans += Plan(s, pools)
        }
        return Prepared(base, bctx, ectx, hits, nSets, set2, set4, plans, cfg, current)
    }

    class Prepared internal constructor(
        private val base: Totals, private val bctx: BaseCtx, private val ectx: EvalCtx,
        private val hits: List<HitParams>, private val nSets: Int,
        private val set2: Array<Totals>, private val set4: Array<Totals>,
        private val plans: List<Any>, private val cfg: OptConfig, private val currentDps: Float
    ) {
        @Suppress("UNCHECKED_CAST")
        private val typed = plans as List<Plan>

        val totalCombos: Long get() = typed.sumOf { it.size }

        fun run(progress: (Float) -> Unit, check: () -> Unit): OptOutput {
            val acc = Array(6) { FloatArray(NSTAT) }
            val counts = IntArray(nSets + 1)
            val chosen = IntArray(5)
            val tmp = Totals()
            val best = ArrayList<OptBuild>()
            val keys = HashSet<String>()
            val total = totalCombos.coerceAtLeast(1L).toFloat()
            var evaluated = 0L

            for (plan in typed) {
                val pools = plan.pools
                val need = plan.need

                fun leaf() {
                    evaluated++
                    if ((evaluated and 8191L) == 0L) { check(); progress((evaluated / total).coerceAtMost(1f)) }
                    tmp.copyFrom(base)
                    tmp.addVector(acc[5])
                    for (kk in 0 until 5) {
                        val s = pools[kk][chosen[kk]].setIdx
                        if (s >= nSets) continue
                        var first = true
                        for (j in 0 until kk) if (pools[j][chosen[j]].setIdx == s) first = false
                        if (!first) continue
                        val n = counts[s]
                        if (n >= 2) { tmp.addAll(set2[s]); if (n >= 4) tmp.addAll(set4[s]) }
                    }
                    val fs = DamageCalculator.finalize(bctx, tmp)
                    if (fs.er < cfg.minEr || fs.critRate < cfg.minCr || fs.em < cfg.minEm) return
                    var t = 0f
                    for (h in hits) t += DamageCalculator.damage(ectx, fs, h)
                    val dps = if (ectx.seconds > 0f) t / ectx.seconds else 0f
                    if (best.size >= cfg.topN && dps <= best.last().dps) return
                    val items = (0 until 5).mapNotNull { pools[it][chosen[it]].item }
                    val key = items.map { it.id }.sorted().joinToString(",")
                    if (!keys.add(key)) return
                    best.add(OptBuild(items, dps))
                    best.sortByDescending { it.dps }
                    while (best.size > cfg.topN) keys.remove(best.removeAt(best.size - 1).items.map { it.id }.sorted().joinToString(","))
                }

                fun dfs(d: Int) {
                    if (d == 5) { leaf(); return }
                    val list = pools[d]
                    for (i in list.indices) {
                        val cd = list[i]
                        if (need >= 0) {
                            val gain = if (cd.setIdx == need) 1 else 0
                            if (counts[need] + gain + (4 - d) < 4) continue
                        }
                        val src = acc[d]; val dst = acc[d + 1]
                        for (q in 0 until NSTAT) dst[q] = src[q] + cd.vec[q]
                        counts[cd.setIdx]++
                        chosen[d] = i
                        dfs(d + 1)
                        counts[cd.setIdx]--
                    }
                }
                dfs(0)
            }
            progress(1f)
            return OptOutput(best.toList(), currentDps, evaluated)
        }
    }

    // ---------------- subestadísticas ideales ----------------
    /**
     * Reparte [totalRolls] tiradas entre las subestadísticas para maximizar el DPS de la rotación,
     * partiendo de las estadísticas principales y conjuntos equipados (se ignoran las subs actuales).
     * [useMax]: tiradas máximas en vez de la media.
     */
    fun optimizeSubstats(c: Character, totalRolls: Int, useMax: Boolean): SubstatPlan {
        val base = DamageCalculator.baseTotals(c)
        val bctx = DamageCalculator.baseCtx(c)
        val ectx = DamageCalculator.evalCtx(c)
        val hits = DamageCalculator.hitParams(c)
        val arts = c.artifacts
        arts.artifactsMap.values.forEach { a -> a.mainStats.values.forEach { (k, v) -> base.stat[k.ordinal] += v } }
        arts.artifactsMap.values.groupingBy { it.set }.eachCount().forEach { (name, n) ->
            if (n >= 2) base.addAll(DamageCalculator.setTotals(c, name, 2))
            if (n >= 4) base.addAll(DamageCalculator.setTotals(c, name, 4))
        }
        val subs = ArtifactTables.subStatTypes
        val unit = subs.map { if (useMax) ArtifactTables.maxSub(it) else ArtifactTables.avgSub(it) }
        val mains = arts.artifactsMap.values.flatMap { it.mainStats.values.keys }
        val cap = subs.map { s -> (5 - mains.count { it == s }).coerceAtLeast(0) * 6 }
        val tmp = Totals()

        fun dps(r: IntArray): Float {
            tmp.copyFrom(base)
            for (i in subs.indices) tmp.stat[subs[i].ordinal] += r[i] * unit[i]
            val fs = DamageCalculator.finalize(bctx, tmp)
            var t = 0f
            for (h in hits) t += DamageCalculator.damage(ectx, fs, h)
            return if (ectx.seconds > 0f) t / ectx.seconds else 0f
        }

        val rolls = IntArray(subs.size)
        val baseDps = dps(rolls)
        repeat(totalRolls) {
            var bi = -1; var bv = dps(rolls)
            for (i in subs.indices) {
                if (rolls[i] >= cap[i]) continue
                rolls[i]++
                val v = dps(rolls)
                rolls[i]--
                if (bi < 0 || v > bv) { bi = i; bv = v }
            }
            if (bi >= 0) rolls[bi]++
        }
        // mejora local: mover una tirada de una estadística a otra mientras suba el DPS
        repeat(200) {
            var cur = dps(rolls); var move: Pair<Int, Int>? = null
            for (a in subs.indices) {
                if (rolls[a] == 0) continue
                for (b in subs.indices) {
                    if (a == b || rolls[b] >= cap[b]) continue
                    rolls[a]--; rolls[b]++
                    val v = dps(rolls)
                    rolls[a]++; rolls[b]--
                    if (v > cur * 1.000001f) { cur = v; move = a to b }
                }
            }
            val m = move ?: return@repeat
            rolls[m.first]--; rolls[m.second]++
        }
        val result = subs.indices.filter { rolls[it] > 0 }.map { subs[it] to rolls[it] }.sortedByDescending { it.second }
        return SubstatPlan(result, dps(rolls), baseDps)
    }
}
*/