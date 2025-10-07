package webdriverpkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class selectdropdown {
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
			
			driver.get("https://www.spotify.com/in-en/signup");
			driver.manage().window().maximize();
			WebElement DrpDwn = driver.findElement(By.xpath("//select[@name='month']"));
			Select slctdrpdwn = new Select(DrpDwn);
			
			slctdrpdwn.selectByIndex(1);
			Thread.sleep(2000);
			slctdrpdwn.selectByValue("04");
			Thread.sleep(2000);
			slctdrpdwn.selectByVisibleText("July");
			Thread.sleep(2000);
			driver.quit();
			
	}

}
