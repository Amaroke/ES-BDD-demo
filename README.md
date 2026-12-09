# ES-BDD demo

Demo project for the [ES-BDD](https://github.com/Amaroke/ES-BDD) presentation on Behaviour-Driven Development. The slides live in that repository, both are cloned side by side.

```bash
git clone https://github.com/Amaroke/ES-BDD.git
git clone https://github.com/Amaroke/ES-BDD-demo.git
```

Maven project with Cucumber and JUnit 5 on a bank transfer domain. The demo skills used in each recorded step are in `.claude/skills/`. `domain-code` relies on the `tdd` skill from [mattpocock/skills](https://github.com/mattpocock/skills), installed separately.

## Steps

`main` holds the result of the whole demo. Each step is tagged, check out a tag to see the project as it was at that step.

| Tag | Step |
| --- | --- |
| `demo-0-user-story` | Starting state with only the user story |
| `demo-1-gherkin-writer` | User story to feature file |
| `demo-2-gherkin-review` | Feature review and rewrite |
| `demo-3-step-glue` | Java step definitions |
| `demo-4-domain-code` | Domain code driven by the scenarios |
| `demo-5-bdd-report` | Failure report in business language |

## Running the tests

Only a JDK 21 is required, Maven comes with the `mvnw` wrapper.

```bash
./mvnw test
```

```powershell
.\mvnw.cmd test
```
