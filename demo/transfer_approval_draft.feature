Feature: Transfers

  Scenario: Transfers
    Given I log in as "customer"
    And I click on "New transfer"
    And I type "9000" in "Amount"
    When I click on "Send"
    Then status = "EXECUTED"
    When I type "9000" in "Amount"
    And I click on "Send"
    Then I see "Approval required"
    And POST /api/transfers returns 202
