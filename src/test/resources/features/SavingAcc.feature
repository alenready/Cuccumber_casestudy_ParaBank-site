Feature: Open New Savings Account in ParaBank

  Background:
    Given user is logged in to ParaBank

  Scenario: User opens a new Savings account
    When user clicks on Open New Account link
    And user selects Savings account type
    And user submits the new account request
    Then a new Savings account should be created successfully
