Feature: Login validation

  @LoginWithExcelData
  Scenario: Login with excel data
    When I login with the website
    Then I should see dashboard
    When I click on account icon
    Then login screen should be displayed
    When I read the data from excel
    Then data should display from excel
