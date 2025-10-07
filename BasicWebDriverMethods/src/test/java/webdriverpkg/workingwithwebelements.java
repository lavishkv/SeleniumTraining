package webdriverpkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class workingwithwebelements {
		public static String browser="Chrome";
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
				
				driver.findElement(By.id("contaqueloginUser")).sendKeys("admin");
				driver.findElement(By.id("contaqueloginUser")).clear();
				System.out.println(driver.findElement(By.id("contaqueloginUser")).getAttribute("name"));
				System.out.println(driver.findElement(By.id("contaqueloginUser")).getCssValue("font-family"));
				System.out.println(driver.findElement(By.id("contaqueloginUser")).getLocation());
				System.out.println(driver.findElement(By.id("contaqueloginUser")).getSize());
				System.out.println(driver.findElement(By.id("contaqueloginUser")).getTagName());
				System.out.println(driver.findElement(By.tagName("button")).getText());
				System.out.println(driver.findElement(By.tagName("button")).isDisplayed());
				System.out.println(driver.findElement(By.tagName("button")).isEnabled());
				System.out.println(driver.findElement(By.tagName("button")).isSelected());
				driver.findElement(By.tagName("button")).click();
				driver.quit();
				
	}

}
