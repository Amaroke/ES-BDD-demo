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
   - avec la tâche `Tests de la démo` via `Terminal > Run Task`
   - avec `Ctrl+Shift+P` puis `Tasks: Run Test Task`
   - avec la tâche `Scénario taggé` pour ne lancer que les scénarios d'un tag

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
