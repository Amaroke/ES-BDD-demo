---
name: gherkin-review
description: Reviews a Gherkin feature file against the best practices and proposes a rewrite.
disable-model-invocation: true
---

# gherkin-review

Review of a feature file against `docs/gherkin-best-practices.md`.

## Steps

1. **Target** the file given as argument, otherwise every feature in `src/test/resources/features/`.
2. **Apply every rule to every scenario**, `Background` included. Done when the rule by scenario grid is fully filled, each cell compliant or in breach.
3. **Report the breaches**, grouped by scenario. Each breach fits on one line with the file line number, the rule number and name, and the problem in one sentence. Done when every breach cell of the grid has its line.
4. **Propose a rewrite** of each scenario in breach, in a `gherkin` block, compliant with every rule. A rewrite that needs information missing from the file, such as a threshold or a business rule, becomes a question to the user.
5. **Apply on approval.** The file is replaced once the user approves the rewrite, and stays as is until then.
