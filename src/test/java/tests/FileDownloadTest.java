
package tests;

import java.io.File;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import base.BaseTest;

public class FileDownloadTest extends BaseTest {

    @BeforeMethod
    public void openDownloadPage() {
        driver.get("https://the-internet.herokuapp.com/download");
    }

    @Test
    public void downloadFile() throws InterruptedException {

        driver.findElement(By.linkText("Images.txt")).click();

        String downloadPath = System.getProperty("user.dir") + "\\downloads";

        File downloadedFile = new File(downloadPath + "\\Images.txt");

        int timeout = 20;

        for (int i = 0; i < timeout; i++) {

            if (downloadedFile.exists()) {
                break;
            }

            Thread.sleep(4000);
        }

        Assert.assertTrue(downloadedFile.exists(), "File download failed");
    }
}
