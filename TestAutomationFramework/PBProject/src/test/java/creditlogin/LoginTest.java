package creditlogin;

import org.testng.annotations.Test;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;
import utilities.ReadExcel;
import utilities.WriteExcel;

public class LoginTest {
	public static int rownum = 0;
	@Test(dataProviderClass = ReadExcel.class, dataProvider = "logindata")
	public static void login(String name, String email, String income, String city, String nationality, String mobile) throws InterruptedException, IOException {
			WebDriverManager.chromedriver().setup();
			ChromeOptions co = new ChromeOptions();
			co.addArguments("--remote-allow-origin=*");
			WebDriver driver = new ChromeDriver(co);
			driver.manage().window().maximize();
			
			driver.navigate().to("https://uaeqa.policybazaar.ae/credit-cards/apply/");
			Thread.sleep(2000);
			try {
				driver.findElement(By.xpath("//button[normalize-space()='Start New Search']")).click();
			}
			catch (Exception e) {
				System.out.println("New Search");
			}
			driver.findElement(By.xpath("//input[@id='name']")).sendKeys(name);
			driver.findElement(By.xpath("//input[@id='email']")).sendKeys(email);
			driver.findElement(By.xpath("//input[@id='income']")).sendKeys(income);
			Thread.sleep(2000);
			
			int actincome = Integer.parseInt(income);
			if(actincome>=5000 && actincome<=8000)
			{
				driver.findElement(By.xpath("//input[@id='hasUaeIncomeAccount-No']")).click();
			}
			
			else {
				System.out.println("Move Forward");
			}
			
			WebElement drpdwn1 = driver.findElement(By.xpath("//input[@id='field-city-Select City']"));
			drpdwn1.click();
			WebElement option1 = driver.findElement(By.xpath("//span[normalize-space()='" +city+ "']"));
			option1.click();
			//Thread.sleep(2000);
			
			WebElement drpdwn2 = driver.findElement(By.xpath("//input[@id='field-homeCountry-Select Nationality']"));
			drpdwn2.click();
			WebElement option2 = driver.findElement(By.xpath("//span[normalize-space()='" +nationality+ "']"));
			option2.click();
			//Thread.sleep(2000);
			
			driver.findElement(By.xpath("//input[@id='mo-number']")).sendKeys(mobile);
			driver.findElement(By.xpath("//button[normalize-space()='View Quotes']")).click();	
			Thread.sleep(2000);

			String afterloginurl = driver.getCurrentUrl();
			System.out.println("After Login URL: " +afterloginurl);
			
			WriteExcel.writeexcel(rownum ,name, email, income, city, nationality, mobile, afterloginurl);
			rownum = rownum +1;
			System.out.println("Back to main script");
			Thread.sleep(3000);
			driver.close();
			}
	}


