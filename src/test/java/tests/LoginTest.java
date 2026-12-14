
package tests;

import base.BaseTest;
import org.testng.asserts.SoftAssert;
import org.testng.annotations.Test;
import org.testng.annotations.DataProvider;
import pages.LoginPage;
import java.io.IOException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.Sheet;
import utilities.ExcelUtils;

public class LoginTest extends BaseTest {

    @Test(groups = "smoke")
    public void verifyValidLogin() {

        logger.info("Starting valid login test");
        logger.info("Using configured username: {}", properties.getProperty("username"));

        loginToApplication();

        logger.info("Login form submitted using configured credentials");

        SoftAssert softAssert = new SoftAssert();

        softAssert.assertTrue(
                new LoginPage(driver).isLoginSuccessful(),
                "Login failed: Expected user to navigate to the Products page."
        );

        String expectedTitle = "Swag Labs";
        String actualTitle = driver.getTitle();

        softAssert.assertEquals(
                actualTitle,
                expectedTitle,
                "Page title validation failed."
        );

        softAssert.assertAll();

        logger.info("Valid login test passed");
    }

    @Test(priority = 1, dataProvider = "loginData")
    public void verifyInvalidLogin(String username, String password) {

        logger.info("Starting invalid login test for username: {}", username);

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(username, password);

        logger.info("Invalid login form submitted");

        SoftAssert softAssert = new SoftAssert();

        softAssert.assertFalse(
                loginPage.isLoginSuccessful(),
                "Login failed: Expected user to remain on the login page."
        );

        softAssert.assertNotEquals(
                driver.getCurrentUrl(),
                "https://www.saucedemo.com/inventory.html",
                "Invalid login should not navigate to the Products page."
        );

        softAssert.assertAll();

        logger.info("Invalid login test passed for username: {}", username);
    }

    @DataProvider(name = "loginData")
    public Object[][] getLoginData() throws IOException {

        String filePath = "src/test/resources/testdata/LoginData.xlsx";

        Workbook workbook = ExcelUtils.getWorkbook(filePath);
        Sheet sheet = ExcelUtils.getSheet(workbook, "Sheet1");

        int rowCount = ExcelUtils.getRowCount(sheet);

        Object[][] data = new Object[rowCount][2];

        for (int i = 1; i <= rowCount; i++) {

            data[i - 1][0] = ExcelUtils.getCellData(sheet, i, 0);
            data[i - 1][1] = ExcelUtils.getCellData(sheet, i, 1);
        }

        workbook.close();

        return data;
    }
 // Practising Git changes
    // Change made directly on GitHub for Git pull practice
 // Practising Git feature branch
    // autometic creating a build
}
