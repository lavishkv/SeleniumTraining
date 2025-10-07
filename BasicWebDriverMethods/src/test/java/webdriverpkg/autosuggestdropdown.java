package webdriverpkg;


import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;


import io.github.bonigarcia.wdm.WebDriverManager;

public class autosuggestdropdown {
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
			
			driver.get("https://www.makemytrip.com/");
			driver.manage().window().maximize();

			WebElement fromCity = driver.findElement(By.xpath("//input[@id='fromCity']"));
			fromCity.sendKeys("goa");
			Thread.sleep(2000);
			fromCity.sendKeys(Keys.ARROW_DOWN);
			Thread.sleep(2000);
			fromCity.sendKeys(Keys.ENTER);
			Thread.sleep(2000);
			driver.quit();
	}

}
