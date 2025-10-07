package webdriverpkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class slider {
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
			
			driver.get("https://jqueryui.com/slider/#colorpicker");
			driver.manage().window().maximize();
			
			driver.switchTo().frame(0);
			
			WebElement redpicker = driver.findElement(By.xpath("//*[@id=\"red\"]/div"));
			WebElement greenpicker = driver.findElement(By.xpath("//*[@id=\"green\"]/div"));
			WebElement bluepicker = driver.findElement(By.xpath("//*[@id=\"blue\"]/div"));
			
			
			Actions action = new Actions(driver);
			Thread.sleep(2000);
			action.dragAndDropBy(redpicker, 0 , 0).perform();
			Thread.sleep(2000);
			action.dragAndDropBy(greenpicker, 100, 100).perform();
			Thread.sleep(2000);
			action.dragAndDropBy(bluepicker, 0 , 0).perform();
			
			
			
	}

}
