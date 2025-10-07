package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Locators{
	public static String browser="Edge";
	public static WebDriver driver;
	public static void main(String[] args) {
		if(browser=="Chrome") {
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		}
		else {
		WebDriverManager.edgedriver().setup();
		driver = new EdgeDriver();
		}
		driver.get("https://app32.contaquecloud.com/admin");
		driver.manage().window().maximize();
		driver.findElement(By.id("contaqueloginUser")).sendKeys("test@verve.com");
		driver.findElement(By.name("contaqueloginPassword")).sendKeys("1234");
		driver.findElement(By.tagName("button")).click();
		driver.findElement(By.linkText("Campaign")).click();
		driver.findElement(By.partialLinkText("User")).click();
		driver.findElement(By.className("collapseIconImage")).click();
		driver.findElement(By.cssSelector("#agentDetailsDiv > a > span")).click();
		driver.findElement(By.xpath("//*[@id=\"agentDetailsDiv\"]/div/div/div/a[2]/div/div[2]")).click();
		System.out.print("Login Successfull");
		driver.close();
		
	}

}
