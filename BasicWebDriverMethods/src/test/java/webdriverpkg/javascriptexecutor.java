package webdriverpkg;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;


import io.github.bonigarcia.wdm.WebDriverManager;

public class javascriptexecutor {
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
			
			
			//Print Title of Page
			JavascriptExecutor jse = (JavascriptExecutor) driver; 
			String script = "return document.title;";
			String title =  (String) jse.executeAsyncScript(script);
			System.out.println(title);
			
			//Click on button
			driver.switchTo().frame(0);
			jse.executeAsyncScript("myFunction()");
			Thread.sleep(2000);
			driver.switchTo().alert().getText();
			driver.switchTo().alert().accept();
			
			
	}

}
