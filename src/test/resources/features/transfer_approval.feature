Feature: Transfer approval by an advisor

  Background:
    Given the approval-free threshold is €10,000

  Scenario Outline: Daily total
    Given a customer has already transferred <total> today
    When they issue a new transfer of <amount>
    Then the transfer is <status>

    Examples:
      | total  | amount | status           |
      | €0     | €9,000 | executed         |
      | €9,000 | €1,000 | executed         |
      | €9,000 | €9,000 | pending approval |
