package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.locators.RelativeLocator;
import org.testng.annotations.Test;

import base.BaseTest;

public class RelativeLocatorTest extends BaseTest {

    @Test
    public void relativeLocatorTest() {

        driver.get("https://www.saucedemo.com/");

        WebElement username = driver.findElement(By.id("user-name"));

        WebElement password = driver.findElement(
            RelativeLocator.with(By.tagName("input")).below(username)
        );

        System.out.println(password.getAttribute("id"));
    }
}