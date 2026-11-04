# ES-BDD démo

Projet de démo de la présentation [ES-BDD](https://github.com/Amaroke/ES-BDD)
sur le Behaviour-Driven Development.

Projet Maven avec Cucumber et JUnit 5 sur un domaine de virement bancaire.

## Installation

Seul un JDK 21 est requis. Maven est fourni par le wrapper `mvnw` du projet
et se télécharge au premier lancement.

Sous Windows

```powershell
winget install Microsoft.OpenJDK.21
```

Sous macOS

```bash
brew install openjdk@21
```

Vérifier l'installation dans un nouveau terminal

```bash
java -version
```

## Lancer les tests

### En ligne de commande

```bash
./mvnw test
```

Sous Windows avec PowerShell

```powershell
.\mvnw.cmd test
```

### Dans VS Code

1. Ouvrir le dossier du dépôt dans VS Code
2. Installer les extensions recommandées proposées à l'ouverture, ou en ligne
   de commande

   ```bash
   code --install-extension vscjava.vscode-java-pack
   code --install-extension CucumberOpen.cucumber-official
   ```

3. Attendre la fin de l'import du projet Maven, visible dans la barre d'état
4. Lancer les tests au choix
   - depuis la vue Testing, sur `RunCucumberTest`
   - avec la tâche `Demo tests` via `Terminal > Run Task`
   - avec `Ctrl+Shift+P` puis `Tasks: Run Test Task`
   - avec la tâche `Tagged scenario` pour ne lancer que les scénarios d'un tag

L'extension Cucumber colore les fichiers `.feature`, signale les steps sans
step definition et permet d'aller du step à sa méthode Java avec `F12`.

## Structure

| Chemin | Rôle |
| --- | --- |
| `src/main/java/` | Domaine du virement |
| `src/test/resources/features/` | Scénarios Gherkin |
| `src/test/java/` | Step definitions, types de paramètres et lanceur Cucumber |
| `src/test/resources/junit-platform.properties` | Configuration de Cucumber |
| `mvnw`, `mvnw.cmd`, `.mvn/` | Wrapper Maven |
| `.vscode/` | Extensions recommandées, réglages de l'éditeur et tâches de test |
| `demo/` | Matériel de la démo, user story et scénario mal écrit |
| `docs/bonnes-pratiques-gherkin.md` | Bonnes pratiques Gherkin partagées par les skills |
| `.claude/skills/` | Skills de démo, une par étape du cycle BDD |

## Skills de démo

Chaque skill se lance dans Claude Code en tapant son nom, par exemple `/gherkin-writer`.

| Skill | Rôle |
| --- | --- |
| `gherkin-writer` | Rédige un fichier feature à partir de la user story |
| `gherkin-review` | Relit un fichier feature selon les bonnes pratiques et propose une réécriture |
| `step-glue` | Écrit les step definitions Java des steps sans glue |
| `bdd-report` | Génère le rapport HTML Cucumber et résume les échecs en langage métier |

Le rapport HTML se génère aussi sans agent

```bash
.claude/skills/bdd-report/scripts/report.sh
```

```powershell
.\.claude\skills\bdd-report\scripts\report.ps1
```

## Matériel de démo

| Élément | Emplacement |
| --- | --- |
| User story | `demo/user-story.md` |
| Scénario volontairement mal écrit, pour `gherkin-review` | `demo/transfer_approval_draft.feature` |
| Implémentation volontairement buggée | `src/main/java/com/bank/transfer/Account.java`, méthode `issue` |

Le scénario mal écrit se relit avec

```text
/gherkin-review demo/transfer_approval_draft.feature
```

Le bug ignore le cumul de la journée et compare le seul nouveau virement au
seuil. `./mvnw test` échoue donc volontairement sur la ligne d'exemple
9 000 € puis 9 000 € du scénario `Daily total`, avec
`expected: <PENDING_APPROVAL> but was: <EXECUTED>`.

### Repasser au vert

Dans `Account.issue`, comparer le cumul de la journée au seuil au lieu du seul
montant

```java
if (transferredToday.add(amount).compareTo(threshold) > 0) {
```

puis relancer `./mvnw test`.
