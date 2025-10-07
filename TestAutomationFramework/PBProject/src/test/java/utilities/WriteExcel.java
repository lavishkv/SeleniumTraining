package utilities;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class WriteExcel {
	
	public static void writeexcel(int rownum, String name, String email, String income, String city, String nationality, String mobile, String afterloginurl) throws IOException {
		
		String filepath = "C:\\Users\\lavis\\eclipse-workspace\\TestAutomationFramework\\PBProject\\src\\test\\resources\\PBLoginOP.xlsx";
		String sheetname = "Sheet1";
		
		FileInputStream fis = new FileInputStream(filepath);
		XSSFWorkbook wb = new XSSFWorkbook(fis);
		XSSFSheet sheet = wb.getSheet(sheetname);
		
		System.out.println(rownum);
		Row row = sheet.getRow(rownum);
		if (row == null) {
			row = sheet.createRow(rownum);
		}
		
		Cell cellName = row.createCell(0);
		cellName.setCellValue(name);

		Cell cellEmail = row.createCell(1);
		cellEmail.setCellValue(email);

		Cell cellIncome = row.createCell(2);
		cellIncome.setCellValue(income);

		Cell cellCity = row.createCell(3);
		cellCity.setCellValue(city);

		Cell cellNationality = row.createCell(4);
		cellNationality.setCellValue(nationality);

		Cell cellMobile = row.createCell(5);
		cellMobile.setCellValue(mobile);

		Cell cellAfterLoginURL = row.createCell(6);
		cellAfterLoginURL.setCellValue(afterloginurl);

		fis.close();
		
		FileOutputStream fos = new FileOutputStream(filepath);
		wb.write(fos);
		wb.close();
		fos.close();
	}
}
