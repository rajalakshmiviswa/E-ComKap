package com.cucumber;

import com.cucumber.Pages.AddToCartPage;
import com.cucumber.commonbase.Base;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;

public class AddToCartStepDef extends Base {

    AddToCartPage addToCart ;
    WebDriver driver;

    public AddToCartStepDef()
    {
        addToCart = new AddToCartPage();
        driver=Hooks.driver;
    }

    @When("user selects the product and click on Add to Cart button")
    public void userSelectsTheProductAndClickOnAddToCartButton() {
        addToCart.selectProduct();
        addToCart.addToCart();
    }

    @Then("item should be added in the cart successfully")
    public void itemShouldBeAddedInTheCartSuccessfully() {
        addToCart.displayCart();
    }

}
