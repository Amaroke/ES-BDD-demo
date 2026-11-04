---
name: step-glue
description: Writes the Java step definitions for Gherkin steps that have none yet.
disable-model-invocation: true
---

# step-glue

Writes the glue code between the features and the domain in `src/main/java/`. The glue is thin, each step delegates to the domain.

## Conventions

- State shared between the steps of a scenario goes through the context class injected by constructor, such as `TransferContext`.
- An existing parameter type from `ParameterTypes.java` is reused. A new type is added when a business value recurs across several steps.

## Steps

1. **List the missing steps.** Run `./mvnw test`, or `.\mvnw.cmd test` on Windows. Done when every undefined step in the output is listed with the snippet Cucumber suggests.
2. **Write each step definition** with a Cucumber Expression that matches the step phrase word for word. The body is a call to the domain, or a JUnit 5 assertion for a `Then`. When the domain lacks the needed operation, stop and describe it to the user, since the domain is the developer's work. Done when every listed step has its method or its question.
3. **Rerun the tests.** Done when the output has no undefined step left. Failing assertions are reported to the user as they are, their analysis belongs to bdd-report.
