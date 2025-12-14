package com.cucumber;

import com.cucumber.Pages.RushDeliveryPage;
import com.cucumber.Pages.SameDayDeliveryTablePage;
import com.cucumber.commonbase.Base;
import io.cucumber.java.en.Then;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class SameDayDeliveryTableStepDef extends Base {

    SameDayDeliveryTablePage deliveryTable;
    WebDriver driver;

    public SameDayDeliveryTableStepDef()
    {
        driver=Hooks.driver;
        deliveryTable=new SameDayDeliveryTablePage();
    }
    @Then("I should see list of delivery products")
    public void iShouldSeeListOfDeliveryProducts() {
        int i=2;
        List<WebElement> list = deliveryTable.getTableData();
        for(i=2;i<=list.size();i++)
        {
            String productNames=deliveryTable.getTableText(i).getText();
            System.out.println(productNames);
        }


    }
}
