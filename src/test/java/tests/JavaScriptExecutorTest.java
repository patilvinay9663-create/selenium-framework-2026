package tests;

import org.openqa.selenium.JavascriptExecutor;
import org.testng.annotations.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import base.BaseTest;

public class JavaScriptExecutorTest extends BaseTest {

	@Test
	public void javaScriptTest()
	{
		driver.get("https://the-internet.herokuapp.com/infinite_scroll");
		JavascriptExecutor  js=(JavascriptExecutor)driver;
		
		js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
		WebElement element = driver.findElement(By.xpath("//div[@class='jscroll-added']"));
		js.executeScript("arguments[0].scrollIntoView(true);", element);
		
		String title=(String)js.executeScript("return document.title;");
		String URL=(String)js.executeScript("return window.location.href;");
		
		System.out.println(title);
		System.out.println(URL);
		WebElement element1 = driver.findElement(By.xpath("//div[@class='jscroll-added']"));

		js.executeScript("arguments[0].style.border='3px solid red';", element1);
	}
	
}
