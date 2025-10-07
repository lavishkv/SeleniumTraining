package webdriverpkg;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;


import io.github.bonigarcia.wdm.WebDriverManager;

public class windowshandle {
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
			
			driver.get("https://www.salesforce.com/in/?ir=1");
			driver.manage().window().maximize();
			
			driver.findElement(By.xpath("//*[@id=\"main\"]/div[2]/div/div/div/div[2]/div[1]/div[1]/div[3]/div/div[1]/div/a/span")).click();
			Set<String> windowhandles = driver.getWindowHandles();
			System.out.println(windowhandles);
			
			Iterator<String> iterator = windowhandles.iterator();
			String parentwindow= iterator.next();
			String childwindow= iterator.next();
			
			System.out.println(parentwindow);
			System.out.println(childwindow);
			
			driver.switchTo().window(childwindow);
			Thread.sleep(2000);
			driver.findElement(By.name("UserFirstName")).sendKeys("Lavish");
			Thread.sleep(2000);
			driver.findElement(By.name("UserLastName")).sendKeys("Kumar");
			Thread.sleep(2000);
			driver.switchTo().window(parentwindow);
			Thread.sleep(2000);
			driver.quit();
	}

}
