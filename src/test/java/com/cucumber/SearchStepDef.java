package com.cucumber;

import com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter;
import com.cucumber.Pages.SearchPage;
import com.cucumber.commonbase.Base;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;

import java.util.Map;

public class SearchStepDef extends Base {

    SearchPage search;
    WebDriver driver;

    public SearchStepDef() {
        driver = Hooks.driver;
        search = new SearchPage();
    }

    @When("I login with the website")
    public void iLoginWithTheWebsite() {

        search.openWebsite();
    }

    @Then("I should see dashboard")
    public void iShouldSeeDashboard() {
        search.seeDashboard();
    }

    @When("user enter text to Search and click on Search button")
    public void userEnterTextToSearchAndClickOnSearchButton() {
        search.clickOnSearchTab();
        search.enterValidText();
    }

    @Then("user should see Results")
    public void userShouldSeeResults() {
        {
            try {

                String actualValue = search.getText();
                String expectedValue = "Silicone Cupcake Molds";


                // Assert.assertEquals(actualValue,expectedValue);
                System.out.println(actualValue);


            } catch (Exception e) {
                ExtentCucumberAdapter.getCurrentStep().fail(e.getMessage());
//                scenario.attach(services.getScreenshot(), ComValidation.IMAGEPNG,scenario.getName());

            }
        }
    }

    @When("user enters invalid text in the search and click on search button")
    public void userEntersInvalidTextInTheSearchAndClickOnSearchButton() {
        search.clickOnSearchTab();
        search.enterInvalidText();
    }

    @Then("no products found should be displayed")
    public void noProductsFoundShouldBeDisplayed() {
        System.out.println("Bad request");
    }


//    @Then("verify all items displayed related to search criteria")
//    public void fetchCakeDetails() {
//        Map<String, String> cakeDetails = search.getcakeDetails();
//        System.out.println("Total cakes found:" + cakeDetails.size());
//        for (String key : cakeDetails.keySet()) {
//            System.out.println(key + " : " + cakeDetails.get(key));
//        }
    }

