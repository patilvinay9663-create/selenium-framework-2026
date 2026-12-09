package tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;

public class NestedFrame extends BaseTest {

	
	By topFrame = By.name("frame-top");
	By middleFrame = By.name("frame-middle");
	By bottomFrame = By.name("frame-bottom");
	
	
	@Test
	public void verifyNestedFrames()
	{
		driver.get("https://the-internet.herokuapp.com/nested_frames");
		driver.switchTo().frame("frame-top");
		driver.switchTo().frame("frame-middle");
		String actualText = driver.findElement(By.tagName("body")).getText();

		System.out.println("Middle frame text: " + actualText);

		Assert.assertEquals(actualText, "MIDDLE");
		driver.switchTo().parentFrame();
		driver.switchTo().defaultContent();
		driver.switchTo().frame("frame-bottom");
		String bottomText = driver.findElement(By.tagName("body")).getText();

		System.out.println("Bottom frame text: " + bottomText);

		Assert.assertEquals(bottomText, "BOTTOM");
		
	}
}
