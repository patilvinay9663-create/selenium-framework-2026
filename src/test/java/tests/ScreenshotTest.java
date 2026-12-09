package tests;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.annotations.Test;

import base.BaseTest;
import utilities.ScreenshotUtility;

public class ScreenshotTest extends BaseTest {

	
	@Test
	public void captureScreenshot() throws Exception {

		ScreenshotUtility.captureScreenshot(driver, "loginPage");
	}
}
