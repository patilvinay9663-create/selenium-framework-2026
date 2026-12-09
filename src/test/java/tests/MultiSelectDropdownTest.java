package tests;

import base.BaseTest;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;
import org.testng.Assert;

public class MultiSelectDropdownTest extends BaseTest {

	
	By multiSelectDropdown = By.id("cars");
    @Test
    public void verifyMultiSelectDropdown() {

    	driver.get("https://demoqa.com/select-menu");
    	WebElement dropdownElement =driver.findElement(multiSelectDropdown);
    	
    	Select select= new Select(dropdownElement);
    	System.out.println("Selecting multiple options " + select.isMultiple());
    	select.selectByValue("volvo");
    	select.selectByValue("saab");
    	
    	List<WebElement>selectedOptions=select.getAllSelectedOptions();
    	
    	for (WebElement options: selectedOptions)
    	{
    		System.out.println(options.getText());
    	}
    	Assert.assertEquals(selectedOptions.size(), 2);
    	
    	select.deselectByValue("volvo");
    	
List<WebElement>updatedOptions=select.getAllSelectedOptions();
    	
    	for (WebElement options: updatedOptions)
    	{
    		System.out.println(options.getText());
    	}
    	Assert.assertEquals(updatedOptions.size(),1 );
    	
    	   select.deselectAll();

    	    List<WebElement> remainingOptionsAfterClear =
    	            select.getAllSelectedOptions();

    	    Assert.assertEquals(remainingOptionsAfterClear.size(), 0);
    }
 
}