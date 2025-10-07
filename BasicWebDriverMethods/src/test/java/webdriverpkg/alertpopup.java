package webdriverpkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;


import io.github.bonigarcia.wdm.WebDriverManager;

public class alertpopup {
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
			
			driver.get("https://www.w3schools.com/jsref/tryit.asp?filename=tryjsref_alert");
			driver.manage().window().maximize();
			//driver.switchTo().frame(0);
			//driver.switchTo().frame("iframeResult");
			WebElement frameelement = driver.findElement(By.name("iframeResult"));
			driver.switchTo().frame(frameelement);
			System.out.println(driver.getTitle());
			Thread.sleep(2000);
			driver.findElement(By.xpath("/html/body/button")).click();
			Thread.sleep(2000);
			//driver.switchTo().alert().accept();
			//driver.switchTo().alert().dismiss();
			String alerttext = driver.switchTo().alert().getText();
			System.out.println(alerttext);
			driver.switchTo().alert().accept();
			//driver.switchTo().alert().sendKeys();   //when alert ask for input
			driver.switchTo().parentFrame();
			System.out.println(driver.getWindowHandle());
			driver.quit();
			
	}

}
