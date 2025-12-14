Feature: Rush delivery feature validation

@RushDelivery
Scenario: Rush Delivery feature testing
  When I login with the website
  Then I should see dashboard
  When I click on Rush delivery
  Then same day delivery products should be displayed

