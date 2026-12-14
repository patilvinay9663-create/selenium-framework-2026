
package tests;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;

public class ActionsTest extends BaseTest {

    @Test
    public void MouceActions() {

        driver.get("https://the-internet.herokuapp.com/hovers");

        Actions action = new Actions(driver);

        action.moveToElement(
                driver.findElement(By.xpath("//div[@class='figure']"))
        ).perform();

        boolean isDisplayed = driver.findElement(
                By.xpath("//h5[text()='name: user1']")
        ).isDisplayed();

        Assert.assertTrue(isDisplayed);
    }

    @Test
    public void rightClick() {

        driver.get("https://the-internet.herokuapp.com/context_menu");

        Actions action = new Actions(driver);

        By boxLocator = By.id("hot-spot");

        action.contextClick(driver.findElement(boxLocator)).perform();

        Alert alertPopup = driver.switchTo().alert();

        String alertMessage = alertPopup.getText();

        Assert.assertEquals(alertMessage, "You selected a context menu");

        alertPopup.accept();
    }

    @Test
    public void doubleClickTest() {

        driver.get("https://testautomationpractice.blogspot.com/");

        By copyButton = By.xpath("//button[text()='Copy Text']");

        Actions action = new Actions(driver);

        action.doubleClick(driver.findElement(copyButton)).perform();

        By field2 = By.id("field2");

        String field2Text = driver.findElement(field2).getAttribute("value");

        Assert.assertEquals(field2Text, "Hello World!");
    }

    @Test
    public void dragAndDropTest() {

        driver.get("https://demoqa.com/droppable");

        WebElement source = driver.findElement(By.id("draggable"));
        WebElement target = driver.findElement(By.id("droppable"));

        int sourceCenterX = source.getLocation().getX()
                + source.getSize().getWidth() / 2;

        int sourceCenterY = source.getLocation().getY()
                + source.getSize().getHeight() / 2;

        int targetCenterX = target.getLocation().getX()
                + target.getSize().getWidth() / 2;

        int targetCenterY = target.getLocation().getY()
                + target.getSize().getHeight() / 2;

        int xOffset = targetCenterX - sourceCenterX;
        int yOffset = targetCenterY - sourceCenterY;

        Actions action = new Actions(driver);

        action.clickAndHold(source)
              .pause(Duration.ofMillis(500))
              .moveByOffset(xOffset, yOffset)
              .pause(Duration.ofMillis(500))
              .release()
              .perform();

        String actualText = target.getText();

        Assert.assertEquals(actualText, "Dropped!");
    }
}
