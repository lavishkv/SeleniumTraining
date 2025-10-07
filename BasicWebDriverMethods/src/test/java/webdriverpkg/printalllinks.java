package webdriverpkg;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;


import io.github.bonigarcia.wdm.WebDriverManager;

public class printalllinks {
	public static String browser="Chrome";
	public static WebDriver driver;
	public static void main(String[] args){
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

			List<WebElement> totaltags = driver.findElements(By.tagName("a"));
			System.out.println("Total No. of Tags are:"+totaltags.size());
			
			for(int i=0;i<totaltags.size();i++) {
				System.out.println("Total Links on Page are : "+totaltags.get(i).getAttribute("href"));
			}
			driver.quit();
	}

}
