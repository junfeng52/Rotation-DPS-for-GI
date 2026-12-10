#!/usr/bin/env python3
"""Genera las clases hijo de Weapon a partir de Genshin Optimizer.

Uso: python3 tools/gen_weapons.py <genshin-optimizer-master> <weapon_curves.json (TCL)> <carpeta java del paquete>
Lee: libs/gi/stats/Data/Weapons (estadísticas), libs/gi/sheets/src/Weapons (pasivas),
     libs/gi/dm-localization/assets/locales/{es,en} (nombres).
"""
import glob, json, os, re, sys

GO, CURVES_JSON, OUT = sys.argv[1], sys.argv[2], sys.argv[3]
PKG = "com.github.junfeng52.rotationdpsforgi"

# ======================= tokenizador / parser TS (subconjunto) =======================
TOK = re.compile(r"""\s+|//[^\n]*|/\*[\s\S]*?\*/|(?P<num>\d+\.?\d*(?:e-?\d+)?)|(?P<id>[A-Za-z_$][\w$]*)|(?P<str>'(?:\\.|[^'\\])*'|"(?:\\.|[^"\\])*"|`(?:\\.|[^`\\])*`)|(?P<op>=>|\.\.\.|[()\[\]{},:;.?+\-*/<>=!&|])""")

def tokenize(src):
    out, pos = [], 0
    while pos < len(src):
        m = TOK.match(src, pos)
        if not m: pos += 1; continue
        pos = m.end()
        if m.group("num"): out.append(("num", float(m.group("num"))))
        elif m.group("id"): out.append(("id", m.group("id")))
        elif m.group("str"): out.append(("str", m.group("str")[1:-1]))
        elif m.group("op"): out.append(("op", m.group("op")))
    return out

class P:
    def __init__(self, toks): self.t, self.i = toks, 0
    def peek(self, k=0): return self.t[self.i + k] if self.i + k < len(self.t) else ("eof", None)
    def eat(self): v = self.t[self.i]; self.i += 1; return v
    def is_op(self, v, k=0): return self.peek(k) == ("op", v)
    def expect(self, v):
        if not self.is_op(v): raise SyntaxError(f"esperaba {v}, hay {self.peek()}")
        self.i += 1

    def expr(self):
        if self.arrow_ahead(): return self.arrow()
        return self.binary(0)

    def arrow_ahead(self):
        if self.peek()[0] == "id" and self.is_op("=>", 1): return True
        if self.is_op("("):
            d, k = 0, 0
            while True:
                t = self.peek(k)
                if t[0] == "eof": return False
                if t == ("op", "("): d += 1
                elif t == ("op", ")"):
                    d -= 1
                    if d == 0: return self.is_op("=>", k + 1)
                k += 1
        return False

    def arrow(self):
        param = None
        if self.peek()[0] == "id": param = self.eat()[1]
        else:
            d = 0
            while True:
                t = self.eat()
                if t == ("op", "("): d += 1
                elif t == ("op", ")"):
                    d -= 1
                    if d == 0: break
                elif t[0] == "id" and param is None and d == 1: param = t[1]
        self.expect("=>")
        if self.is_op("{"):
            d = 0
            while True:
                t = self.eat()
                if t == ("op", "{"): d += 1
                elif t == ("op", "}"):
                    d -= 1
                    if d == 0: break
            return ("unknown", "block")
        return ("arrow", param, self.expr())

    PREC = {"+": 1, "-": 1, "*": 2, "/": 2}
    def binary(self, minp):
        left = self.unary()
        while self.peek()[0] == "op" and self.peek()[1] in self.PREC and self.PREC[self.peek()[1]] >= minp and self.PREC[self.peek()[1]] > 0:
            op = self.eat()[1]
            right = self.binary(self.PREC[op] + 1)
            left = ("bin", op, left, right)
        if self.is_op("?"):  # ternario: lo ignoramos
            self.eat(); self.expr(); self.expect(":"); self.expr(); return ("unknown", "ternary")
        return left

    def unary(self):
        if self.is_op("-"): self.eat(); return ("neg", self.unary())
        return self.postfix()

    def postfix(self):
        node = self.primary()
        while True:
            if self.is_op("."): self.eat(); node = ("member", node, self.eat()[1])
            elif self.is_op("("):
                self.eat(); args = []
                while not self.is_op(")"):
                    if self.is_op("..."): self.eat(); args.append(("spread", self.expr()))
                    else: args.append(self.expr())
                    if self.is_op(","): self.eat()
                self.expect(")"); node = ("call", node, args)
            elif self.is_op("["):
                self.eat(); idx = self.expr(); self.expect("]"); node = ("index", node, idx)
            elif self.peek() == ("id", "as") or self.peek() == ("id", "satisfies"):
                self.eat(); self.type_skip()
            else: break
        return node

    def type_skip(self):
        # salta un tipo TS sencillo: Id, Id<...>, Id[]
        self.eat()
        if self.is_op("<"):
            d = 0
            while True:
                t = self.eat()
                if t == ("op", "<"): d += 1
                elif t == ("op", ">"):
                    d -= 1
                    if d == 0: break
        while self.is_op("[") and self.is_op("]", 1): self.eat(); self.eat()

    def primary(self):
        k, v = self.peek()
        if k == "num": self.eat(); return ("num", v)
        if k == "str": self.eat(); return ("str", v)
        if k == "id": self.eat(); return ("id", v)
        if self.is_op("("): self.eat(); e = self.expr(); self.expect(")"); return e
        if self.is_op("["):
            self.eat(); items = []
            while not self.is_op("]"):
                if self.is_op("..."): self.eat(); items.append(("spread", self.expr()))
                else: items.append(self.expr())
                if self.is_op(","): self.eat()
            self.expect("]"); return ("array", items)
        if self.is_op("{"):
            self.eat(); entries = []
            while not self.is_op("}"):
                if self.is_op("..."): self.eat(); entries.append(("...", self.expr()))
                else:
                    kt, kv = self.eat()
                    if self.is_op(":"): self.eat(); entries.append((str(kv), self.expr()))
                    elif self.is_op("(") or self.is_op("["):
                        raise SyntaxError("método/computed")
                    else: entries.append((str(kv), ("id", kv)))
                if self.is_op(","): self.eat()
            self.expect("}"); return ("object", entries)
        raise SyntaxError(f"token inesperado {self.peek()}")

def parse_file(src):
    toks = tokenize(src)
    p = P(toks); env, data_call = {}, None
    while p.i < len(toks):
        t = p.peek()
        if t == ("id", "const"):
            p.eat()
            try:
                if p.is_op("["):
                    p.eat(); names = []
                    while not p.is_op("]"):
                        names.append(p.eat()[1])
                        if p.is_op(","): p.eat()
                    p.expect("]"); p.expect("=")
                    init = p.expr()
                    env[tuple(names)] = init
                    if init[0] == "call" and init[1] == ("id", "cond") and len(init[2]) >= 2 and init[2][1][0] == "str" and len(names) >= 2:
                        env[names[1]] = ("condnode", init[2][1][1])
                else:
                    name = p.eat()[1]
                    if p.is_op(":"): p.eat(); p.type_skip()
                    p.expect("=")
                    node = p.expr()
                    env[name] = node
                    if name == "data": data_call = node
            except (SyntaxError, IndexError):
                pass
        else: p.i += 1
    # dataObjForWeaponSheet puede estar dentro de export const data = ...
    return env, data_call

# ======================= evaluador simbólico =======================
class Vec(list): pass
class Unknown: pass
class StatRef:
    def __init__(s, name, off=0.0): s.name, s.off = name, off
class Cond:
    def __init__(s, name): s.name = name
class Stacks:
    def __init__(s, n, cond=None): s.n, s.cond = n, cond
class Eff:
    def __init__(s, base=None, conds=(), stacks=1, frm=None, off=0.0, cap=None):
        s.base, s.conds, s.stacks, s.frm, s.off, s.cap = base, list(conds), stacks, frm, off, cap
UNK = Unknown()

def as_vec(x):
    if isinstance(x, Vec): return x
    if isinstance(x, (int, float)): return Vec([float(x)] * 5)
    return None

def vmul(a, b):
    a, b = as_vec(a), as_vec(b)
    return Vec([x * y for x, y in zip(a, b)]) if a and b else None
def vadd(a, b):
    a, b = as_vec(a), as_vec(b)
    return Vec([x + y for x, y in zip(a, b)]) if a and b else None

class Ev:
    def __init__(self, env, key): self.env, self.key, self.memo, self.bind = env, key, {}, {}
    def lookup_array(self, node):
        if node[0] == "id" and node[1] in self.env: return self.lookup_array(self.env[node[1]])
        if node[0] == "array":
            vals = []
            for it in node[1]:
                v = self.ev(it)
                if not isinstance(v, (int, float)): return None
                vals.append(float(v))
            if len(vals) == 6 and vals[0] == -1: vals = vals[1:]
            return vals if len(vals) == 5 else None
        return None

    def path(self, node):
        parts = []
        while node[0] == "member": parts.append(node[2]); node = node[1]
        if node[0] == "id": parts.append(node[1]); return list(reversed(parts))
        return None

    def ev(self, n):
        k = n[0]
        if k == "num": return n[1]
        if k == "str": return n[1]
        if k == "neg":
            v = self.ev(n[1]); return -v if isinstance(v, (int, float)) else UNK
        if k == "id":
            if n[1] in self.bind: return self.bind[n[1]]
            if n[1] == "key": return self.key
            if n[1] == "naught": return 0.0
            if n[1] == "one": return 1.0
            if n[1] in self.env:
                if n[1] not in self.memo: self.memo[n[1]] = UNK; self.memo[n[1]] = self.ev(self.env[n[1]])
                return self.memo[n[1]]
            return UNK
        if k == "member":
            p = self.path(n)
            if p and p[0] == "input":
                if p[1:] == ["weapon", "refinement"]: return "REF"
                if p[1:] == ["weapon", "key"]: return "WKEY"
                if len(p) == 3 and p[1] in ("premod", "total", "base"): return StatRef(p[2])
            return UNK
        if k == "bin":
            a, b = self.ev(n[2]), self.ev(n[3])
            if isinstance(a, (int, float)) and isinstance(b, (int, float)):
                return {"+": a + b, "-": a - b, "*": a * b, "/": a / b if b else 0}[n[1]]
            return UNK
        if k == "condnode": return Cond(n[1])
        if k == "call": return self.call(n)
        return UNK

    def call(self, n):
        f = n[1]; args = n[2]
        if f[0] == "id": name = f[1]
        elif f[0] == "member": name = f[2]
        else: return UNK
        if name == "cond":  # cond(key,'Name') -> sólo se usa en destructuring
            return UNK
        if name == "subscript":
            if len(args) >= 2 and self.ev(args[0]) == "REF":
                arr = self.lookup_array(args[1])
                return Vec(arr) if arr else UNK
            return UNK
        if name in ("percent", "constant"):
            v = self.ev(args[0]) if args else UNK
            return v if isinstance(v, (int, float)) else UNK
        if name == "sum":
            vals = [self.ev(a) for a in args]
            stats = [v for v in vals if isinstance(v, StatRef)]
            rest = [v for v in vals if not isinstance(v, StatRef)]
            if all(isinstance(v, (int, float)) for v in rest):
                total = sum(rest)
                if len(stats) == 1: return StatRef(stats[0].name, stats[0].off + total)
                if not stats: return total
            if not stats and all(as_vec(v) for v in rest):
                acc = rest[0]
                for v in rest[1:]: acc = vadd(acc, v)
                return acc
            return UNK
        if name == "prod":
            acc = 1.0
            for a in args:
                v = self.ev(a); acc = self.mul(acc, v)
                if isinstance(acc, Unknown): return UNK
            return acc
        if name == "min":
            vals = [self.ev(a) for a in args]
            if len(vals) == 2:
                for i in (0, 1):
                    e, c = vals[i], vals[1 - i]
                    if isinstance(e, Eff) and e.frm and as_vec(c) and e.cap is None:
                        e.cap = as_vec(c); return e
            return UNK
        if name == "equal":
            if len(args) < 3: return UNK
            a, b, c = self.ev(args[0]), self.ev(args[1]), self.ev(args[2])
            if a == "on" and isinstance(b, Cond): return self.with_cond(c, b.name)
            if b == "on" and isinstance(a, Cond): return self.with_cond(c, a.name)
            if a == "WKEY": return c
            return UNK
        if name == "lookup":
            c = self.ev(args[0]) if args else UNK
            if isinstance(c, Cond) and len(args) >= 2:
                t = args[1]
                if t[0] == "object":
                    best = None
                    for k, v in t[1]:
                        if k == "...":
                            r = self.keymap_max(v)
                            if r is not None: best = r
                        elif k.isdigit() and (best is None or int(k) >= best[0]): best = (int(k), self.ev(v))
                        elif k == "on": best = (1, self.ev(v))
                    if best is not None and not isinstance(best[1], Unknown): return self.with_cond(best[1], c.name)
                km = self.keymap_max(t) if t[0] == "call" else None
                if km is not None and isinstance(km[1], (int, float)) and km[1] == km[0]:
                    return Stacks(km[0], c.name)
                if t[0] == "call" and (t[1] == ("id", "objectKeyMap") or t[1][-1] == "objectKeyMap"):
                    r = t[2][0]
                    if r[0] == "call" and r[2] and r[2][0][0] == "num" and len(r[2]) > 1 and r[2][1][0] == "num":
                        return Stacks(int(r[2][1][1]) - int(r[2][0][1]) + 1, c.name)
                if t[0] == "object":
                    nums = [e for e in t[1] if e[0].isdigit()]
                    if nums: return Stacks(max(int(e[0]) for e in nums), c.name)
            return UNK
        return UNK

    def keymap_max(self, node):
        """objKeyMap(range(a, b), (i) => expr): devuelve (b, expr evaluada con i = b)."""
        if node[0] != "call" or not node[2] or node[1][-1] not in ("objKeyMap", "objectKeyMap"): return None
        r, fn = node[2][0], (node[2][1] if len(node[2]) > 1 else None)
        if r[0] != "call" or r[1][-1] != "range" or len(r[2]) < 2 or fn is None or fn[0] != "arrow": return None
        hi = self.ev(r[2][1])
        if not isinstance(hi, (int, float)): return None
        old = self.bind.get(fn[1]); self.bind[fn[1]] = float(hi)
        try: val = self.ev(fn[2])
        finally:
            if old is None: self.bind.pop(fn[1], None)
            else: self.bind[fn[1]] = old
        return (int(hi), val)

    def with_cond(self, c, cond):
        if isinstance(c, Eff): c.conds.append(cond); return c
        v = as_vec(c)
        if v: return Eff(base=v, conds=[cond])
        if isinstance(c, Stacks): return Eff(base=Vec([1.0] * 5), conds=[cond], stacks=c.n)
        return UNK

    def mul(self, a, b):
        if isinstance(a, Eff) and a.frm is None and (as_vec(b) or isinstance(b, Stacks)):
            a, b = b, a
        if as_vec(a) and as_vec(b): return vmul(a, b)
        if as_vec(a) and isinstance(b, StatRef): return Eff(base=as_vec(a), frm=b.name, off=b.off)
        if isinstance(a, StatRef) and as_vec(b): return Eff(base=as_vec(b), frm=a.name, off=a.off)
        if as_vec(a) and isinstance(b, Stacks): return Eff(base=as_vec(a), conds=[b.cond], stacks=b.n)
        if isinstance(a, Stacks) and as_vec(b): return Eff(base=as_vec(b), conds=[a.cond], stacks=a.n)
        if isinstance(a, Eff) and as_vec(b) and a.frm is None: a.base = vmul(a.base, b); return a
        if isinstance(a, Eff) and isinstance(b, (int, float)): a.base = vmul(a.base, b); return a
        if isinstance(a, (int, float)) and isinstance(b, Eff): b.base = vmul(b.base, a); return b
        return UNK

# ======================= mapeo de estadísticas =======================
STAT = {"hp": "Hp", "hp_": "HpPer", "atk": "Atk", "atk_": "AtkPer", "def": "Def", "def_": "DefPer", "eleMas": "EM",
        "enerRech_": "ER", "critRate_": "CritRate", "critDMG_": "CritDMG", "heal_": "HealingBonus",
        "physical_dmg_": "PhysicalDMG", "pyro_dmg_": "PyroDMG", "hydro_dmg_": "HydroDMG", "electro_dmg_": "ElectroDMG",
        "cryo_dmg_": "CryoDMG", "dendro_dmg_": "DendroDMG", "anemo_dmg_": "AnemoDMG", "geo_dmg_": "GeoDMG"}
DMG = {"all_dmg_": "All", "normal_dmg_": "Normal", "charged_dmg_": "Charged", "plunging_dmg_": "Plunge",
       "skill_dmg_": "Skill", "burst_dmg_": "Burst"}
SPECIAL = {"enemyDefRed_": "DefReduction"}
FLAT = {"Hp", "Atk", "Def", "EM"}
SRC = {"hp": "Hp", "def": "Def", "eleMas": "EM", "enerRech_": "ER"}
ENUM = {"anemo": "Anemo", "geo": "Geo", "electro": "Electro", "dendro": "Dendro", "hydro": "Hydro", "pyro": "Pyro", "cryo": "Cryo"}

def f(x):
    s = f"{round(x, 6):g}"
    return s + ("f" if "." in s or "e" in s else ".0f") if "e" not in s else s + "f"

def kt_str(s): return '"' + s.replace("\\", "\\\\").replace('"', '\\"').replace("$", "\\$") + '"'

def humanize(s): return re.sub(r"(?<=[a-z])(?=[A-Z])", " ", s)

def build_effects(key, env, data_call, passive_name):
    ev = Ev(env, key)
    if not data_call or data_call[0] != "call" or len(data_call[2]) < 2: return [], "sin datos"
    obj = data_call[2][1]
    if obj[0] != "object": return [], "objeto no analizable"
    entries = []
    def collect(o):
        for k, v in o[1]:
            if k in ("premod", "total") and v[0] == "object":
                for kk, vv in v[1]: entries.append((kk, vv))
            elif k == "teamBuff" and v[0] == "object":
                collect(v)
    collect(obj)
    effects, seen, skipped = [], set(), []
    expanded = []
    for gkey, node in entries:
        if gkey != "..." and node[0] == "call" and node[1][-1] == "sum" and node[2]:
            evs = [ev.ev(x) for x in node[2]]
            if all(isinstance(v, (int, float, Vec, Eff)) for v in evs):
                expanded += [(gkey, x) for x in node[2]]
                continue
        expanded.append((gkey, node))
    for gkey, node in expanded:
        if gkey == "...": continue
        val = ev.ev(node)
        if isinstance(val, (int, float)) or isinstance(val, Vec): val = Eff(base=as_vec(val))
        if not isinstance(val, Eff) or val.base is None: skipped.append(gkey); continue
        targets = []
        if gkey in STAT: targets = [(STAT[gkey], None)]
        elif gkey in DMG: targets = [("DmgBonus", DMG[gkey])]
        elif gkey in SPECIAL: targets = [(SPECIAL[gkey], None)]
        else: skipped.append(gkey); continue
        for stat, applies in targets:
            pct = stat not in FLAT
            vals = [v * val.stacks for v in val.base] if val.frm is None else list(val.base)
            if val.frm is None and pct: vals = [v * 100 for v in vals]
            e = {"stat": stat, "values": [round(v, 6) for v in vals], "applies": applies,
                 "conds": val.conds, "stacks": val.stacks if val.frm is None else 1}
            if val.frm is not None:
                if val.frm not in SRC: skipped.append(gkey + "<-" + val.frm); continue
                e["from"] = SRC[val.frm]; e["off"] = val.off
                if val.cap: e["cap"] = [round(v, 6) for v in val.cap]
            sig = (stat, applies, tuple(e["values"]), tuple(e["conds"]), e.get("from"))
            if sig in seen: continue
            seen.add(sig); effects.append(e)
    return effects, ("omitido: " + ",".join(skipped)) if skipped else ""

# ======================= datos =======================
TYPE_DIR = {"sword": "sword", "claymore": "claymore", "catalyst": "catalyst", "bow": "bow", "polearm": "polearm"}
TYPE_ENUM = {"sword": "Sword", "claymore": "Claymore", "catalyst": "Catalyst", "bow": "Bow", "polearm": "Polearm"}
SUB = {"atk_": "AtkPer", "hp_": "HpPer", "def_": "DefPer", "eleMas": "EM", "enerRech_": "ER", "critRate_": "CritRate",
       "critDMG_": "CritDMG", "physical_dmg_": "PhysicalDMG"}
LOC = os.path.join(GO, "libs/gi/dm-localization/assets/locales")

def loc(lang, key):
    p = os.path.join(LOC, lang, f"weapon_{key}_gen.json")
    return json.load(open(p, encoding="utf-8")) if os.path.exists(p) else {}

def go_curve_name(tcl):
    m = re.match(r"ATK (\d)\.(\d)", tcl)
    if m: return f"GROW_CURVE_ATTACK_{m.group(1)}0{m.group(2)}"
    m = re.match(r"C(\d)", tcl)
    return f"GROW_CURVE_CRITICAL_{m.group(1)}01" if m else tcl

weapons, stats_report = [], []
for path in sorted(glob.glob(os.path.join(GO, "libs/gi/stats/Data/Weapons/*/*/data.json"))):
    key = path.split("/")[-2]
    if key == "QuantumCatalyst": continue
    d = json.load(open(path, encoding="utf-8"))
    wt = d["weaponType"]
    es, en = loc("es", key), loc("en", key)
    name = es.get("name") or en.get("name") or humanize(key)
    passive = es.get("passiveName") or en.get("passiveName") or ""
    sheet = os.path.join(GO, f"libs/gi/sheets/src/Weapons/{wt.capitalize()}/{key}/index.tsx")
    effects, note = [], ""
    if os.path.exists(sheet):
        try:
            env, data_call = parse_file(open(sheet, encoding="utf-8").read())
            effects, note = build_effects(key, env, data_call, passive)
        except Exception as ex:
            note = f"error: {ex}"
    weapons.append(dict(key=key, name=name, passive=passive, type=wt, rarity=d["rarity"], main=d["mainStat"],
                        sub=d.get("subStat"), asc=d["ascensionBonus"].get("atk", [0]), effects=effects, note=note))
    stats_report.append((key, len(effects), note))

# ======================= Kotlin =======================
def eff_kt(e, passive):
    stat_name = e["stat"]
    label = passive or "Pasiva"
    extra = []
    if e["conds"]: label += " (" + ", ".join(humanize(c) for c in e["conds"]) + ")"
    if e["stacks"] > 1: label += f" (máx. {e['stacks']} acumulaciones)"
    if e["applies"]: extra.append(f"appliesTo = HitKind.{e['applies']}")
    if e["conds"]: extra.append("defaultOn = false")
    if "from" in e:
        extra.append(f'from = "{e["from"]}"')
        if e["off"]: extra.append(f"fromOffset = {f(e['off'])}")
        if e.get("cap"): extra.append("cap = listOf(" + ", ".join(f(v) for v in e["cap"]) + ")")
    vals = ", ".join(f(v) for v in e["values"])
    stat_label = {"AtkPer": "ATQ%", "Atk": "ATQ", "HpPer": "PV%", "Hp": "PV", "DefPer": "DEF%", "Def": "DEF", "EM": "Maestría",
                  "ER": "Recarga", "CritRate": "Prob. crít.", "CritDMG": "Daño crít.", "HealingBonus": "Curación", "DmgBonus": "Daño",
                  "DefReduction": "Reducc. DEF"}.get(stat_name, stat_name)
    label += f" · {stat_label}"
    return f'        Effect(name = {kt_str(label)}, stat = "{stat_name}", values = listOf({vals}){"".join(", " + x for x in extra)})'

def class_kt(w):
    cls = w["key"]
    sub = w["sub"]
    sub_args = ""
    if sub and sub["type"] in SUB:
        sub_args = f",\n    subStat = StatType.{SUB[sub['type']]}, subInit = {f(sub['base'] * (1 if sub['type'] == 'eleMas' else 100))}, subCurve = \"{sub['curve']}\""
    effs = ""
    if w["effects"]:
        effs = ",\n    effects = listOf(\n" + ",\n".join(eff_kt(e, w["passive"]) for e in w["effects"]) + "\n    )"
    note = f"/** {w['passive']} */\n" if w["passive"] else ""
    imports = ["import %s.enumerator.WeaponType" % PKG, "import %s.model.Weapon" % PKG]
    if sub_args: imports.append("import %s.enumerator.StatType" % PKG)
    if effs:
        imports.append("import %s.model.Effect" % PKG)
        if "HitKind." in effs: imports.append("import %s.model.HitKind" % PKG)
    return f"""package {PKG}.model.weapons.{TYPE_DIR[w['type']]}

{chr(10).join(sorted(imports))}

{note}class {cls} : Weapon(
    key = {kt_str(w['key'])}, name = {kt_str(w['name'])}, type = WeaponType.{TYPE_ENUM[w['type']]}, rarity = {w['rarity']},
    atkInit = {f(w['main']['base'])}, atkCurve = "{w['main']['curve']}",
    ascAtk = listOf({", ".join(f(v) for v in w['asc'])}){sub_args}{effs}
)
"""

base = os.path.join(OUT, "model/weapons")
for t in TYPE_DIR.values():
    os.makedirs(os.path.join(base, t), exist_ok=True)
    for old in glob.glob(os.path.join(base, t, "*.kt")): os.remove(old)
for w in weapons:
    open(os.path.join(base, TYPE_DIR[w["type"]], w["key"] + ".kt"), "w", encoding="utf-8", newline="\n").write(class_kt(w))

# curvas (valores del TCL, con los nombres de curva de GO)
curves = json.load(open(CURVES_JSON, encoding="utf-8"))
lines = []
for tcl, vals in sorted(curves.items()):
    lines.append(f'        "{go_curve_name(tcl)}" to floatArrayOf({", ".join(f(v) for v in vals)})')
open(os.path.join(base, "WeaponCurves.kt"), "w", encoding="utf-8", newline="\n").write(f"""package {PKG}.model.weapons

/** Multiplicadores por nivel (índice = nivel - 1) de las curvas de armas. */
object WeaponCurves {{
    val data: Map<String, FloatArray> = mapOf(
{(","+chr(10)).join(lines)}
    )

    fun value(curve: String, level: Int): Float = data[curve]?.getOrNull(level - 1) ?: 1f
}}
""")

# catálogo
imps, rows = [], []
for w in sorted(weapons, key=lambda w: (w["type"], -w["rarity"], w["name"])):
    imps.append(f"import {PKG}.model.weapons.{TYPE_DIR[w['type']]}.{w['key']}")
    rows.append(f"        WeaponEntry({kt_str(w['key'])}, {kt_str(w['name'])}, WeaponType.{TYPE_ENUM[w['type']]}, {w['rarity']}) {{ {w['key']}() }}")
open(os.path.join(base, "WeaponCatalog.kt"), "w", encoding="utf-8", newline="\n").write(f"""package {PKG}.model.weapons

import {PKG}.enumerator.WeaponType
import {PKG}.model.Weapon
{chr(10).join(sorted(imps))}

class WeaponEntry(val key: String, val name: String, val type: WeaponType, val rarity: Int, val create: () -> Weapon)

/** Catálogo con todas las armas (una clase hija de Weapon por arma). */
object WeaponCatalog {{
    val all: List<WeaponEntry> = listOf(
{(","+chr(10)).join(rows)}
    )

    fun ofType(type: WeaponType): List<WeaponEntry> = all.filter {{ it.type == type }}

    fun byKey(key: String): WeaponEntry? = all.firstOrNull {{ it.key == key }}

    /** Arma de 1 estrella de cada tipo: la inicial de todo personaje. */
    fun default(type: WeaponType): Weapon = when (type) {{
        WeaponType.Sword -> byKey("DullBlade")
        WeaponType.Claymore -> byKey("WasterGreatsword")
        WeaponType.Catalyst -> byKey("ApprenticesNotes")
        WeaponType.Bow -> byKey("HuntersBow")
        WeaponType.Polearm -> byKey("BeginnersProtector")
    }}!!.create()
}}
""")
tot = sum(len(w["effects"]) for w in weapons)
print(f"armas: {len(weapons)}, efectos: {tot}, con efectos: {sum(bool(w['effects']) for w in weapons)}")
json.dump(stats_report, open("/tmp/weapon_report.json", "w"))
