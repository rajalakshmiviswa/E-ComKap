Feature: AddToCart feature Validation

@AddToCart
Scenario: AddToCart Testing
  When I login with the website
  Then I should see dashboard
  When user enter text to Search and click on Search button
  Then user should see Results
  When user selects the product and click on Add to Cart button
  Then item should be added in the cart successfully