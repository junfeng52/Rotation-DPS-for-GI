# Guía de datos

## De dónde sale cada dato
| Dato | Origen | Dónde está |
|---|---|---|
| Personajes (estadísticas base, ascensiones, talentos) | TCL (KQM) | `app/src/main/assets/data/characters.json` |
| Curvas de nivel de personajes (4★ y 5★) | TCL | `level_curves.json` |
| Conjuntos de artefactos (bonos de 2 y 4 piezas) | TCL | `artifact_sets.json` |
| **Armas** (estadísticas, curvas y pasivas) | Genshin Optimizer | **clases Kotlin** en `model/weapons/<tipo>/` |

## Regenerar los datos
```
# personajes, curvas y conjuntos (desde el zip del TCL)
python3 tools/convert_tcl.py <ruta>/TCL-master/src/data

# armas (desde el zip de Genshin Optimizer; usa tools/data/weapon_curves.json)
python3 tools/gen_weapons.py <ruta>/genshin-optimizer-master tools/data/weapon_curves.json app/src/main/java/com/github/junfeng52/rotationdpsforgi
```

## Armas
Hay **253 clases hijo de `Weapon`**, una por arma (`DullBlade`, `EngulfingLightning`…), repartidas en `model/weapons/{sword,claymore,catalyst,bow,polearm}`.
Cada clase define su clave, nombre en español, tipo, rareza, ATQ inicial y curva, ATQ por ascensión, estadística secundaria y pasivas (`effects`).
`WeaponCatalog` las lista todas, y `WeaponCurves` guarda las curvas por nivel.

* Todo personaje empieza con el arma de 1★ de su tipo: Hoja Desafilada (espada), Gran Espada del Guerrero (claymore), Apuntes del Aprendiz (catalizador), Arco del Cazador (arco) y Lanza del Principiante (lanza).
* **Pasivas:** el generador lee las hojas de Genshin Optimizer (sus fórmulas, no texto) e importa 152 efectos de 109 armas: subidas de estadística y de bonos de daño, las condicionales con su máximo de acumulaciones, y las que dependen de otra estadística (ATQ según PV, ATQ según Recarga…). Las condicionales vienen desactivadas y se activan con un interruptor en Character.
* Quedan **sin pasiva** unas 144 armas: las que no tienen pasiva de estadística (1★–3★, o daño propio) y las que usan fórmulas que el generador no sabe leer (daño plano extra, bonos por elemento del equipo, velocidad, escudos, reacciones…). Esas pasivas hay que añadirlas a mano en la clase de la arma, en la lista `effects`.

## Ascensión
El nivel del personaje (1–90) determina su ascensión sola. Solo en los niveles límite (20, 40, 50, 60, 70 y 80) hay dos posibilidades, y entonces aparece una casilla «Ascendido». Lo mismo vale para las armas (las de 1★ y 2★ llegan a nivel 70).

## Formato de los JSON
`characters.json`
```json
{ "name": "Raiden", "goodKey": "RaidenShogun", "rarity": 5, "baseHp": 1004.8, "baseAtk": 26.25, "baseDef": 61.4,
  "ascHp": [0, 861.5, 1473.7, 2289.8, 2902, 3514.1, 4126.2], "ascAtk": [...], "ascDef": [...],
  "ascStat": "ER", "ascValues": [0, 0, 8, 16, 16, 24, 32],
  "talents": [ { "name": "Origin", "hits": [
    { "name": "1-Hit DMG", "scaling": "Atk", "element": "Elementless", "kind": "Normal", "mult": [39.6, 42.9, 46.1] } ] } ],
  "effects": [] }
```
Estadísticas base = `baseX × curva[rareza][nivel-1] + ascX[ascensión]`.
`artifact_sets.json`: `{ "name": "…", "twoPiece": [Effect], "fourPiece": [Effect] }`.

Un efecto es `{ "name", "stat", "value", "appliesTo", "minConst", "minAsc", "defaultOn" }`. `stat` es una estadística (`Hp, HpPer, Atk, AtkPer, Def, DefPer, CritRate, CritDMG, EM, ER, HealingBonus, AnemoDMG, CryoDMG, ElectroDMG, GeoDMG, HydroDMG, PyroDMG, DendroDMG, PhysicalDMG`) o `DmgBonus`, `ResShred`, `DefReduction`, `ReactionBonus`. `appliesTo`: `All, Normal, Charged, Plunge, Skill, Burst`.

## Rotación de equipo
La rotación pertenece al personaje principal (hueco 1), pero cada golpe lo realiza un miembro del equipo y usa **sus** estadísticas, arma, artefactos y nivel de talento. Si un personaje sale del equipo, sus golpes quedan marcados y no hacen daño. Un personaje no puede estar dos veces en el equipo: al elegirlo en otro hueco se intercambian.
