package ui;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;


public class LoginTestExternalFile {
	public static WebDriver driver;
	
	@Parameters({"browser"})
	@Test
	public void LoginTest(String browser) {
		
		if(browser.equals("Chrome")) {
			WebDriverManager.chromedriver().setup();
			ChromeOptions co = new ChromeOptions();
			co.addArguments("--remote-allow-origins=*");
			driver = new ChromeDriver(co);	
		}
		
		else if(browser.equals("Edge")) {
			WebDriverManager.edgedriver().setup();
			EdgeOptions eo = new EdgeOptions();
			eo.addArguments("--remote-allow-origins=*");
			driver = new EdgeDriver(eo);	
		}
		
		if(browser.equals("FireFox")) {
			WebDriverManager.firefoxdriver().setup();
			driver = new FirefoxDriver();	
		}
		
		driver.get("https://app32.contaquecloud.com/admin/");
		driver.findElement(By.id("contaqueloginUser")).sendKeys("admin");
		driver.findElement(By.id("contaqueloginPassword")).sendKeys("9876");
		driver.findElement(By.cssSelector("button[type='submit']")).click();
		driver.close();
	}
}
