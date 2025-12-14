package com.cucumber;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;


@CucumberOptions(
            features = "classpath:Features",
            glue = {"com.cucumber"},
            tags = "@SameDayDeliveryTable",
            plugin = {"com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:" }

    )
public class TestRunner extends AbstractTestNGCucumberTests{

    }

    //abstract class in Java - class whihc will have abstract methods
//abstract methos - body  is not defined
//abstract class - cannot be instantiated
//abstract class - can have abstract and non abstract methods