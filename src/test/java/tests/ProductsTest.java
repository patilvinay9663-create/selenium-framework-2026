
package tests;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;

public class ProductsTest extends BaseTest {

    @Test
    public void verifyAllProductNames() {

        loginToApplication();

        List<WebElement> productElements = driver.findElements(
                By.className("inventory_item_name"));

        ArrayList<String> productNames = new ArrayList<>();

        for (WebElement product : productElements) {
            productNames.add(product.getText());
        }

        for (String name : productNames) {
            System.out.println(name);
        }

        Assert.assertEquals(productNames.size(), 6,
                "Expected 6 products, but the actual count is different.");
    }
}
