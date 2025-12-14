package com.cucumber;

import com.cucumber.Pages.LoginPage;
import com.cucumber.Utilities.ExcelHelper;
import com.cucumber.Utilities.ExcelHelper;
import com.cucumber.commonbase.Base;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import com.cucumber.Pages.LoginPage;

import java.io.IOException;

public class LoginStepDefExcel extends Base {
    LoginPage login;
    ExcelHelper excelHelper;
    String actual;




    public LoginStepDefExcel() {
        driver = Hooks.driver;
        login = new LoginPage();
        excelHelper = new ExcelHelper();
    }
    @When("I click on account icon")
    public void iClickOnAccountIcon() {
        login.clickAccountIcon();
    }

    @Then("login screen should be displayed")
    public void loginScreenShouldBeDisplayed() {
        System.out.println("Login page displayed");
    }

@When("I read the data from excel")
    public void iReadTheDataFromExcel() throws IOException {
            XSSFSheet sheet = excelHelper.getExcelSheetTabData("C:\\Users\\DELL\\Documents\\RD Course Recordings and files\\Test.xlsx", "Test.xlsx", "Sheet2");
          actual = sheet.getRow(2).getCell(2).getStringCellValue();

            int rowsCount = sheet.getPhysicalNumberOfRows();
            System.out.println(rowsCount);
            String email;
            String password;
            for (int i = 1; i < rowsCount; i++) {
                email = sheet.getRow(i).getCell(1).getStringCellValue();

                login.enterUsername(email);
                password = sheet.getRow(i).getCell(4).getStringCellValue();
                login.enterPassword(password);
            }
    }

    @Then("data should display from excel")
       public void dataShouldDisplayFromExcel() {

         System.out.println("Login success");
       }
}
