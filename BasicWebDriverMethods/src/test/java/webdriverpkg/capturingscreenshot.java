package webdriverpkg;

import java.io.File;
import java.io.IOException;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class capturingscreenshot {
	public static String browser="Chrome";
	public static WebDriver driver;
	public static void main(String[] args) throws InterruptedException, IOException {
		if(browser=="Chrome") {
			ChromeOptions co = new ChromeOptions();
			co.addArguments("--remote-allow-origins=*");
			WebDriverManager.chromedriver().setup();
			driver = new ChromeDriver(co);
			}
			else {
			WebDriverManager.edgedriver().setup();
			driver = new EdgeDriver();
			}
 
			Date currentdate= new Date();
			System.out.println(currentdate);
			String ss_datetime = currentdate.toString().replace(" ", "_").replace(":", "-");
			System.out.println(ss_datetime);
			
			driver.get("https://app32.contaquecloud.com/admin");
			driver.manage().window().maximize();
	
			File screenshotFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
			FileUtils.copyFile(screenshotFile, new File(".//screenshot/screen" + ss_datetime + ".png"));

	}

}
