---
name: step-glue
description: Writes the Java step definitions for Gherkin steps that have none yet.
disable-model-invocation: true
---

# step-glue

Writes the glue code between the features and the domain in `src/main/java/`. The glue is thin, each step delegates to the domain. The domain may not exist yet: the glue then calls the domain API the scenario reads like, and domain-code writes it afterwards.

## Conventions

- State shared between the steps of a scenario goes through a context class injected by constructor, such as `TransferContext`, created when missing.
- Parameter types live in `ParameterTypes.java`, created when missing. An existing type is reused. A new type is added when a business value recurs across several steps.
- Domain classes and methods are named after the vocabulary of the feature, in the package `com.bank.transfer`.

## Steps

1. **List the missing steps.** Run `./mvnw test`, or `.\mvnw.cmd test` on Windows. Done when every undefined step in the output is listed with the snippet Cucumber suggests.
2. **Write each step definition** with a Cucumber Expression that matches the step phrase word for word. The body is a call to the domain, or a JUnit 5 assertion for a `Then`. Done when every listed step has its method.
3. **Rerun the tests.** Done when the output has no undefined step left, or when the only compilation errors are domain types and methods that do not exist yet. Hand back the list of those missing domain symbols, they are the input of domain-code. Failing assertions are reported to the user as they are, their analysis belongs to bdd-report.
