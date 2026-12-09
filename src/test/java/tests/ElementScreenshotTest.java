package tests;

import java.io.File;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.annotations.Test;
import base.BaseTest;

public class ElementScreenshotTest extends BaseTest {

    @Test
    public void elementScreenshotTest() {

        driver.get("https://www.saucedemo.com/");

        WebElement loginButton = driver.findElement(By.id("login-button"));

        File source = loginButton.getScreenshotAs(OutputType.FILE);

        File destination = new File("screenshots/loginButton.png");

        source.renameTo(destination);
    }
}