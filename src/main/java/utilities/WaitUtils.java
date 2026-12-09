package utilities;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;


public class WaitUtils {

	WebDriver driver;
	WebDriverWait wait;
	
	
	public WaitUtils(WebDriver driver, WebDriverWait wait)
	{
		this.driver=driver;
		this.wait=wait;
	}
	
	
	public void waitForElementToBeClickable(By locator)
	{
	    wait.until(ExpectedConditions.elementToBeClickable(locator));
	}
	public void waitForElementToBeVisible(By locator)
	{
	    wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
	}
	public void waitForElementToDisappear(By locator)
	{
	    wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
	}
	
	public void fluentWaitForElement(By locator)
	{
	    Wait<WebDriver> fluentWait = new FluentWait<>(driver)
	            .withTimeout(Duration.ofSeconds(20))
	            .pollingEvery(Duration.ofSeconds(2))
	            .ignoring(NoSuchElementException.class);

	    fluentWait.until(ExpectedConditions.visibilityOfElementLocated(locator));
	}
	
	
	
	
	
}
