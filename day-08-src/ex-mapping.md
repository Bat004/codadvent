## Données
| Séquence | d1 | d2 | D | État attendu |
|---|---|---|---|---|
| -12, -12, -12 | 0 | 0 | 0 | DORMANT |
| -12, -8, -4 | +4 | +4 | +8 | RÉVEIL |
| -4, 0, 6 | +4 | +6 | +10 | OUVERTURE |
| 6, 6, 6 | 0 | 0 | 0 | STABLE |
| 6, 0, -6 | -6 | -6 | -12 | DANGER |

---

## US1 — Comprendre l'état DORMANT
**R1 :** trois températures identiques ET niveau bas/froid -> DORMANT.

Exemples 
- `-12, -12, -12` -> DORMANT
- `-5, -5, -5` -> DORMANT (à confirmer selon le seuil « élevé »)
- `0, 0, 0` -> ? (voir questions)

Questions 
- Où se situe la frontière entre « froid » (DORMANT) et « élevé » (STABLE) ? 0 °C ? Un seuil configurable ?
- Une variation minime (`-12, -12, -11`) reste-t-elle DORMANT (tolérance) ?

## US2 — Détecter un réveil progressif
**R2 :** séquence strictement croissante (d1 > 0 ET d2 > 0) ET écart total D <= seuil critique -> RÉVEIL.

Exemples 
- `-12, -8, -4` (D=8) ->RÉVEIL
- `0, 1, 2` (D=2) -> RÉVEIL
- `-12, -8, -8` -> pas strictement croissante ⇒ ?

Questions 
- Que signifie « modérée » en chiffres ?
- Une hausse non strictement croissante (palier) est-elle un RÉVEIL ?

##  US3 — Identifier une ouverture imminente
**R3 :** séquence strictement croissante ET D > seuil critique -> OUVERTURE.

Exemples 
- `-4, 0, 6` (D=10) -> OUVERTURE
- `-12, -8, -4` (D=8) -> RÉVEIL (donc seuil situé entre 8 exclu et 10 inclus)

Questions 
- Seuil exact : > 8, ≥ 10 ? Seuil sur D ou sur chaque écart (d2 plus fort que d1 ici : accélération) ?
- Le seuil est-il le même quel que soit le niveau de départ ?

## US4 — Reconnaître une stabilité active
**R4 :** trois températures identiques ET niveau élevé -> STABLE.

Exemples 
- `6, 6, 6` -> STABLE
- `-12, -12, -12` -> DORMANT (même variation nulle, niveau différent)

Questions 
- Seuil « élevé » : > 0 ? >= 5 ?
- Que faire de `0, 0, 0` ?

## US5 — Alerter en cas de danger
**R5 :** inversion brutale : forte baisse (D très négatif) ou hausse suivie d'une chute brutale ⇒ DANGER.

Exemples 
- `6, 0, -6` (d1=-6, d2=-6, D=-12) -> DANGER
- `0, 6, -4` (hausse puis chute) -> DANGER

## Questions 
- Quel seuil de chute = « brutale » ? (≥ 6 par pas ? D <= -10 ?)

---

## Cas limites 
| Séquence | Problème | Proposition |
|---|---|---|
| `0, 0, 0` | frontière froid/élevé | trancher via seuil explicite |
| `-12, -8, -8` | croissance non stricte | état « non défini » ou RÉVEIL |
| `4, 8, 4` | hausse puis chute symétrique | DANGER |
| `6, 5, 4` | baisse douce | non défini / à créer |
| `-4, 10, 30` | hausse extrême | OUVERTURE |
| valeurs manquantes / hors plage capteur | donnée invalide | erreur explicite, jamais d'état deviné |

