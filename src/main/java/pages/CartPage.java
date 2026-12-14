
package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utilities.WaitUtils;

public class CartPage {

    WebDriver driver;
    WaitUtils waitUtils;

    By cartHeading = By.xpath("//span[text()='Your Cart']");

    By CntueShpButton = By.id("continue-shopping");

    By checkoutButton = By.id("checkout");

    By productName = By.xpath("//div[text()='Sauce Labs Bike Light']");

    By productPrice = By.xpath(
            "//div[@class='cart_item_label']//div[@class='inventory_item_price']");

    By Qty = By.className("cart_quantity");

    By removeproduct = By.id("remove-sauce-labs-bike-light");

    public CartPage(WebDriver driver, WaitUtils waitUtils) {
        this.driver = driver;
        this.waitUtils = waitUtils;
    }

    public boolean isCartPageDisplayed() {
        return driver.getCurrentUrl().equals(
                "https://www.saucedemo.com/cart.html");
    }

    public boolean isCartHeadingDisplayed() {
        String head = driver.findElement(cartHeading).getText();
        return head.equals("Your Cart");
    }

    public boolean isContinueButtonDisplayed() {
        return driver.findElement(CntueShpButton).isDisplayed();
    }

    public void clickContinueShopping() {
        waitUtils.waitForElementToBeClickable(CntueShpButton);
        driver.findElement(CntueShpButton).click();
    }

    public boolean ischecKoutbtndisplayed() {
        return driver.findElement(checkoutButton).isDisplayed();
    }

    public String productname() {
        return driver.findElement(productName).getText();
    }

    public String productPrice() {
        return driver.findElement(productPrice).getText();
    }

    public String cartQty() {
        return driver.findElement(Qty).getText();
    }

    public void remove() {
        driver.findElement(removeproduct).click();
    }

    public boolean isProductDisplayed() {
        return driver.findElements(productName).size() > 0;
    }

    public void checkout() {
        waitUtils.waitForElementToBeClickable(checkoutButton);
        driver.findElement(checkoutButton).click();
    }
}
