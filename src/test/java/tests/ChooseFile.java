package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;

public class ChooseFile extends BaseTest {

	By fileloc=By.xpath("//input[@type='file']");
	By uploadBtn = By.id("file-submit");
	By uploadedFile = By.id("uploaded-files");
	
	@Test
	public void fileUpload()
	{
		driver.get("https://the-internet.herokuapp.com/upload?");
		WebElement file=driver.findElement(fileloc);
		file.sendKeys("C:\\Users\\HP\\Downloads\\Vinay_4+Years_QA_Resumee.pdf");
		driver.findElement(uploadBtn).click();
		
		String actualFilename=driver.findElement(uploadedFile).getText();
		System.out.println("Actual file name is "+actualFilename);
		Assert.assertEquals(actualFilename, "Vinay_4+Years_QA_Resumee.pdf");
		
	}
	
}
