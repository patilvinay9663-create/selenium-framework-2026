package tests;

import base.BaseTest;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

public class CustomDropdownTest extends BaseTest {

	By customizedDropdown = By.cssSelector(".css-1wy0on6");
    @Test
    public void verifyCustomDropdown() {
    	driver.get("https://demoqa.com/select-menu");
    	
    	List<WebElement> dropdowns = driver.findElements(customizedDropdown);

    	dropdowns.get(2).click();
    
    	By green = By.xpath("//div[text()='Green']");
    	
    driver.findElement(green).click();
    
    	
    }
}