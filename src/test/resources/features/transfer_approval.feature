Feature: Transfer approval by an advisor
  As a compliance officer at Banque,
  I want a transfer that takes a customer's daily total above €10,000 to wait for an advisor's approval,
  so that unusual movements are caught before the money leaves.

  The approval-free threshold is €10,000 per customer per day.
  The daily total counts the transfers already executed today plus the new transfer.

  Scenario Outline: A transfer is executed or held depending on the daily total against the €10,000 threshold
    Given a customer has already transferred <already transferred> today
    When they issue a new transfer of <new transfer>
    Then the transfer is <expected result>

    Examples:
      | already transferred | new transfer | expected result  |
      | €0                  | €9,000       | executed         |
      | €9,000              | €1,000       | executed         |
      | €9,000              | €9,000       | pending approval |
