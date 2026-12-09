package tests;

import java.util.Set;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;

public class WindowTest extends BaseTest {

	@Test
	public void verifyMultipleWindows()
	{
		driver.get("https://the-internet.herokuapp.com/windows");
		String parentWindow=driver.getWindowHandle();
		System.out.println("Parent Window ID  "+parentWindow);
		driver.findElement(By.linkText("Click Here")).click();
		Set<String> allWindows = driver.getWindowHandles();

		System.out.println("All Window IDs: " + allWindows);
		
		for(String window: allWindows)
		{
			if(!window.equals(parentWindow))
			{
				driver.switchTo().window(window);
			}
		}
		String childTitle=driver.getTitle();
		System.out.println("Child window Title: "+childTitle);
		Assert.assertEquals(childTitle, "New Window");
		driver.close();
		
		driver.switchTo().window(parentWindow);
		String parentTitle = driver.getTitle();

		System.out.println("Parent Window Title: " + parentTitle);

		Assert.assertEquals(parentTitle, "The Internet");
	}
}
