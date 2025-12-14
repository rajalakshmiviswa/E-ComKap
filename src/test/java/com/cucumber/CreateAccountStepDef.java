package com.cucumber;

import com.cucumber.Pages.CreateAccountPage;
import com.cucumber.commonbase.Base;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;

import static org.junit.Assert.assertTrue;

public class CreateAccountStepDef extends Base {

    CreateAccountPage createAccount;
    WebDriver driver;

    public CreateAccountStepDef() {

        driver=Hooks.driver;
        createAccount = new CreateAccountPage();
    }

    @When("user clicks on account icon and click create account button")
    public void userClicksOnAccountIconAndClickCreateAccountButton()
    {
        createAccount.ClickAccountIcon();
    }
    @Then("new customers account creation screen should get displayed")
    public void newCustomersAccountCreationScreenShouldGetDisplayed()
    {
        createAccount.clickCreateAccount();
    }
    @When("user enters details and click on create account")
    public void userEntersDetailsAndClickOnCreateAccount()
    {
        createAccount.enterFirstName("Test1");
        createAccount.enterLastName("Test2");
        createAccount.enterEmail("Test1Test2@gmail.com");
        createAccount.enterPassword("Test123");
        createAccount.enterConfirmPassword("Test123");
    }

    @Then("account should be created successfully")
    public void accountShouldBeCreatedSuccessfully()
    {
        createAccount.clickCreateAccount();
    }
    @When("user enters invalid input and click on create account")
    public void userEntersInvalidInputAndClickOnCreateAccount() {

        createAccount.enterFirstName("Test");
        createAccount.enterLastName("1");
        createAccount.enterEmail("2");//invalid email
        createAccount.enterPassword("pass1");
        createAccount.enterConfirmPassword("pas");//password mismatch
        createAccount.clickCreateAccount();
    }

    @Then("user should verify the error message")
    public void userShouldVerifyTheErrorMessage() {
        String alertText=createAccount.getAlertText();
        assertTrue(alertText.contains("Your e-mail address appears to be invalid"));
        assertTrue(alertText.contains("The password you re-typed do not match"));
        createAccount.acceptAlert();
        System.out.println(alertText);

    }

}
