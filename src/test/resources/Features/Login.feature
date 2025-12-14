Feature: Login feature Validation

  @Login
  Scenario: Login Testing
    When I login with the website
    Then I should see dashboard
    When user enters username and password and clicks login
    Then login attempt should be processed