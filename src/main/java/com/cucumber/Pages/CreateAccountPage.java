package com.cucumber.Pages;

import com.cucumber.commonbase.Base;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class CreateAccountPage extends Base {

    private final By accountIcon=By.xpath("//div[@class='myaccountblock']");
    private final By newCustomer=By.xpath("//h3[normalize-space(text())='New Customers']");
    private final By createAccount=By.xpath("//button[normalize-space()='Create Account']");
    private final By firstName= By.xpath("//input[@name='firstName']");
    private final By lastName=By.xpath("//input[@name='lastName']");
    private final By email=By.xpath("//input[@name='email']");
    private final By password= By.xpath("//input[@name='password']");
    private final By confirmPassword=By.xpath("//input[@name='passwordReConfirm']");
    private final By successMessage=By.xpath("//form[@name='form2']");

   public void ClickAccountIcon()
{
    driver.findElement(accountIcon).click();
    System.out.println(driver.findElement(newCustomer).getText());
}
    public void clickCreateAccount()
{
    driver.findElement(createAccount).click();
}
    public void enterFirstName(String fname) {
        driver.findElement(firstName).click();
        driver.findElement(firstName).sendKeys(fname);
    }

    public void enterLastName(String lname) {
        driver.findElement(lastName).click();
        driver.findElement(lastName).sendKeys(lname);
    }

    public void enterEmail(String emailaddress) {
        driver.findElement(email).click();
        driver.findElement(email).sendKeys(emailaddress);
    }

    public void enterPassword(String pwd) {
        driver.findElement(password).click();
        driver.findElement(password).sendKeys(pwd);
    }

    public void enterConfirmPassword(String confirmpwd) {
        driver.findElement(confirmPassword).click();
        driver.findElement(confirmPassword).sendKeys(confirmpwd);
    }
    // Method to get AlertText
    public String getAlertText() {
        return driver.switchTo().alert().getText();
    }
    //method to accept alert
    public void acceptAlert()
    {
        driver.switchTo().alert().accept();
    }

}
