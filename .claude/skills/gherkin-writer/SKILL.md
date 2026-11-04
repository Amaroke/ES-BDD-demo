---
name: gherkin-writer
description: Rédige un fichier feature Gherkin à partir d'une user story et de ses exemples.
disable-model-invocation: true
---

# gherkin-writer

Transforme une user story en fichier feature exécutable par Cucumber. Les règles d'écriture sont dans `docs/bonnes-pratiques-gherkin.md`.

## Étapes

1. **Lire la story.** Fichier donné en argument, sinon `demo/user-story.md`. Fini quand chaque règle et chaque exemple de la story sont listés. Une règle ambiguë ou une frontière sans exemple devient une question posée à l'utilisateur avant d'écrire, la règle métier vient du trio.
2. **Lire l'existant.** Parcourir les features de `src/test/resources/features/` et les annotations `@Given`, `@When`, `@Then` et `@ParameterType` de `src/test/java/`. Fini quand chaque step défini est connu et que la feature qui couvre déjà cette story, s'il y en a une, est identifiée.
3. **Écrire la feature** dans `src/test/resources/features/`, en appliquant chaque règle de `docs/bonnes-pratiques-gherkin.md`. Une feature existante sur la même story est complétée en place. Fini quand chaque règle de la story est couverte par au moins un scénario et chaque exemple par un scénario ou une ligne d'`Examples`.
4. **Rendre la main** avec la table règle de la story vers scénario, puis la liste des steps qui n'ont pas encore de step definition. Le métier relit la feature avant toute automatisation.
