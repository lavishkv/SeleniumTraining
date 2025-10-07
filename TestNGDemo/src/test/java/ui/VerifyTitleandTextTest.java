package ui;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import io.github.bonigarcia.wdm.WebDriverManager;

public class VerifyTitleandTextTest {
	
	@Test
	public void Titletest() throws InterruptedException {
		ChromeOptions co = new ChromeOptions();
		co.addArguments("--remote-allow-origins=*");
		WebDriverManager.chromedriver().setup();
		ChromeDriver driver = new ChromeDriver(co);
		
		String expectedtitle = "Online Shopping Site for qwer Mobiles, Electronics, Furniture, Grocery, Lifestyle, Books & More. Best Offers!";
		String expectedtext = "Loginqwer";
		
		SoftAssert sa = new SoftAssert();
		
		driver.get("https://www.flipkart.com/");
	
		System.out.println("Verify Title");
		String actualtitle = driver.getTitle();
		sa.assertEquals(actualtitle,expectedtitle,"Title Verification Failed");
		
		Thread.sleep(2000);
		
		System.out.println("Verify Text");
		String actualtext = driver.findElement(By.xpath("//*[@id=\"container\"]/div/div[1]/div[1]/div[2]/div[3]/div/div/div/a")).getText();
		sa.assertEquals(actualtext, expectedtext,"Text Verification Failed");
		
		
		System.out.println("Closing Browser");
		driver.quit();
		
		sa.assertAll();
	}
}
