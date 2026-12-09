package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import java.util.List;

public class DropdownTest extends BaseTest {

    @Test
    public void verifyDropdownSelection()
    {

        driver.get("https://the-internet.herokuapp.com/dropdown");

        WebElement dropdownElement = driver.findElement(By.id("dropdown"));

        Select select = new Select(dropdownElement);

        select.selectByVisibleText("Option 2");
        
        List<WebElement> options = select.getOptions();

        for(WebElement option : options)
        {
            System.out.println(option.getText());
        }

        System.out.println("Multiple selection: " + select.isMultiple());

        String selectedOption = select.getFirstSelectedOption().getText();

        Assert.assertEquals(selectedOption, "Option 2");
    }
}