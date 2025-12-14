package com.cucumber.Pages;

import com.cucumber.commonbase.Base;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

import java.util.List;

public class SameDayDeliveryTablePage extends Base {

   public final By SameDayDeliveryPdtsTitle=By.xpath("//h2[text()='Top Same Day Delivery Products on Kapruka']");
   public final By SameDayDeliveryTable=By.xpath("//h2[text()='Top Same Day Delivery Products on Kapruka']//following::table//tr");

   public void scrollDown()
   {
       JavascriptExecutor js=(JavascriptExecutor) driver;
       driver.findElement(SameDayDeliveryPdtsTitle);
       js.executeScript("arguments[0].scrollIntoView(true);",SameDayDeliveryPdtsTitle);
   }

   public List<WebElement> getTableData()
   {
       return driver.findElements(SameDayDeliveryTable);
   }
   public WebElement getTableText(int i)
   {
       return driver.findElement(By.xpath("//h2[text()='Top Same Day Delivery Products on Kapruka']//following::table//tr["+i+"]"));

   }


}
