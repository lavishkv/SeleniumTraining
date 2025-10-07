package mvnpkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class mvnclass {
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
		driver.findElement(By.id("contaqueloginPassword")).sendKeys("1234");
		driver.findElement(By.tagName("button")).click();
		System.out.print("Login Successfull");
		driver.close();
	}

}
