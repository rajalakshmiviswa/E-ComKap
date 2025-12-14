package com.cucumber;

import com.cucumber.Pages.RushDeliveryPage;
import com.cucumber.commonbase.Base;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;

public class RushDeliveryStepDef extends Base {
    RushDeliveryPage rushDelivery;
    WebDriver driver;

    public RushDeliveryStepDef()
    {
        driver=Hooks.driver;
        rushDelivery=new RushDeliveryPage();
    }
    @When("I click on Rush delivery")
    public void iClickOnRushDelivery() {
        rushDelivery.clickrushDelivery();
    }

    @Then("same day delivery products should be displayed")
    public void sameDayDeliveryProductsShouldBeDisplayed() {
        rushDelivery.viewProducts();
        rushDelivery.scrolldown();
    }
}
