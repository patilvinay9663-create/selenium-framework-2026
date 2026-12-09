package utilities;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class ScreenshotUtility {

	// Reusable method that accepts the browser and desired screenshot name.
    public static String  captureScreenshot(WebDriver driver, String fileName)
            throws IOException {
    	
    // Convert the WebDriver reference into the TakesScreenshot interface type.
        TakesScreenshot ts = (TakesScreenshot) driver;

     // Capture the screenshot and temporarily store it as a File.
        File source = ts.getScreenshotAs(OutputType.FILE);

     // Define the screenshots folder in the project.
        Path folder = Path.of("screenshots");
        
     // Create the screenshots directory if it does not already exist.
        Files.createDirectories(folder);

     // Create the complete destination path for the screenshot
        Path destination = folder.resolve(fileName + ".png");

     // Copy the temporary screenshot file to the destination folder.
        Files.copy(source.toPath(), destination,
                StandardCopyOption.REPLACE_EXISTING);

        // Print a confirmation in the console.
        System.out.println("Screenshot captured successfully");
        return destination.toAbsolutePath().toString();
    }
}
