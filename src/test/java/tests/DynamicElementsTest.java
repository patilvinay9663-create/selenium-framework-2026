
package tests;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import base.BaseTest;

public class DynamicElementsTest extends BaseTest {

    @Test
    public void verifyDynamicErrorMessage() {

        driver.get("https://www.saucedemo.com/");

        driver.findElement(By.id("user-name")).sendKeys("wrong_user");
        driver.findElement(By.id("password")).sendKeys("wrong_password");
        driver.findElement(By.id("login-button")).click();

        By errorLocator = By.cssSelector("[data-test='error']");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement element = wait.until(
            ExpectedConditions.visibilityOfElementLocated(errorLocator)
        );

        String errorText = element.getText();
        System.out.println("Error message: " + errorText);

        driver.findElement(By.id("user-name")).clear();
        driver.findElement(By.id("user-name")).sendKeys("standard_user");

        driver.findElement(By.id("password")).clear();
        driver.findElement(By.id("password")).sendKeys("secret_sauce");

        By buttonLocator = By.id("login-button");

        wait.until(
            ExpectedConditions.elementToBeClickable(buttonLocator)
        ).click();

        // Wait until the Products page is displayed
        By productsList = By.className("inventory_list");

        wait.until(
            ExpectedConditions.visibilityOfElementLocated(productsList)
        );

        wait.until(
            ExpectedConditions.invisibilityOfElementLocated(errorLocator)
        );

        System.out.println("Error disappeared");

        // Wait until Add to Cart button is clickable
        By addToCart = By.id("add-to-cart-sauce-labs-backpack");

        wait.until(
            ExpectedConditions.elementToBeClickable(addToCart)
        ).click();

        // Wait until cart badge appears
        By cartBadge = By.className("shopping_cart_badge");

        WebElement badge = wait.until(
            ExpectedConditions.visibilityOfElementLocated(cartBadge)
        );

        System.out.println("Cart count: " + badge.getText());
    }

    @Test
    public void verifyStaleElement() {

        driver.get("https://www.saucedemo.com/");

        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

        WebElement addButton = driver.findElement(
            By.id("add-to-cart-sauce-labs-backpack")
        );

        addButton.click();

        try {
            System.out.println("Old button text: " + addButton.getText());
        }
        catch (StaleElementReferenceException e) {

            System.out.println("Element became stale. Locating again.");

            WebElement updatedButton = driver.findElement(
                By.id("remove-sauce-labs-backpack")
            );

            System.out.println("Updated button text: " + updatedButton.getText());
        }
    }

    @Test
    public void verifyDynamicLocator() {

        driver.get("https://www.saucedemo.com/");

        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

        By backpackButton = By.cssSelector("button[id*='sauce-labs-backpack']");

        WebElement button = driver.findElement(backpackButton);
        System.out.println("Before click: " + button.getText());

        button.click();

        wait.until(ExpectedConditions.textToBePresentInElementLocated(
            backpackButton, "Remove"
        ));

        WebElement updatedButton = driver.findElement(backpackButton);

        System.out.println("After click: " + updatedButton.getText());
    }

    @Test
    public void verifyStalenessOf() {

        driver.get("https://www.saucedemo.com/");

        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

        WebElement addButton = driver.findElement(
            By.id("add-to-cart-sauce-labs-backpack")
        );

        addButton.click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(ExpectedConditions.stalenessOf(addButton));

        System.out.println("Old element is no longer attached to DOM");

        WebElement removeButton = driver.findElement(
            By.id("remove-sauce-labs-backpack")
        );

        System.out.println("Updated button: " + removeButton.getText());
    }
}
