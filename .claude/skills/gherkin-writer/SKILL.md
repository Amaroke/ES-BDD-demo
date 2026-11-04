---
name: gherkin-writer
description: Writes a Gherkin feature file from a user story and its examples.
disable-model-invocation: true
---

# gherkin-writer

Turns a user story into a feature file Cucumber can run. The writing rules are in `docs/gherkin-best-practices.md`.

## Steps

1. **Read the story.** File given as argument, otherwise `demo/user-story.md`. Done when every rule and every example of the story is listed. An ambiguous rule or a boundary without an example becomes a question to the user before writing, since business rules come from the trio.
2. **Read what exists.** Go through the features in `src/test/resources/features/` and the `@Given`, `@When`, `@Then` and `@ParameterType` annotations in `src/test/java/`. Done when every defined step is known and the feature already covering this story, if any, is identified.
3. **Write the feature** in `src/test/resources/features/`, applying every rule of `docs/gherkin-best-practices.md`. An existing feature on the same story is completed in place. Done when every rule of the story is covered by at least one scenario and every example by a scenario or an `Examples` row.
4. **Hand back** with the table mapping each story rule to its scenario, then the list of steps that have no step definition yet. The business reviews the feature before any automation.
