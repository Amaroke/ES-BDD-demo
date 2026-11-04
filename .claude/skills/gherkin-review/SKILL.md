---
name: gherkin-review
description: Relit un fichier feature Gherkin selon les bonnes pratiques et propose une réécriture.
disable-model-invocation: true
---

# gherkin-review

Revue d'un fichier feature contre `docs/bonnes-pratiques-gherkin.md`.

## Étapes

1. **Cibler** le fichier donné en argument, sinon chaque feature de `src/test/resources/features/`.
2. **Appliquer chaque règle à chaque scénario**, `Background` compris. Fini quand la grille règle par scénario est entièrement remplie, chaque case conforme ou en écart.
3. **Rapporter les écarts**, regroupés par scénario. Chaque écart tient en une ligne avec le numéro de ligne du fichier, le numéro et le nom de la règle, le problème en une phrase. Fini quand chaque case en écart de la grille a sa ligne.
4. **Proposer la réécriture** de chaque scénario en écart, dans un bloc `gherkin`, conforme à toutes les règles. Une réécriture qui demande une information absente du fichier, comme un seuil ou une règle métier, devient une question à l'utilisateur.
5. **Appliquer sur accord.** Le fichier est remplacé quand l'utilisateur valide la réécriture, et reste tel quel jusque-là.
