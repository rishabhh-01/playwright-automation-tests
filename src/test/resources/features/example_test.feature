@smoke
Feature: Example.com Test
  Simple test to verify Playwright setup

  @basic
  Scenario: Visit Example.com and verify title
    Given I navigate to "https://example.com"
    Then the page title should be "Example Domain"
    And I should see heading "Example Domain"
