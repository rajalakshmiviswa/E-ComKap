//package com.cucumber;
//
//import com.cucumber.Pages.AlertPage;
//import com.cucumber.commonbase.Base;
//import io.cucumber.java.en.Then;
//import io.cucumber.java.en.When;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
//import static org.junit.Assert.assertTrue;
//
//public class AlertStepDef extends Base {
//    AlertPage alert;
//    WebDriver driver;
//
//    public AlertStepDef()
//    {
//        driver=Hooks.driver;
//        alert=new AlertPage();
//
//    }
//    @When("user enters invalid input and click on create account")
//    public void userEntersInvalidInputAndClickOnCreateAccount() {
//
//        alert.ClickAccountIcon();
//        alert.clickCreateAccount();
//        alert.enterFirstName("Test");
//        alert.enterLastName("1");
//        alert.enterEmail("2");//invalid email
//        alert.enterPassword("pass1");
//        alert.enterConfirmPassword("pas");//password mismatch
//        alert.clickCreateAccount();
//    }
//
//    @Then("user should verify the error message")
//    public void userShouldVerifyTheErrorMessage() {
//        String alertText=alert.getAlertText();
//        assertTrue(alertText.contains("Your e-mail address appears to be invalid"));
//        assertTrue(alertText.contains("The password you re-typed do not match"));
//        alert.acceptAlert();
//        System.out.println(alertText);
//
//    }
//}
