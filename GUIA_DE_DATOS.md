# Guía de datos

Los datos de la app se generan a partir del **Theorycrafting Library (TCL)** de KQM con un conversor.
Los JSON ya vienen rellenos en `app/src/main/assets/data/`; no hace falta ejecutar nada para compilar.

## Regenerar los datos
```
python3 tools/convert_tcl.py <ruta>/TCL-master/src/data
```
Reescribe todos los JSON de `app/src/main/assets/data/` (usa solo los nombres de personaje que ya hay en `characters.json`).

## Archivos
| Archivo | Contenido |
|---|---|
| `characters.json` | 122 personajes: rareza, estadísticas de nivel 1, bonos de ascensión, stat de ascensión y talentos |
| `level_curves.json` | Multiplicadores por nivel (1–100): una tabla para **4★** y otra para **5★** |
| `weapons.json` | 253 armas: ATQ inicial, curva, bonos de ascensión, stat secundario y pasivas |
| `weapon_curves.json` | Las 14 curvas de armas, por nivel |
| `artifact_sets.json` | 63 conjuntos con bonos de 2 y 4 piezas |

## Cómo se calculan las estadísticas
```
Personaje:  PV = baseHp × curva[rareza].hp[nivel-1] + ascHp[ascensión]   (igual ATQ y DEF)
Arma:       ATQ = atkInit × curva[atkCurve][nivel-1] + ascAtk[ascensión]
            Secundaria = statInit × curva[statCurve][nivel-1]
```
Comprobado: Raiden Nv. 90 / Asc. 6 → PV 12907, ATQ 337, DEF 789, Recarga +32 %.
Engulfing Lightning Nv. 90 / Asc. 6 → ATQ 608, Recarga +55,1 %.

## Qué es exacto y qué es aproximado
**Exacto (viene tal cual del TCL):** estadísticas base, curvas, ascensiones, ATQ y secundaria de armas, y multiplicadores de talentos por nivel.

**Aproximado (se deduce del texto, revísalo):**
- **Talentos:** se importan las filas de daño con valores simples (`39.6%`, `29%+29%`, `49%×2`, `a% ATK + b% EM`). Se omiten 17 filas raras (por ejemplo "41.9% per Paw" o daños mixtos Cryo + Físico). Aether y Lumine no traen talentos.
  El elemento de los golpes normales, cargados y descendentes se pone como físico (el del personaje si usa catalizador); habilidad y definitiva usan el elemento del personaje. Se puede cambiar en cada golpe.
- **Pasivas de armas y bonos de conjuntos:** solo se importan los que son una subida simple de estadística o de daño. Los que dependen de condiciones llevan `defaultOn: false` y se activan con el interruptor en Character.
  Los bonos "por acumulación" se importan al máximo de acumulaciones y se indica en el nombre. Las pasivas complejas (reacciones, curación, daño basado en otra estadística…) no se importan.
- **Efectos de personaje** (pasivas y constelaciones): no se importan; `effects` va vacío.

## Formato
Para editar a mano, el formato es el mismo que genera el conversor (los números son orientativos).

`characters.json`
```json
{ "name": "Raiden", "rarity": 5, "baseHp": 1004.8, "baseAtk": 26.25, "baseDef": 61.4,
  "ascHp": [0, 861.5, 1473.7, 2289.8, 2902, 3514.1, 4126.2], "ascAtk": [...], "ascDef": [...],
  "ascStat": "ER", "ascValues": [0, 0, 8, 16, 16, 24, 32],
  "talents": [ { "name": "Origin", "hits": [
    { "name": "1-Hit DMG", "scaling": "Atk", "element": "Elementless", "kind": "Normal", "mult": [39.6, 42.9, 46.1] } ] } ],
  "effects": [] }
```
`weapons.json`
```json
{ "name": "Engulfing Lightning", "type": "Polearm", "rarity": 5,
  "atkInit": 45.94, "atkCurve": "ATK 3.1", "ascAtk": [0, 31.1, 62.2, 93.4, 124.5, 155.6, 186.7],
  "stat": "ER", "statInit": 12.0, "statCurve": "C3",
  "effects": [ { "name": "Pasiva", "stat": "AtkPer", "value": [28, 35, 42, 49, 56], "defaultOn": false } ] }
```
`artifact_sets.json`
```json
{ "name": "Gladiator's Finale",
  "twoPiece":  [ { "name": "Gladiator's Finale (2)", "stat": "AtkPer", "value": 18 } ],
  "fourPiece": [ { "name": "Gladiator's Finale (4)", "stat": "DmgBonus", "value": 35, "appliesTo": "Normal", "defaultOn": false } ] }
```
Para efectos, `stat` puede ser cualquier estadística (`Hp, HpPer, Atk, AtkPer, Def, DefPer, CritRate, CritDMG, EM, ER, HealingBonus, AnemoDMG, CryoDMG, ElectroDMG, GeoDMG, HydroDMG, PyroDMG, DendroDMG, PhysicalDMG`) o `DmgBonus`, `ResShred`, `DefReduction`, `ReactionBonus`.
`appliesTo`: `All, Normal, Charged, Plunge, Skill, Burst`. También admiten `minConst` y `minAsc`.

## Cómo se usan en la app
1. **Character:** elige nivel, ascensión y niveles de talento; escoge el arma del catálogo y activa o desactiva efectos.
2. **Rotation → "+ Desde talentos":** añade golpes con el multiplicador del talento al nivel elegido.
3. **Artifacts:** valores de cada pieza y el conjunto al que pertenece.

## Funciones inspiradas en Genshin Optimizer
* **Inventario de artefactos** (menú → Inventory, o Artifacts → Inventario): guarda todos tus artefactos con conjunto, tipo, rareza, nivel, estadística principal (su valor sale de las tablas oficiales `artifact_main.json`) y hasta 4 subestadísticas. Filtros por tipo, búsqueda por conjunto y orden por nivel, valor crítico (2 × prob. crit. + daño crit.) o conjunto. "Equipar" lo pone en el personaje principal.
* **Importar / exportar GOOD** (formato de Genshin Optimizer y de los escáneres): el archivo se lee desde el selector de archivos. Importa artefactos, y también nivel, constelación, talentos, arma y artefactos equipados de los personajes. Los nombres de conjuntos, armas y personajes se emparejan por su clave GOOD (`goodKey` en `characters.json`).
* **Optimizador de builds** (menú → Optimizer → Builds): elige el conjunto de 4 piezas (o cualquiera), mínimos de recarga, prob. crítica y maestría, y la precisión. Devuelve las 5 mejores builds de tu inventario para la rotación actual y permite equiparlas.
* **Subestadísticas ideales** (Optimizer → Subestadísticas): reparte N tiradas entre las subestadísticas para maximizar el DPS.
* `app/src/main/assets/data/artifact_main.json` y `artifact_sub.json` proceden del datamine de Genshin Optimizer.

### Límites del optimizador
No es exacto como el de Genshin Optimizer. Para cada hueco evalúa solo las mejores piezas por puntuación individual (6, 9 o 14 según la precisión), por lo que puede pasar por alto una pieza mediocre que encaje muy bien en un conjunto. Los conjuntos de 2+2 solo aparecen si salen entre las mejores piezas de la búsqueda libre.
El DPS que optimiza es el de la fórmula de la app (sin reacciones transformativas ni efectos de equipo específicos de cada personaje).
