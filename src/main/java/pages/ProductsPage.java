package pages;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import utilities.WaitUtils;

import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;
import org.openqa.selenium.By;


public class ProductsPage 
{
	WebDriver driver;
	
	WaitUtils waitUtils;
	
	By CartIcon=By.className("shopping_cart_link");// Locator instrcutions// CartIcon is a locator variable
	By Bikelightproduct=By.id("add-to-cart-sauce-labs-bike-light");
	By productName = By.xpath("//div[text()='Sauce Labs Bike Light']");
	By productPrice= By.xpath("(//div[@class='inventory_item'])[2]//div[@class='inventory_item_price']");
	By products=By.xpath("//div[@class='inventory_item']");
	//By pprice=By.xpath("(//div[@class='inventory_item'])[2]/child::div[@class='inventory_item_description']/child::div[@class='pricebar']/div[@class='inventory_item_price']");
	
	public ProductsPage(WebDriver driver, WaitUtils waitUtils) // Constructor injection happens here 
	{
	    this.driver = driver;
	    this.waitUtils=waitUtils;
	}
	
	public void ClickCart()
	{
		waitUtils.waitForElementToBeClickable(CartIcon);
		 driver.findElement(CartIcon).click();
	}
	public void addBikelightproduct()
	{
		
		driver.findElement(Bikelightproduct).click();
	}
	
	public String productname()
	{
		return driver.findElement(productName).getText();
	}
	
	public String productPrice()
	{
		return driver.findElement(productPrice).getText();
	}
	public boolean areProductsDisplayed()
	{
		return driver.findElements(products).size()>0;
		
	}
	public boolean isProductsPageDisplayed()
	{
		return driver.getCurrentUrl().equals("https://www.saucedemo.com/inventory.html");
		
	}
	
	
	
	
}
