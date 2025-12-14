Feature: SameDay Delivery products on Kapruka

@SameDayDeliveryTable
Scenario: Get the same day delivery products from kapruka website
  Given URL is launched
  When I click on Rush delivery
  Then I should see list of delivery products

