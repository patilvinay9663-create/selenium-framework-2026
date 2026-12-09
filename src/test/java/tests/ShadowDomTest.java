package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;
import base.BaseTest;

public class ShadowDomTest extends BaseTest {

    @Test
    public void shadowDomTest() {

        driver.get("https://www.selenium.dev/selenium/web/shadowRootPage.html");

        WebElement shadowHost = driver.findElement(
        	    By.cssSelector("custom-checkbox-element")
        	);

        	SearchContext shadowRoot = shadowHost.getShadowRoot();

        	WebElement shadowContent = shadowRoot.findElement(
        	    By.cssSelector("input[type='checkbox']")
        	);

        	System.out.println(shadowContent.isDisplayed());
        	shadowContent.click();

        	System.out.println(shadowContent.isSelected());
    }
}