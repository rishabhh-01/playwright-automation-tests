@smoke @regression
Feature: Google Search
  As a user
  I want to search on Google
  So that I can find relevant information

  @search @positive
  Scenario: Successful search with results
    Given I am on Google home page
    When I search for "Playwright Java"
    Then I should see search results
    And the search query should be "Playwright Java"
    And result stats should be shown

  @search @positive
  Scenario: Search for PayPay
    Given I am on Google home page
    When I search for "PayPay Japan"
    Then I should see search results
    And result stats should be shown

  @search
  Scenario Outline: Search for multiple queries
    Given I am on Google home page
    When I search for "<query>"
    Then I should see search results
    And the search query should be "<query>"

    Examples:
      | query                  |
      | Selenium WebDriver     |
      | Cucumber BDD           |
      | Test Automation        |
