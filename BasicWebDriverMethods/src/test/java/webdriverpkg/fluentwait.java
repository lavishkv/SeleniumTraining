package webdriverpkg;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class fluentwait {
	public static String browser="Chrome";
	public static WebDriver driver;
	public static void main(String[] args) throws InterruptedException {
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
			
			driver.get("https://www.flipkart.com/");
			driver.manage().window().maximize();
			driver.findElement(By.xpath("/html/body/div[2]/div/div/button")).click();
			WebElement grocery = driver.findElement(By.xpath("//*[@id=\"container\"]/div/div[2]/div/div/div[1]/a/div[2]"));
			WebElement electronics = driver.findElement(By.xpath("/html/body/div[1]/div/div[2]/div/div/div[4]/a/div[1]/div/img"));
			
			Actions action = new Actions(driver);
			action.moveToElement(grocery).perform();
			
			Thread.sleep(2000);
			
			action.moveToElement(electronics).perform();
			
			Wait<WebDriver> wait = new FluentWait<WebDriver>(driver)
				       .withTimeout(Duration.ofSeconds(30))
				       .pollingEvery(Duration.ofSeconds(2))
				       .withMessage("Polling Interval is: Two Seconds")
				       .ignoring(NoSuchElementException.class);
			
			//WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"container\"]/div/div[2]/div/div/div[4]/a/div[2]/div[2]/div[2]/div/div/div[1]/a[5]"))).click();
			
	}

}
