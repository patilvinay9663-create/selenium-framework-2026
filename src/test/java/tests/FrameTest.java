
package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;

public class FrameTest extends BaseTest {

    By frame = By.id("mce_0_ifr");
    By editor = By.id("tinymce");

    @Test
    public void verifyFrame()
    {
        driver.get("https://the-internet.herokuapp.com/iframe");

        // Switch into the iFrame
        WebElement frameElement = driver.findElement(frame);
        driver.switchTo().frame(frameElement);

        // Interact with the editor
        WebElement editorElement = driver.findElement(editor);

        editorElement.click();

        editorElement.sendKeys(Keys.CONTROL, "a");
        editorElement.sendKeys(Keys.BACK_SPACE);

        editorElement.sendKeys("Vinay");

        // Verify entered text
        String actualText = editorElement.getText();

        System.out.println("Actual text: " + actualText);

        Assert.assertEquals(actualText, "Vinay");

        // Switch back to the main webpage
        driver.switchTo().defaultContent();
    }
}
