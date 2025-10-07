package ui;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DataProviderLogin {

	@Test(dataProvider = "login")
	public void LoginTest(String username,String password) {
		WebDriverManager.chromedriver().setup();
		ChromeOptions co = new ChromeOptions();
		co.addArguments("--remote-allow-origins=*");
		WebDriver driver = new ChromeDriver(co);
		driver.get("https://app32.contaquecloud.com/admin/");
		driver.findElement(By.id("contaqueloginUser")).sendKeys(username);
		driver.findElement(By.id("contaqueloginPassword")).sendKeys(password);
		driver.findElement(By.cssSelector("button[type='submit']")).click();
		driver.close();
	}
	
	@DataProvider(name = "login")
	public Object[][] dataset(){
		return new Object[][] {
			{"admin","1234"},
			{"admin","2345"},
			{"admin","3456"},
			{"admin","4567"},
			{"admin","9876"},
		};
	}
}
