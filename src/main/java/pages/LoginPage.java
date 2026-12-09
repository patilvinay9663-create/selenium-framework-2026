package pages;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.By;

public class LoginPage 
{
	
	WebDriver driver;
	
	// Locators / Address of the locators
	
	private By usernameField = By.cssSelector("input#user-name"); //locator instructions for selenium and stored in an variable
	private By passwordField = By.xpath("//input[@id='password']");
	private By loginButton = By.xpath("//input[@value='Login']");
	
	public LoginPage(WebDriver driver)//Constructor: Why we have used?-> because it needs Login Page browser control to access the locators
	{
		this.driver = driver;
	}
	
	
	public void enterUsername(String username)
	{
		driver.findElement(usernameField).sendKeys(username);
	}
	public void enterPassword(String password)
	{
		driver.findElement(passwordField).sendKeys(password);
	}
	public void clickLogin()  	
	{
		driver.findElement(loginButton).click();
	}
	
	public void login(String username, String password) {

	    enterUsername(username);
	    enterPassword(password);
	    clickLogin();

	}
	
	
	public boolean isLoginSuccessful() {
		return driver.getCurrentUrl().equals("https://www.saucedemo.com/inventory.html");

	}

}
