package com.cucumber;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter;
import com.cucumber.commonbase.Base;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.OutputType;

import java.io.File;
import java.io.IOException;

// to use driver variable, scenario variable in hooks class
// which are defined in base class, single inheritance is used
public class Hooks extends Base

{
 // driver - static variable, scenario - static variable
 // WebDriver and Scenario is type of variable
 // static - we don't have to create object to access this variable, we can access by class name itself.
    public static WebDriver driver;
    public static Scenario scenario;

    // Setup and tear down methods are required before we start automation suite like smoke, sanity,regression suite
    //we need to perform certain things like choosing browser, URL and after executed, we need to capture screenshots etc..
    @Before
    public void setUp(Scenario scenario) throws IOException { // in before method, we are taking one of the parameter scenario
        Hooks.scenario = scenario; // using class name Hooks itself, we accessed this scenario variable as it is static
        // we are assigning the static variable to scenario variable in this method (which is parameter)
        String browserIs = readPropertiesFile("browser"); // we are reading the properties file
        String URL = readPropertiesFile("URL"); //we are reading the properties file

        System.out.println("Browser Name: "+browserIs);
        driver = browserLaunch(browserIs);
        driver.manage().window().maximize();




    }

    @After
    public void tearDown(Scenario scenario) {
        //verifying if the scenario has failed or not
        if (scenario.isFailed()) {
            ExtentTest currentStep = ExtentCucumberAdapter.getCurrentStep();
            //if yes, then at which step it got failed
            if (currentStep != null) {
                currentStep.fail("Test failed: " + scenario.getName()); // this would give us scenario name in which that step got failed
            } else {
                System.out.println("Warning: ExtentTest is null, failed step could not be logged.");
            }

        }
        driver.close();
        driver.quit();
    }


}

