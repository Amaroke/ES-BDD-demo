---
name: domain-code
description: Writes the domain code behind step definitions, test-first with /tdd, the user choosing each slice and approving each test before its code.
disable-model-invocation: true
---

# domain-code

Writes the domain code the step definitions call, from the outside in. The scenarios and their glue are the spec, and the API the glue calls is the seam every unit test sits on. The red → green loop follows the `tdd` skill. The user drives the loop: they choose each slice and approve each red test before it gets code.

## Rules

- Every class, method, branch and test exists because a rule of the story needs it. Names come from the vocabulary of the feature.
- Each rule of the story lives in one identifiable statement, so the trio can point at it and a developer can find it from the rule.
- The features and step definitions stay as written. A scenario that looks wrong becomes a question to the user.
- Production code is written only against an approved red test.

## Steps

1. **Read the red.** Run the project's test command. Done when every missing type and method from the output is listed with the step definition that calls it.
2. **Read the story.** The story file given as argument, otherwise ask the user for it, along with the feature files. Done when every rule of the story is mapped to the scenarios that check it and to the glue-called method it goes through.
3. **Make it compile.** Call the Skill tool with `tdd`. Create the missing types and methods with the exact signatures the step definitions use, each body reduced to the smallest value that compiles, in the package of the glue. Done when the tests compile and the scenarios run red.
4. **Loop over slices** until no rule is left:
   1. **Ask the slice.** Show the remaining rules, each with its seam and the story example that would pin it, and ask the user which one to implement next. Done when the user has named the slice.
   2. **Write the red test.** One unit test at that seam, next to the glue, its expected value taken from the story examples. Run it, then show the user the test and its red output and ask for approval. Done when the user approves; a requested change means rewrite, rerun, ask again.
   3. **Go green.** Write the minimal domain code for that test. Done when it and every earlier test pass.
5. **Run the whole suite.** Done when every unit test and every scenario passed, with no undefined step.
6. **Hand back** with the table mapping each rule of the story to its unit test and to the file and line that implements it.
