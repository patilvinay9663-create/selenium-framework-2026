package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utilities.WaitUtils;

public class CheckoutPage {

	WebDriver driver;
	WaitUtils waitUtils;
	
	By firstName= By.id("first-name");
	By lastName=By.id("last-name");
	By postalCode=By.id("postal-code");
	By cancelBtn= By.id("cancel");
	By continueBtn=By.id("continue");
	
	
	public CheckoutPage(WebDriver driver, WaitUtils waitUtils)
	{
		this.driver=driver;
		this.waitUtils=waitUtils;
	}
	
	public void enterFirstName()
	{
		driver.findElement(firstName).sendKeys("Vinay");
	}
	
	public void enterLastName()
	{
		driver.findElement(lastName).sendKeys("P");
	}
	public void enterPostalCode()
	{
		driver.findElement(postalCode).sendKeys("12345");
	}
	
	public void completeCheckoutInformation()
	{
		enterFirstName();
		enterLastName();
		enterPostalCode();
		waitUtils.waitForElementToBeClickable(continueBtn);
		driver.findElement(continueBtn).click();
		
	}
	
	public boolean isFirstNameDisplayed()
	{
	    return driver.findElement(firstName).isDisplayed();
	}
	
	public boolean isCheckoutInformationPageDisplayed()
	{
		return driver.getCurrentUrl().equals("https://www.saucedemo.com/checkout-step-one.html");
		
	}
	
}
