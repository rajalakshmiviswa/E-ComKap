package com.cucumber.Pages;

import com.cucumber.commonbase.Base;
import org.openqa.selenium.By;

public class LoginPage extends Base {

    private final By accountIcon=By.xpath("//div[@class='myaccountblock']");
    private final By enterEmail=By.xpath("//*[@id='exampleInputEmail1']");
    private final By password=By.xpath("//*[@id='exampleInputPassword1']");
    private final By login=By.xpath("//input[@type='submit']");
    private final By loginSuccess=By.xpath("//*[normalize-space(text()='Order History')]");
    private final By loginFailed=By.xpath("//b[normalize-space(text()='Your password')]");


    public void launchURL()
    {
        driver.get("https://www.kapruka.com/");
    }
    public void clickAccountIcon()
    {
        driver.findElement(accountIcon).click();
    }
    public void enterUsername(String username) {
        driver.findElement(enterEmail).sendKeys(username);
    }

    public void enterPassword(String Password) {
        driver.findElement(password).sendKeys(Password);
    }

    public void clickLogin() {
        driver.findElement(login).click();
    }
    public void success(){
        driver.findElement(loginSuccess).getText();
    }
    public void unsuccess()
    {
        System.out.println(driver.findElement(loginFailed).getText());
    }
}
