package base;

import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;


import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseTest {
	
	public static Properties prop1 = new Properties();
	public static Properties prop2 = new Properties();
	public static FileReader fr1;
	public static FileReader fr2;
	public static WebDriver driver;

	@BeforeMethod
	public void launch() throws IOException 
	{	
		if(driver==null) {
			System.out.println(System.getProperty("user.dir"));
			fr1 = new FileReader(System.getProperty("user.dir") + "\\src\\test\\resources\\configfiles\\properties");
			fr2 = new FileReader(System.getProperty("user.dir") + "\\src\\test\\resources\\configfiles\\locators");
			prop1.load(fr1);
			prop2.load(fr2);
		}
		if(prop1.getProperty("browser").equalsIgnoreCase("chrome")) {
			WebDriverManager.chromedriver().setup();
			ChromeOptions co = new ChromeOptions();
			co.addArguments("--remote-allow-origin=*");
			driver = new ChromeDriver(co);
			driver.get(prop1.getProperty("zoho_login_url"));
		}
		else if(prop1.getProperty("browser").equalsIgnoreCase("edge")) {
			WebDriverManager.edgedriver().setup();
			EdgeOptions eo = new EdgeOptions();
			eo.addArguments("--remote-allow-origin=*");
			driver = new EdgeDriver(eo);
			driver.get(prop1.getProperty("zoho_login_url"));
		}
	}
	
	@AfterMethod
	public void close() {
		driver.close();
		System.out.println("Browser Close Successfully");
	}

}
