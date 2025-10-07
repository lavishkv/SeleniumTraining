package webdriverpkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;


import io.github.bonigarcia.wdm.WebDriverManager;

public class test {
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
			
			driver.get("https://www.w3schools.com/");
			driver.manage().window().maximize();
			driver.findElement(By.xpath("//*[@id=\"search2\"]")).sendKeys("JavaScript Tutorial");
			driver.findElement(By.xpath("//*[@id=\"learntocode_searchbtn\"]")).click();
			String h1 = driver.findElement(By.xpath("//*[@id=\"main\"]/h1")).getText();
			System.out.println(h1);
			
			if(h1.contains("JavaScript Tutorial")) {
				System.out.println("We are on the correct page");
			}
			else {
				System.out.println("We are not on the correct page");
			}
			
	}

}
