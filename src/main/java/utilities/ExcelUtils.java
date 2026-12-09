package utilities;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.apache.poi.ss.usermodel.Sheet;

public class ExcelUtils {

	public static Workbook getWorkbook(String filePath) throws IOException 
	{

	    FileInputStream file = new FileInputStream(filePath);

	    Workbook workbook = WorkbookFactory.create(file);

	    return workbook;
	}
	public static Sheet getSheet(Workbook workbook, String sheetName) {

	    Sheet sheet = workbook.getSheet(sheetName);

	    return sheet;
	}
	public static String getCellData(Sheet sheet, int rowNum, int colNum) {

	    return sheet.getRow(rowNum).getCell(colNum).getStringCellValue();
	}
	
	public static int getRowCount(Sheet sheet) {
	    return sheet.getLastRowNum();
	}
}
