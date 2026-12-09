package tests;

import org.openqa.selenium.By;
import org.testng.annotations.Test;
import org.openqa.selenium.Alert;
import org.testng.Assert;

import base.BaseTest;

public class AlertTest extends BaseTest {

	
	By jsAlert= By.xpath("//button[text()='Click for JS Alert']");
	By jsConfirm= By.xpath("//button[text()='Click for JS Confirm']");
	By jsPrompt= By.xpath("//button[text()='Click for JS Prompt']");
	By resultText = By.id("result");
	
	@Test
	public void verifyJavaScriptAlert()
	{
		driver.get("https://the-internet.herokuapp.com/javascript_alerts?");
		driver.findElement(jsAlert).click();
		Alert alert=driver.switchTo().alert();
		
		System.out.println(alert.getText());
		alert.accept();	
	}
	@Test
	public void verifyJavaScriptConfirm()
	{
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		driver.findElement(jsConfirm).click();
		Alert jsalertconfirm=driver.switchTo().alert();
		System.out.println(jsalertconfirm.getText());
		jsalertconfirm.dismiss();
	}
	@Test
	public void verifyJavaScriptPrompt()
	{
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		driver.findElement(jsPrompt).click();
		Alert javaPrompt=driver.switchTo().alert();
		javaPrompt.sendKeys("Vinay");
		javaPrompt.accept();
		System.out.println(driver.findElement(resultText).getText());
		Assert.assertEquals(
			    driver.findElement(resultText).getText(),
			    "You entered: Vinay"
			);
	}
	
	
}
