
package base;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import org.apache.logging.log4j.Logger;

import pages.LoginPage;
import utilities.WaitUtils;
import utilities.ConfigReader;
import utilities.Log;

public class BaseTest {

    protected WebDriver driver;
    protected Properties properties;
    protected WebDriverWait wait;
    protected WaitUtils waitUtils;
    protected Logger logger;

    @BeforeMethod
    public void setup() {

        logger = Log.getLogger(getClass());

        properties = ConfigReader.loadProperties();
        ConfigReader.validateProperties(properties);

        int timeout = Integer.parseInt(properties.getProperty("timeout"));
        String browser = properties.getProperty("browser");

        Map<String, Object> preferences = new HashMap<>();

        preferences.put("download.default_directory",
                System.getProperty("user.dir") + "\\downloads");

        preferences.put("download.prompt_for_download", false);
        preferences.put("download.directory_upgrade", true);
        preferences.put("safebrowsing.enabled", true);

        ChromeOptions options = new ChromeOptions();
        options.setExperimentalOption("prefs", preferences);

        logger.info("Starting browser: {}", browser);

        try {
            if (browser.equalsIgnoreCase("chrome")) {
                driver = new ChromeDriver(options);
                logger.info("Chrome browser launched successfully");
            } else {
                throw new IllegalArgumentException(
                        "Unsupported browser: " + browser);
            }
        } catch (Exception e) {
            logger.error("Browser initialization failed", e);
            throw e;
        }

        wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
        waitUtils = new WaitUtils(driver, wait);

        driver.manage().timeouts()
                .implicitlyWait(Duration.ofSeconds(timeout));

        logger.info("Opening application URL: {}",
                properties.getProperty("url"));

        driver.get(properties.getProperty("url"));

        logger.info("Application opened successfully");
    }

    protected void loginToApplication() {

        LoginPage loginPage = new LoginPage(driver);

        loginPage.login(
                properties.getProperty("username"),
                properties.getProperty("password"));
    }

    public WebDriver getDriver() {
        return driver;
    }
    
    @AfterMethod
    public void tearDown() {

        logger.info("Closing browser");

        try {
            if (driver != null) {
                driver.quit();
                logger.info("Browser closed successfully");
            }
        } catch (Exception e) {
            logger.error("Error while closing browser", e);
        }
    }
}
