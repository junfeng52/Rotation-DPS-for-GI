#!/usr/bin/env python3
"""Convierte los datos del Theorycrafting Library (TCL) a los JSON que lee la app.

Uso:  python3 tools/convert_tcl.py <TCL-master/src/data> [carpeta_salida]
Salida por defecto: app/src/main/assets/data/
"""
import glob, json, os, re, sys

SRC = sys.argv[1]
OUT = sys.argv[2] if len(sys.argv) > 2 else os.path.join(os.path.dirname(__file__), "..", "app/src/main/assets/data")
os.makedirs(OUT, exist_ok=True)
APP_CHARS = os.path.join(OUT, "characters.json")

def load(p): return json.load(open(os.path.join(SRC, p), encoding="utf-8"))
def dump(name, obj):
    with open(os.path.join(OUT, name), "w", encoding="utf-8") as f: json.dump(obj, f, ensure_ascii=False, separators=(",", ":"))
def r(x, n=4): return round(float(x), n)

# ---------------- estadísticas ----------------
ELEM = ["Pyro", "Hydro", "Electro", "Cryo", "Dendro", "Anemo", "Geo"]
STAT = {"ATK%": ("AtkPer", 100), "HP%": ("HpPer", 100), "DEF%": ("DefPer", 100), "Elemental Mastery": ("EM", 1),
        "Energy Recharge": ("ER", 100), "CRIT Rate": ("CritRate", 100), "CRIT DMG": ("CritDMG", 100),
        "Healing Bonus": ("HealingBonus", 100), "Physical DMG Bonus": ("PhysicalDMG", 100)}
for e in ELEM: STAT[f"{e} DMG Bonus"] = (f"{e}DMG", 100)

# ---------------- curvas ----------------
cc = load("character_curves.json")
curves = {str(s): {"hp": [r(v, 5) for v in cc[f"Regular HP/DEF {s}*"]],
                   "atk": [r(v, 5) for v in cc[f"Regular ATK {s}*"]],
                   "def": [r(v, 5) for v in cc[f"Regular HP/DEF {s}*"]]} for s in (4, 5)}
dump("level_curves.json", curves)
# las curvas de armas ya no van en la app (están en model/weapons/WeaponCurves.kt); se guardan para tools/gen_weapons.py
os.makedirs(os.path.join(os.path.dirname(os.path.abspath(__file__)), "data"), exist_ok=True)
json.dump({k: [r(v, 5) for v in vs] for k, vs in load("weapon_curves.json").items()},
          open(os.path.join(os.path.dirname(os.path.abspath(__file__)), "data", "weapon_curves.json"), "w"), separators=(",", ":"))

# ---------------- talentos ----------------
STATWORD = r"(?:ATK|DEF|Max HP|HP|Elemental Mastery|EM)"
PART = rf"\d+(?:\.\d+)?%(?:\s*{STATWORD})?"
PURE = re.compile(rf"^\s*{PART}(?:\s*[+/]\s*{PART})*\s*$")
EXCLUDE = ("Bonus", "Stamina", "Healing", "Regenerat", "Absorption", "Shield", "Duration", "CD", "Cost", "Energy", "Interval", "Heal")
SCALE = {"ATK": "Atk", "DEF": "Def", "Max HP": "Hp", "HP": "Hp", "Elemental Mastery": "EM", "EM": "EM"}
skipped_rows = []

def parse_value(s):
    """'39.6%' -> [(39.6,'Atk')]; '29%+29%' -> suma; '114%/142%' -> varios golpes;
    '49.2%x2' -> multiplicado; 'a% ATK+b% EM' -> un golpe por escala. None si no es puro."""
    s = s.replace(" each", "").strip()
    m = re.match(r"^\((.+)\)\s*[×x]\s*(\d+)$", s) or re.match(rf"^({PART}(?:\s*\+\s*{PART})*)\s*[×x]\s*(\d+)$", s)
    if m:
        inner = parse_value(m.group(1))
        return None if inner is None else [(v * int(m.group(2)), sc) for v, sc in inner]
    if not PURE.match(s) or ("+" in s and "/" in s): return None
    parts = re.findall(rf"(\d+(?:\.\d+)?)%(?:\s*({STATWORD}))?", s)
    vals = [(float(v), SCALE.get(w, "Atk") if w else "Atk") for v, w in parts]
    if "+" in s:
        by = {}
        for v, sc in vals: by[sc] = by.get(sc, 0) + v
        return [(v, sc) for sc, v in by.items()]
    return vals

def talent_hits(rows, kind_of, element, who):
    hits, seen = [], {}
    for row in rows:
        name = row["name"]
        if "values" not in row: continue  # valores fijos (coste, duración...), no escalan con el nivel
        if "DMG" not in name or any(x in name for x in EXCLUDE): continue
        parsed = [parse_value(v) for v in row["values"]]
        if not parsed or any(p is None for p in parsed) or len({len(p) for p in parsed}) != 1:
            skipped_rows.append((who, name, row["values"][:1])); continue
        n = len(parsed[0])
        for i in range(n):
            stats_i = [x[1] for x in parsed[0]]
            nm = name if n == 1 else (f"{name} [{parsed[0][i][1]}]" if len(set(stats_i)) == n else f"{name} ({i + 1})")
            seen[nm] = seen.get(nm, 0) + 1
            if seen[nm] > 1: nm = f"{nm} #{seen[nm]}"
            hits.append({"name": nm, "scaling": parsed[0][i][1], "element": element(name), "kind": kind_of(name),
                         "mult": [r(p[i][0], 3) for p in parsed]})
    return hits

def build_talents(d):
    out = []
    catalyst = d["weaponType"] == "Catalyst"
    for idx, t in enumerate(d["skill"]["talents"]):
        if idx == 0:
            def kind(n): return "Charged" if "Charged" in n else "Plunge" if "Plunge" in n else "Normal"
            def elem(n): return None if catalyst else "Elementless"
        else:
            kind = lambda n: "Skill"; elem = lambda n: None
        hs = talent_hits(t.get("talentTable", []), kind, elem, d["name"])
        if hs: out.append({"name": t["name"], "hits": hs})
    u = d["skill"]["ult"]
    ue = u.get("type") if u.get("type") in ELEM else None
    hs = talent_hits(u.get("talentTable", []), lambda n: "Burst", lambda n: ue, d["name"])
    if hs: out.append({"name": u["name"], "hits": hs})
    return out

# ---------------- efectos (heurístico, a partir del texto) ----------------
NUM = r"\d[\d,]*(?:\.\d+)?"
VG = rf"\*{{0,2}}{NUM}%?\*{{0,2}}(?:\s*/\s*\*{{0,2}}{NUM}%?\*{{0,2}}){{0,4}}"
PATTERNS = [
    re.compile(rf"(?P<stat>[A-Za-z' ]+?)\s+(?:is |are )?(?:increased|boosted) by (?P<v>{VG})"),
    re.compile(rf"[Ii]ncreases?\s+(?:the\s+)?(?:wearer's\s+|equipping character's\s+|their\s+|its\s+)?(?P<stat>[A-Za-z' ]+?)\s+by\s+(?P<v>{VG})"),
    re.compile(rf"(?P<stat>[A-Za-z ]+?)\s*\+\s*(?P<v>{VG})"),
    re.compile(rf"[Gg]ains?\s+an?\s+(?P<v>{VG})\s+(?P<stat>[A-Za-z]+ DMG Bonus)"),
]
BLACK = ("res", "shield", "cd", "stamina", "speed", "spd", "swirl", "reaction", "overloaded", "burning", "bloom", "healing received",
         "incoming", "particle", "vaporize", "melt", "burgeon", "hyperbloom", "aggravate", "spread", "shatter", "superconduct", "electro-charged", "lunar", "frozen", "regenerat", "crystallize", "chance", "cost", "duration", "radius", "damage taken")
COND = re.compile(r"\b(when|after|upon|while|if|within|every|defeat\w*|hit|hits|using|use|uses|trigger\w*|against|for \d+(?:\.\d+)?s|during|each|stacks?|can)\b", re.I)

def map_stat(text, pct):
    t = text.lower()
    if any(b in t for b in BLACK) or "party members" in t or "energy" in t.replace("energy recharge", ""): return None
    for e in ELEM:
        if f"{e.lower()} dmg" in t: return [(f"{e}DMG", "All")]
    if "physical dmg" in t: return [("PhysicalDMG", "All")]
    if "elemental mastery" in t: return [("EM", "All")]
    if "energy recharge" in t: return [("ER", "All")]
    if "crit rate" in t: return [("CritRate", "All")]
    if "crit dmg" in t: return [("CritDMG", "All")]
    if "healing bonus" in t or "healing effectiveness" in t: return [("HealingBonus", "All")]
    kinds = []
    if "normal attack" in t or "normal and charged" in t: kinds.append("Normal")
    if "charged attack" in t or "normal and charged" in t: kinds.append("Charged")
    if "plunging attack" in t: kinds.append("Plunge")
    if "elemental skill" in t: kinds.append("Skill")
    if "elemental burst" in t: kinds.append("Burst")
    if kinds and "dmg" in t: return [("DmgBonus", k) for k in kinds]
    if re.search(r"\bdef\b", t): return [("DefPer" if pct else "Def", "All")]
    if re.search(r"\batk\b", t) and "dmg" not in t: return [("AtkPer" if pct else "Atk", "All")]
    if re.search(r"\bhp\b", t) and "dmg" not in t: return [("HpPer" if pct else "Hp", "All")]
    if t.strip() in ("dmg", "dmg dealt", "all dmg"): return [("DmgBonus", "All")]
    return None

def parse_effects(desc, name, force_cond=False, five=False):
    out, seen = [], set()
    sents = re.split(r"(?<=[.!?])\s+|\n", desc)
    mx = re.search(r"up to (\d+) (?:times|stacks)|max(?:imum)? (?:of )?(\d+) stacks", desc, re.I)
    max_stacks = int(next(g for g in mx.groups() if g)) if mx else 1
    for si, sent in enumerate(sents):
        stacky = bool(re.search(r"stack", sent + " " + (sents[si + 1] if si + 1 < len(sents) else ""), re.I))
        if re.search(r"per \w+ ", sent, re.I) and five: continue
        for pat in PATTERNS:
            m = pat.search(sent)
            if not m: continue
            tail = sent[m.end():m.end() + 14]
            if re.match(r"\s*(of|per)\b", tail): continue
            raw = re.findall(NUM + r"%?", m.group("v").replace("*", ""))
            pct = raw[0].endswith("%")
            vs = [float(x.replace("%", "").replace(",", "")) for x in raw]
            if five and len(vs) == 1: vs = vs * 5
            if five and len(vs) != 5: continue
            if not five: vs = vs[:1]
            mapped = map_stat(m.group("stat"), pct)
            if not mapped: continue
            cond = force_cond or bool(COND.search(sent))
            mult, ename = 1, name
            if five and stacky and max_stacks > 1 and not re.search(r"reach|full|maxim|\d+ stacks", sent, re.I):
                mult, ename = max_stacks, f"{name} (máx. {max_stacks} acumulaciones)"
            for stat, kind in mapped:
                key = (stat, kind, tuple(vs))
                if key in seen: continue
                seen.add(key)
                e = {"name": ename, "stat": stat, "value": [round(v * mult, 3) for v in vs] if five else vs[0]}
                if kind != "All": e["appliesTo"] = kind
                if cond: e["defaultOn"] = False
                out.append(e)
            break
    return out

# ---------------- personajes ----------------
files = {}
for f in glob.glob(os.path.join(SRC, "characters", "*.json")):
    d = json.load(open(f, encoding="utf-8")); files[d["name"]] = d
norm = lambda s: re.sub(r"[^a-z]", "", s.lower())
by_norm = {norm(k): k for k in files}
ALIAS = {"Aether": "Aether (Anemo)", "Lumine": "Lumine (Anemo)"}
TRAVELER = set(ALIAS)
app = json.load(open(APP_CHARS, encoding="utf-8"))
chars, missing = [], []
for entry in app:
    n = entry["name"]
    key = ALIAS.get(n) or by_norm.get(norm(n)) or next((v for k, v in by_norm.items() if k.startswith(norm(n)) or norm(n) in k), None)
    if n == "NullCharacter" or key is None: missing.append(n); continue
    d = files[key]
    ups = {s: [] for s in ("Base HP", "Base ATK", "Base DEF")}
    asc_stat, asc_vals = "", []
    for a in d["ascensions"]:
        for s in a["statsUp"]:
            if s["stat"] in ups: ups[s["stat"]].append(r(s["value"], 4))
            elif s["stat"] in STAT:
                asc_stat = STAT[s["stat"]][0]; asc_vals.append(r(s["value"] * STAT[s["stat"]][1], 3))
    good_key = "Traveler" if n in TRAVELER else re.sub(r"[^A-Za-z0-9]", "", key)
    chars.append({"name": n, "goodKey": good_key, "rarity": d["star"], "baseHp": r(d["baseStats"]["hpBase"], 5), "baseAtk": r(d["baseStats"]["attackBase"], 5),
                  "baseDef": r(d["baseStats"]["defenseBase"], 5), "ascHp": ups["Base HP"], "ascAtk": ups["Base ATK"], "ascDef": ups["Base DEF"],
                  "ascStat": asc_stat, "ascValues": asc_vals, "talents": [] if n in TRAVELER else build_talents(d), "effects": []})
dump("characters.json", chars)

# ---------------- armas ----------------
weapons, wparsed = [], 0
for t in ("Sword", "Claymore", "Catalyst", "Bow", "Polearm"):
    for name, x in load(f"weapons/{t}.json").items():
        atk = next(c for c in x["weaponCurve"] if c["stat"] == "Base ATK")
        sec = next((c for c in x["weaponCurve"] if c["stat"] != "Base ATK"), None)
        w = {"name": x["name"], "type": t, "rarity": x["stars"], "atkInit": r(atk["init"], 5), "atkCurve": atk["curve"],
             "ascAtk": [r(next((s["value"] for s in a["statsUp"] if s["stat"] == "Base ATK"), 0), 3) for a in x["ascensions"]]}
        if sec and sec["stat"] in STAT:
            w["stat"] = STAT[sec["stat"]][0]; w["statInit"] = r(sec["init"] * STAT[sec["stat"]][1], 4); w["statCurve"] = sec["curve"]
        ref = x.get("refinements")
        w["effects"] = parse_effects(ref["desc"], ref["name"], five=True) if ref else []
        wparsed += bool(w["effects"]); weapons.append(w)
# (las armas ahora son clases Kotlin: ver tools/gen_weapons.py)

# ---------------- conjuntos de artefactos ----------------
sets = []
for name, a in load("artifacts.json").items():
    s = {"name": name, "twoPiece": [], "fourPiece": []}
    for b in a["bonuses"]:
        if b["count"] == 2: s["twoPiece"] += parse_effects(b["desc"], f"{name} (2)")
        elif b["count"] == 4: s["fourPiece"] += parse_effects(b["desc"], f"{name} (4)")
    sets.append(s)
dump("artifact_sets.json", sets)

print(f"personajes: {len(chars)} (sin datos: {missing})")
print(f"con talentos: {sum(bool(c['talents']) for c in chars)}; golpes: {sum(len(t['hits']) for c in chars for t in c['talents'])}; filas DMG omitidas: {len(skipped_rows)}")
print(f"armas: {len(weapons)} (con efectos: {wparsed}); conjuntos: {len(sets)} (con 2p: {sum(bool(s['twoPiece']) for s in sets)}, con 4p: {sum(bool(s['fourPiece']) for s in sets)})")
json.dump(skipped_rows, open("/tmp/skipped_rows.json", "w"), ensure_ascii=False)
