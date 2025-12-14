package com.cucumber;

import com.cucumber.Pages.SearchPage;
import com.cucumber.commonbase.Base;
import io.cucumber.java.en.Then;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class Search2StepDef extends Base{
        SearchPage search;
        WebDriver driver;

        public Search2StepDef()
        {
            driver = Hooks.driver;
            search = new SearchPage();
        }
//    @Then("verify all items displayed related to search criteria")
//    public void fetchCakeDetails() {
//            Map<String,String> cakeDetails = search.getcakeDetails();
//            System.out.println("Total cakes found:" +cakeDetails.size());
////            cakeDetails.forEach((cake,price)->System.out.println(cake +"-" +price));
//            for(Map.Entry<String,String> set:cakeDetails.entrySet())
//            {
//                System.out.println(set.getKey() + " : " +set.getValue());
//            }
//
//    }
@Then("verify all items displayed related to search criteria")
public void verifyAllItemsDisplayedRelatedToSearchCriteria() {
    List<WebElement> cakeElements = search.getAllCakeElements();
    ArrayList<String> cakeNames=new ArrayList<>();
    for(WebElement cakeElement: cakeElements)
    {
        cakeNames.add(cakeElement.getText().trim());
    }
    //print the cake names
    System.out.println("Total cakes found:" + cakeNames.size());
    for(String cake:cakeNames)
    {
        System.out.println(cake);
    }

}


}
