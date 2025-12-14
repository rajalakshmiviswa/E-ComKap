package com.cucumber.Pages;

import com.cucumber.commonbase.Base;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SearchPage extends Base {

    WebDriver wait;

    private final By searchLocator = By.xpath("//input[@id='search-input']");

    private final By SearchButton = By.xpath("//*[@id='search_btn']");
private final By cakeLocator=By.xpath("//div[@class='catalogueV2heading'][1]");

    public void openWebsite() {
//        driver.get("https://www.kapruka.com/");
        driver.navigate().to("https://www.kapruka.com/");


    }

    public void seeDashboard() {
        System.out.println("Dashboard displayed");
    }

    public void clickOnSearchTab() {
        driver.findElement(searchLocator).click();
    }

    public void enterValidText() {
        // driver.findElement(By.xpath("//input[@id='search_bar_id']")).click();
        WebElement enterText = driver.findElement(searchLocator);
        enterText.sendKeys("cake",Keys.ENTER);
    }

    public String getText() {
        String getText = driver.findElement(By.xpath("//*[normalize-space()='Happy Birthday Bento Ribbon Cake And 5 Cupcakes']")).getText();
        return getText;
    }

    public void enterInvalidText() {
        WebElement enterInvalidText = driver.findElement(searchLocator);
        enterInvalidText.sendKeys("^123", Keys.ENTER);
    }

    // implementation using HashMap
//    public Map<String, String> getcakeDetails() {
//        Map<String,String> cakeDetails= new HashMap<>();
////List <WebElement> items=wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(cakeLocator));
//
//
//        List <WebElement> items=driver.findElements(cakeLocator);
//
////        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
////        List<WebElement> items = wait.until(
////                ExpectedConditions.visibilityOfAllElementsLocatedBy(cakeLocator));
//        for(WebElement cakeItem:items)
//{
//    String cakeName=cakeItem.findElement(By.xpath("//div[@class='catalogueV2heading'][1]")).getText().trim();
//    String cakePrice=cakeItem.findElement(By.xpath("//div[@class='CatalogueV2price'][1]")).getText().trim();
//
//
// cakeDetails.put(cakeName,cakePrice);
//}
//return cakeDetails;
//        }

        // implementation using ArrayList

    public List<WebElement> getAllCakeElements()
    {
        return driver.findElements(cakeLocator);
    }
}
//
//    public void clickSearch()
//    {
//        driver.findElement(SearchButton).click();
//    }







