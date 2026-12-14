
package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.ProductsPage;
import pages.CartPage;
import pages.CheckoutPage;
import org.testng.annotations.Listeners;
import listeners.TestListener;

// Register TestListener with this test class
@Listeners(TestListener.class)

public class CartTest extends BaseTest {

    CartPage cartPage;

    @BeforeMethod
    public void loginBeforeTest() {
        loginToApplication();
    }

    public void navigateCart() {
        ProductsPage productPage = new ProductsPage(driver, waitUtils);
        productPage.ClickCart();
        cartPage = new CartPage(driver, waitUtils);
    }

    @Test
    public void verifyCartPage() {
        navigateCart();
        Assert.assertTrue(cartPage.isCartPageDisplayed());
    }

    @Test
    public void verifyCartPageTitle() {
        navigateCart();
        Assert.assertEquals(driver.getTitle(), "Swag Labs");
    }

    @Test
    public void verifyCartHead() {
        navigateCart();
        Assert.assertTrue(cartPage.isCartHeadingDisplayed());
    }

    @Test
    public void verifyContinueShopingButton() {
        navigateCart();
        Assert.assertTrue(cartPage.isContinueButtonDisplayed());
    }

    @Test
    public void verifyCheckoutButton() {
        navigateCart();
        Assert.assertTrue(cartPage.ischecKoutbtndisplayed());
    }

    @Test
    public void verifyproductinCart() {
        ProductsPage productPage = new ProductsPage(driver, waitUtils);
        String nameinProductPage = productPage.productname();

        productPage.addBikelightproduct();
        productPage.ClickCart();

        cartPage = new CartPage(driver, waitUtils);
        String nameinCartPage = cartPage.productname();

        Assert.assertEquals(nameinProductPage, nameinCartPage);
    }

    @Test(priority = -1)
    public void verifyProductPrice() {
        ProductsPage productPage = new ProductsPage(driver, waitUtils);
        String productPrice = productPage.productPrice();

        System.out.println(productPrice);

        productPage.addBikelightproduct();
        productPage.ClickCart();

        cartPage = new CartPage(driver, waitUtils);
        String cartProductPrice = cartPage.productPrice();

        System.out.println("Cart Price is " + cartProductPrice);

        Assert.assertEquals(productPrice, cartProductPrice);
    }

    @Test
    public void verifyQty() {
        ProductsPage productPage = new ProductsPage(driver, waitUtils);

        productPage.addBikelightproduct();
        productPage.ClickCart();

        cartPage = new CartPage(driver, waitUtils);

        Assert.assertEquals(cartPage.cartQty(), "1");
        System.out.println(cartPage.cartQty());
    }

    @Test
    public void removeCart() {
        ProductsPage productPage = new ProductsPage(driver, waitUtils);

        productPage.addBikelightproduct();
        productPage.ClickCart();

        cartPage = new CartPage(driver, waitUtils);
        cartPage.remove();

        Assert.assertFalse(cartPage.isProductDisplayed());
        System.out.println(cartPage.isProductDisplayed());
    }

    @Test(priority = -2)
    public void verifyPrdctsAfterContinueBtn() {
        ProductsPage productPage = new ProductsPage(driver, waitUtils);

        productPage.addBikelightproduct();
        productPage.ClickCart();

        cartPage = new CartPage(driver, waitUtils);
        cartPage.clickContinueShopping();

        Assert.assertTrue(productPage.areProductsDisplayed());
        Assert.assertTrue(productPage.isProductsPageDisplayed());
    }

    @Test
    public void verifyCheckoutButtonFunctionality() {
        ProductsPage productPage = new ProductsPage(driver, waitUtils);

        productPage.addBikelightproduct();
        productPage.ClickCart();

        cartPage = new CartPage(driver, waitUtils);
        cartPage.checkout();

        CheckoutPage checkoutPage = new CheckoutPage(driver, waitUtils);

        Assert.assertTrue(checkoutPage.isCheckoutInformationPageDisplayed());
    }
}
