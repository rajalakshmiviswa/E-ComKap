Feature: Login feature Validation

@LoginSC
Scenario Outline: Login Validation with valid and invalid credentials
Given URL is launched
When user enters username"<username>" and password "<Password>" and clicks login button
Then login attempt should be processed

Examples:
|username|Password|
|demo@gmail.com|demo1234|
|rajalakshmi123@gmail.com|Raji@123|
|demo@gmail.com|ABC@123|

