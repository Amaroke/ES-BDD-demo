---
name: domain-code
description: Writes the domain code that turns the scenarios green, from the step definitions and their failures.
disable-model-invocation: true
---

# domain-code

Writes the domain in `src/main/java/` from the outside in. The scenarios and their step definitions are the spec, the domain is shaped by what the glue calls.

## Rules

- Every class, method and branch exists because a scenario needs it. Names come from the vocabulary of the feature.
- Each rule of the story lives in one identifiable statement, so the trio can point at it and a developer can find it from the rule.
- The features and step definitions stay as written. A scenario that looks wrong becomes a question to the user.

## Steps

1. **Read the red.** Run `./mvnw test`, or `.\mvnw.cmd test` on Windows. Done when every missing type and method from the compilation errors is listed, then every failing scenario with its broken rule.
2. **Read the story.** File given as argument, otherwise `demo/user-story.md`, along with the features in `src/test/resources/features/`. Done when every story rule is mapped to the scenarios that check it.
3. **Make it compile.** Create the missing types and methods with the signatures the step definitions use. Done when `./mvnw test` compiles and the scenarios run.
4. **Go green rule by rule.** Implement one story rule, rerun the tests, then the next rule. Done when the output shows every scenario passed and no undefined step.
5. **Hand back** with the table mapping each story rule to the file and line that implements it.
