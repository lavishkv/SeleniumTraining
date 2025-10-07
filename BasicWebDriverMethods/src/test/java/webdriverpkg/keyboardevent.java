package webdriverpkg;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class keyboardevent {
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
			
			driver.get("https://text-compare.com/");
			driver.manage().window().maximize();
			
			WebElement textarea1 = driver.findElement(By.id("inputText1"));
			WebElement textarea2 = driver.findElement(By.id("inputText2"));
			
			textarea1.sendKeys("Hello! How are you??");
			
			textarea2.sendKeys("Hiii! How are you??");
			Thread.sleep(2000);
			driver.findElement(By.cssSelector("button#compareButton")).click();

			Actions action = new Actions(driver);
			action.keyDown(textarea1, Keys.CONTROL).sendKeys("a").sendKeys("c").build().perform();	
			action.keyDown(textarea2, Keys.CONTROL).sendKeys("a").sendKeys("v").build().perform();
			
			driver.findElement(By.cssSelector("button#compareButton")).click();
			Thread.sleep(2000);
		
	}

}
