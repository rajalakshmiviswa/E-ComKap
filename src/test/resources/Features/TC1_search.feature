Feature: Search feature Validation

  @Search
  Scenario: Search box Testing
    When I login with the website
    Then I should see dashboard
    When user enter text to Search and click on Search button
    Then user should see Results
    When user enters invalid text in the search and click on search button
    Then no products found should be displayed


