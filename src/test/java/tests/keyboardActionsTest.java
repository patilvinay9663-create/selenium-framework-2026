
package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;

public class keyboardActionsTest extends BaseTest {

    @Test
    public void keyboardActionsTestm() {

        driver.get("https://www.saucedemo.com/");

        WebElement username = driver.findElement(By.id("user-name"));
        WebElement password = driver.findElement(By.id("password"));

        // Enter username
        username.sendKeys("wrong_user");

        // Select all and replace username using CTRL + A
        Actions action = new Actions(driver);

        action.click(username)
              .keyDown(Keys.CONTROL)
              .sendKeys("a")
              .keyUp(Keys.CONTROL)
              .perform();

        username.sendKeys("standard_user");

        // Enter password
        password.sendKeys("secret_sauce");

        // Press ENTER to submit the login form
        password.sendKeys(Keys.ENTER);

        // Verify successful login
        boolean isProductsPageDisplayed =
                wait.until(driver ->
                    driver.getCurrentUrl().contains("inventory.html")
                );

        Assert.assertTrue(isProductsPageDisplayed,
                "Login was not successful");

        System.out.println("CTRL+A executed successfully");
        System.out.println("ENTER key executed successfully");
        System.out.println("Keyboard actions completed");
    }
}
