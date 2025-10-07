package utilities;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Method;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.DataProvider;

public class ReadExcel {
	
/*	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		ReadExcel readxls = new ReadExcel();
		readxls.readexcel("login");
	}
*/
	@DataProvider(name="logindata")	
	public String[][] readexcel(Method m) throws EncryptedDocumentException, IOException {
		String excelsheetname = m.getName();
		File f = new File(System.getProperty("user.dir") + "\\src\\test\\resources\\testdata\\TestData.xlsx");
		FileInputStream fis = new FileInputStream(f);
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sheetname = wb.getSheet(excelsheetname);
		
		int rows = sheetname.getLastRowNum();
		
		Row rowcells = sheetname.getRow(0);
		int cols = rowcells.getLastCellNum();
		
		System.out.println(rows);
		System.out.println(cols);
		
		DataFormatter format = new DataFormatter();
		String testdata[][] = new String[rows][cols];
		for(int i=0;i<rows;i++) {
			for(int j=0;j<cols;j++) {
				testdata[i][j] = format.formatCellValue(sheetname.getRow(i+1).getCell(j));
				System.out.println(testdata[i][j]);
			}
		}
		
		return testdata;
	}
}
