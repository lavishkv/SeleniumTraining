package utilities;

import java.io.File;
import java.io.IOException;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;


import common.BaseTest;

public class CaptureScreenshot extends BaseTest {

	public void getScreenshot() throws IOException {
		Date currentdate = new Date();
		String datestr = currentdate.toString().replaceAll("[^A-Za-z0-9]","-");
		System.out.println(datestr);
		
		TakesScreenshot fss = (TakesScreenshot)driver;
		File ssfile = fss.getScreenshotAs(OutputType.FILE);
		
		FileUtils.copyFile(ssfile, new File(".//screenshot//" + datestr + ".png" ));
		}
}
