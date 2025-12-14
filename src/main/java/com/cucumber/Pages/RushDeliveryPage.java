package com.cucumber.Pages;

import com.cucumber.commonbase.Base;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RushDeliveryPage extends Base {

    public final By title= By.xpath("//*[text()='SAME DAY DELIVERY BEST SELLERS']/parent::div[@class='productGroupSeperator']");


    public void clickrushDelivery(){
        driver.get("https://www.kapruka.com/online/samedaydelivery");
    }

    public String viewProducts()
    {
return driver.findElement(title).getText();
    }
    public void scrolldown() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        WebElement RushDeliveryProduct = driver.findElement(By.xpath("//*[text()='Top Same Day Delivery Products on Kapruka']"));

        js.executeScript("arguments[0].scrollIntoView(true);",RushDeliveryProduct);
    }
}
