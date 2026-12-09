package testdata;

import org.testng.annotations.DataProvider;
import org.apache.poi.ss.usermodel.Workbook;

import java.io.IOException;

import org.apache.poi.ss.usermodel.Sheet;
import utilities.ExcelUtils;

public class ExcelDataProvider {

	@DataProvider(name = "loginData")
	public Object[][] getLoginData() throws IOException
	{
		String filePath = "src/test/resources/testdata/login data.xlsx";
		Workbook workbook = ExcelUtils.getWorkbook(filePath);
		Sheet sheet = ExcelUtils.getSheet(workbook, "Sheet1");
		int rowCount = ExcelUtils.getRowCount(sheet);
		return null;
	}
}
