package com.cucumber;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.asserts.SoftAssert;

import static org.junit.Assert.assertEquals;

public class ApiStepDef {

    Response response;
    SoftAssert softAssert=new SoftAssert();

    @Given("the API base URL is {string}")
    public void theAPIBaseURLIs(String url) {
        RestAssured.get("https://jsonplaceholder.typicode.com/users");

    }
//    @Given("I set the base URI for JSONPlaceholder API")
//    public void iSetTheBaseURIForJSONPlaceholderAPI() {
//    }

    @When("I send a GET request to {string}")
    public void iSendAGETRequestTo(String endpoint) {
        response = RestAssured
                .given()
                .when()
                .get(endpoint);
        
    }

    @Then("the response status code should be {int}")
    public void theResponseStatusCodeShouldBe(int expectedStatusCode) {
        int actualStatusCode = response.getStatusCode();

        assertEquals(expectedStatusCode, response.getStatusCode());
        System.out.println("Checking Status Code -> Expected: " + expectedStatusCode + ", Actual: " + actualStatusCode);
        softAssert.assertEquals(actualStatusCode, expectedStatusCode, " Status Code mismatch!");
        
    }

    @And("the response should contain userId as {int}")
    public void theResponseShouldContainUserIdAs(int expectedUserId) {
        int actualUserId = response.jsonPath().getInt("userId");
        System.out.println("Checking userId -> Expected: " + expectedUserId + ", Actual: " + actualUserId);
        softAssert.assertEquals(actualUserId, expectedUserId, " userId mismatch!");

        // Important: call assertAll at the end
        softAssert.assertAll();
        
    }


}
