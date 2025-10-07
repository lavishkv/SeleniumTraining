package webdriverpkg;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class basicwebdrivermethods {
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
			String currentURL = driver.getCurrentUrl();
			System.out.println(currentURL);
			String currentTitle = driver.getTitle();
			System.out.println(currentTitle);
			//String PageSource = driver.getPageSource();
			//System.out.println(PageSource);			
			driver.findElement(By.id("contaqueloginUser")).sendKeys("test@verve.com");
			driver.findElement(By.id("contaqueloginPassword")).sendKeys("1234");
			driver.findElement(By.tagName("button")).click();
			System.out.println("Admin Login Successfull");
			
			//List<WebElement> SideBarMenu = driver.findElements(By.xpath("//ul[@id='sidebar-menu']"));
			//System.out.println(SideBarMenu);
			driver.navigate().to("https://www.w3schools.com/");				
			String WebHandle = driver.getWindowHandle();
			System.out.println(WebHandle);
			
			driver.findElement(By.xpath("//*[@id=\"main\"]/div[3]/div/div[2]/div/a")).click();
			Set<String> WebHandles = driver.getWindowHandles();
			System.out.println(WebHandles);
			//driver.quit();
			//driver.close();
	}

}
