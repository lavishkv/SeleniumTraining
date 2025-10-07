package utilities;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.DataProvider;


public class ReadExcel {
	
	@DataProvider(name="logindata")
	public String[][] readexcel() throws IOException {
		
		String filepath = "C:\\Users\\lavis\\eclipse-workspace\\TestAutomationFramework\\PBProject\\src\\test\\resources\\PBLogin.xlsx";
		String sheetname = "Sheet1";
		
		FileInputStream fis = new FileInputStream(filepath);
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sheet = wb.getSheet(sheetname);
		
	
		int rowcount = sheet.getLastRowNum();

		Row rows = sheet.getRow(0);
		int colcount = rows.getLastCellNum();
		
		//System.out.println(rowcount);
		//System.out.println(colcount);
		
		DataFormatter format = new DataFormatter();
		String testdata[][] = new String[rowcount][colcount];
		for(int i=0;i<rowcount;i++) {
			for (int j=0;j<colcount;j++) {
				testdata[i][j] = format.formatCellValue(sheet.getRow(i+1).getCell(j));
				//System.out.println(testdata[i][j]);
			}
		}
		wb.close();
		fis.close();
		return testdata;
	}
}
