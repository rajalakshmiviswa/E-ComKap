Feature: Search feature Validation

  @Search2
  Scenario: Search box Testing
    When I login with the website
    Then I should see dashboard
    When user enter text to Search and click on Search button
    Then verify all items displayed related to search criteria