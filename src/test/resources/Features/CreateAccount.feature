Feature: Create Account feature Validation

@CreateNewUserAccount
Scenario: New user account testing
  When I login with the website
  Then I should see dashboard
  When user clicks on account icon and click create account button
  Then new customers account creation screen should get displayed
  When user enters details and click on create account
  Then account should be created successfully