# ES-BDD demo

Demo project for the [ES-BDD](https://github.com/Amaroke/ES-BDD) presentation
on Behaviour-Driven Development.

Maven project with Cucumber and JUnit 5 on a bank transfer domain.

## Installation

Only a JDK 21 is required. Maven comes with the project's `mvnw` wrapper and
is downloaded on first run.

On Windows

```powershell
winget install Microsoft.OpenJDK.21
```

On macOS

```bash
brew install openjdk@21
```

Check the installation in a new terminal

```bash
java -version
```

## Running the tests

### From the command line

```bash
./mvnw test
```

On Windows with PowerShell

```powershell
.\mvnw.cmd test
```

### In VS Code

1. Open the repository folder in VS Code
2. Install the recommended extensions offered on opening, or from the command
   line

   ```bash
   code --install-extension vscjava.vscode-java-pack
   code --install-extension CucumberOpen.cucumber-official
   ```

3. Wait for the Maven project import to finish, shown in the status bar
4. Run the tests in one of these ways
   - from the Testing view, on `RunCucumberTest`
   - with the `Demo tests` task via `Terminal > Run Task`
   - with `Ctrl+Shift+P` then `Tasks: Run Test Task`
   - with the `Tagged scenario` task to run only the scenarios with a tag

The Cucumber extension highlights `.feature` files, flags steps without a
step definition and jumps from a step to its Java method with `F12`.

## Structure

| Path | Role |
| --- | --- |
| `src/main/java/` | Transfer domain |
| `src/test/resources/features/` | Gherkin scenarios |
| `src/test/java/` | Step definitions, parameter types and Cucumber runner |
| `src/test/resources/junit-platform.properties` | Cucumber configuration |
| `mvnw`, `mvnw.cmd`, `.mvn/` | Maven wrapper |
| `.vscode/` | Recommended extensions, editor settings and test tasks |
| `demo/` | Demo material, user story and badly written scenario |
| `docs/gherkin-best-practices.md` | Gherkin best practices shared by the skills |
| `.claude/skills/` | Demo skills, one per BDD cycle step |

## Demo skills

Each skill runs in Claude Code by typing its name, for example `/gherkin-writer`.

| Skill | Role |
| --- | --- |
| `gherkin-writer` | Writes a feature file from the user story |
| `gherkin-review` | Reviews a feature file against the best practices and proposes a rewrite |
| `step-glue` | Writes the Java step definitions for steps without glue |
| `bdd-report` | Generates the Cucumber HTML report and summarises failures in business language |

The HTML report can also be generated without an agent

```bash
.claude/skills/bdd-report/scripts/report.sh
```

```powershell
.\.claude\skills\bdd-report\scripts\report.ps1
```

## Demo material

| Item | Location |
| --- | --- |
| User story | `demo/user-story.md` |
| Intentionally badly written scenario, for `gherkin-review` | `demo/transfer_approval_draft.feature` |
| Intentionally buggy implementation | `src/main/java/com/bank/transfer/Account.java`, method `issue` |

Review the badly written scenario with

```text
/gherkin-review demo/transfer_approval_draft.feature
```

The bug ignores the daily total and compares only the new transfer with the
threshold. `./mvnw test` therefore fails on purpose on the €9,000 then €9,000
example row of the `Daily total` scenario, with
`expected: <PENDING_APPROVAL> but was: <EXECUTED>`.

### Back to green

In `Account.issue`, compare the daily total with the threshold instead of the
amount alone

```java
if (transferredToday.add(amount).compareTo(threshold) > 0) {
```

then rerun `./mvnw test`.
