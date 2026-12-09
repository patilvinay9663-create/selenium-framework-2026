package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;

public class keyboardActionsTest extends BaseTest {

	@Test
	public void keyboardActionsTestm() {

		driver.get("https://the-internet.herokuapp.com/key_presses");

		WebElement input = driver.findElement(By.id("target"));
		input.sendKeys("Hello Selenium");
		
		Actions action =new Actions(driver);
		action.sendKeys(Keys.ENTER).perform();
		
		String result=driver.findElement(By.id("result")).getText();
		System.out.println(result);
		Assert.assertEquals(result, "You entered: ENTER");
		
		By resultLocator = By.id("result");

		String result1 = driver.findElement(resultLocator).getText();
		
		action.keyDown(Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL).perform();
		  input.sendKeys("Java Selenium");

	        System.out.println("Keyboard actions completed");
		
		}
	
}
