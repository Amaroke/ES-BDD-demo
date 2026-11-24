---
name: domain-code
description: Writes the domain code that turns the scenarios green, test-first with /tdd, from the step definitions and their failures.
disable-model-invocation: true
---

# domain-code

Writes the domain in `src/main/java/` from the outside in, test-first. The scenarios and their step definitions are the spec: the domain API is the one the glue already calls, and that API is the seam the unit tests sit on. The red → green loop follows the `tdd` skill from mattpocock/skills.

## Rules

- Every class, method, branch and unit test exists because a story rule needs it. Names come from the vocabulary of the feature.
- Each rule of the story lives in one identifiable statement, so the trio can point at it and a developer can find it from the rule.
- The features and step definitions stay as written. A scenario that looks wrong becomes a question to the user.

## Steps

1. **Read the red.** Run `./mvnw test`, or `.\mvnw.cmd test` on Windows. Done when every missing type and method from the compilation errors is listed with the step definition that calls it.
2. **Read the story.** File given as argument, otherwise `demo/user-story.md`, along with the features in `src/test/resources/features/`. Done when every story rule is mapped to the scenarios that check it.
3. **Agree the seams.** Call the Skill tool with `tdd`. Propose as seams the domain methods the glue calls, and for each story rule the unit test that pins it, its expected value taken from the story examples. Done when the user has confirmed the seams and the list of tests.
4. **Make it compile.** Create the missing types and methods with the exact signatures the step definitions use, each body reduced to the smallest value that compiles. Done when `./mvnw test` compiles and the scenarios run red.
5. **Go green rule by rule.** For each story rule in turn, one `tdd` cycle: write its unit test in `src/test/java/com/bank/transfer/`, run it and watch it go red, write the minimal domain code, run it green. Done when every confirmed test has gone red then green.
6. **Run the whole suite.** Done when the output shows every unit test and every scenario passed, with no undefined step.
7. **Hand back** with the table mapping each story rule to its unit test and to the file and line that implements it.
