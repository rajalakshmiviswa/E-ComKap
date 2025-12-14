package com.cucumber;

import com.cucumber.Pages.LoginPage;
import com.cucumber.Utilities.ExcelHelper;
import com.cucumber.commonbase.Base;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import java.io.IOException;
import java.io.FileOutputStream;

public class LoginStepDef extends Base {

    LoginPage login;
    WebDriver driver;
    ExcelHelper excelHelper;
    String actual;

    public LoginStepDef() {
        driver = Hooks.driver;
        login = new LoginPage();
        excelHelper = new ExcelHelper();
    }

    @Given("URL is launched")
    public void urlIsLaunched() {
        login.launchURL();
    }

    // Login scenario with scenario outline

    @When("user enters username{string} and password {string} and clicks login button")
    public void userEntersUsernameAndPasswordAndClicksLoginButton(String username, String Password) {
        login.clickAccountIcon();
        login.enterUsername(username);
        login.enterPassword(Password);
        login.clickLogin();
    }



    @When("user enters username and password and clicks login")
    public void userEntersUsernameAndPasswordAndClicksLogin() {
        login.clickAccountIcon();
        login.enterUsername("rajalakshmi123@gmail.com");
        login.enterPassword("Raji@123");
        login.clickLogin();

    }
    @Then("login attempt should be processed")
    public void loginAttemptShouldBeProcessed() {
        login.success();
        login.unsuccess();
    }


}



