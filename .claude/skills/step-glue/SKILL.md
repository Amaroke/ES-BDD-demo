---
name: step-glue
description: Écrit les step definitions Java des steps Gherkin qui n'en ont pas encore.
disable-model-invocation: true
---

# step-glue

Écrit le glue code entre les features et le domaine de `src/main/java/`. Le glue est mince, chaque step délègue au domaine.

## Conventions

- L'état partagé entre les steps d'un scénario passe par la classe de contexte injectée par constructeur, comme `TransferContext`.
- Un type de paramètre existant de `ParameterTypes.java` est réutilisé. Un nouveau type est ajouté quand une valeur métier revient dans plusieurs steps.

## Étapes

1. **Lister les steps manquants.** Lancer `./mvnw test`, ou `.\mvnw.cmd test` sous Windows. Fini quand chaque step undefined de la sortie est relevé avec le snippet proposé par Cucumber.
2. **Écrire chaque step definition** avec une Cucumber Expression qui reprend la phrase du step mot pour mot. Le corps est un appel au domaine, ou une assertion JUnit 5 pour un `Then`. Quand le domaine n'offre pas l'opération nécessaire, s'arrêter et la décrire à l'utilisateur, le domaine est le travail du dev. Fini quand chaque step relevé a sa méthode ou sa question.
3. **Relancer les tests.** Fini quand la sortie ne contient plus aucun step undefined. Les assertions en échec sont rapportées telles quelles à l'utilisateur, leur analyse relève de bdd-report.
