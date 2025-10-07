package takassign;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class takassign {
	public static String browser="Chrome";
	public static String userlanguage="Hindi";
	public static WebDriver driver;
	public static void main(String[] args) {
		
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
		driver.get("https://thesportstak.com/");
		driver.manage().window().maximize();
		
		WebElement languageloc = driver.findElement(By.xpath("//*[@id=\"__next\"]/div[2]/div[2]/div/div[1]/button[2]/span[1]"));
		
		String language = languageloc.getText();
		
		//To change page language in Hindi
		if(userlanguage.equals("Eng")) {
			if(language.equals("Hindi")) {
				System.out.println("Current Page Language is already in English");
				}
			else {
				languageloc.click();
				System.out.println("Now Page is in English Language");
			}
		}
		
		else {
			if(language.equals("Eng")) {
				System.out.println("Current Page Language is already in Hindi");
				}
			else {
				languageloc.click();
				System.out.println("Now Page is in Hindi Language");
			}
		}

		
	}

}
