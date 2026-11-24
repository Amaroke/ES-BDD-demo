---
name: domain-code
description: Writes the domain code behind step definitions, scenario by scenario with /tdd, the user choosing each scenario and approving each green before the next.
disable-model-invocation: true
---

# domain-code

Writes the domain code the step definitions call, from the outside in. The scenarios are the tests: each one, through its glue, is the red test of one `tdd` cycle. The user drives the loop: they choose each scenario and approve each green before the next one.

## Rules

- Every class, method and branch exists because a scenario needs it. Names come from the vocabulary of the feature.
- Each rule of the story lives in one identifiable statement, so the trio can point at it and a developer can find it from the rule.
- The features and step definitions stay as written. A scenario that looks wrong becomes a question to the user.
- A case the scenarios leave open becomes a proposed scenario for the user, written in the feature only once they accept it.

## Steps

1. **Read the red.** Run the project's test command. Done when every missing type and method from the output is listed with the step definition that calls it.
2. **Read the story.** The story file given as argument, otherwise ask the user for it, along with the feature files. Done when every rule of the story is mapped to the scenarios, or example rows, that check it.
3. **Make it compile.** Call the Skill tool with `tdd`. Create the missing types and methods with the exact signatures the step definitions use, each body reduced to the smallest value that compiles, in the package of the glue. Done when the tests compile and the scenarios run red.
4. **Loop over scenarios** until every scenario passes:
   1. **Ask the scenario.** Show the failing scenarios or example rows, each with the rule it checks, and ask the user which one to make pass next. Done when the user has named it.
   2. **Watch it red.** Run that scenario alone and show the user why it fails. Done when the failure comes from the missing rule, not from setup or glue.
   3. **Go green.** Write the minimal domain code for that scenario. Done when it and every scenario already green pass.
   4. **Ask for approval.** Show the user the code added for that scenario. Done when the user approves; a requested change means rewrite, rerun, ask again.
5. **Run the whole suite.** Done when every scenario passed, with no undefined step.
6. **Hand back** with the table mapping each rule of the story to its scenarios and to the file and line that implements it.
