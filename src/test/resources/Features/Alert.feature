Feature: Alert in Create new Account validation

  @Alert
  Scenario: Validate error messages for invalid inputs
    When I login with the website
    Then I should see dashboard
    When user clicks on account icon and click create account button
    Then new customers account creation screen should get displayed
    When user enters invalid input and click on create account
    Then user should verify the error message