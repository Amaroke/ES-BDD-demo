# Gherkin best practices

Shared reference for the gherkin-writer and gherkin-review skills.

## 1. Declarative

The scenario describes the business rule, not the screen. Warning signs: click, button, field, page, typing, logging in.

```gherkin
Given a customer has already transferred €9,000 today
When they issue a new transfer of €9,000
Then the transfer is pending approval
```

## 2. One behaviour per scenario

A single `When`, followed by the `Then` steps that check it. The scenario title states the rule under test. A failure then points to a single broken rule.

## 3. Business language

The trio's words, readable aloud in a meeting. Warning signs: endpoint, HTTP code, column or constant name, amount in cents, technical value such as `PENDING_APPROVAL`. Technical detail lives in the step definitions.

## 4. Keyword roles

`Given` sets a state already in place, `When` describes a single action, `Then` checks an outcome the business can observe.

## 5. Examples at the boundaries

Concrete, realistic amounts. Each threshold has at least one example that stays below and one that crosses it, plus the equal case when the rule says which side it falls on.

## 6. Factoring

`Scenario Outline` with `Examples` when only the data changes. `Background` for the `Given` steps shared by every scenario in the file.

## 7. Independent scenarios

Each scenario runs alone and in any order. Its starting state is fully set by its `Given` steps and the `Background`.

## 8. Project vocabulary

Gherkin keywords and phrases in English. Phrases reuse the wording of the features in `src/test/resources/features/`, and an already defined step is reused word for word.
