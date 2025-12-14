package com.cucumber.Pages;

import com.cucumber.commonbase.Base;
import org.openqa.selenium.By;

public class AddToCartPage extends Base {

    private final By product=By.xpath("//*[@id='pimg_CAKE00KA001835']");
          //  "//*[contains(text(),'Java Chocolate Chip Cake')]/parent::div[@class='catalogueV2textBlock']");
    private final By AddToCartButton=By.id("addtocartbutton");
    private final By popup=By.xpath("//*[@id='popup_w']");
private final By cartMessage=By.xpath("//div[normalize-space(text()='Item added to the cart.')]/parent::div[@class='wpHead']");

    public void selectProduct()
    {
        driver.findElement(product).click();
    }

    public void addToCart()
    {
        driver.findElement(AddToCartButton).click();
    }

    public void displayCart()
    {
        driver.findElement(popup);
        System.out.println(driver.findElement(cartMessage).getText());
    }


}
