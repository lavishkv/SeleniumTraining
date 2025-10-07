package webdriverpkg;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;


import io.github.bonigarcia.wdm.WebDriverManager;

public class radiobtn {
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
			
			driver.get("https://www.singaporeair.com/en_UK/in/home?ds_rl=1012408&gclid=Cj0KCQjwtsCgBhDEARIsAE7RYh3SRc3K1Y9qbiTPlz9xAL0ocmrTWh0XcGYAH1pET2N1jNQ-epis4lQaAvr7EALw_wcB&gclsrc=aw.ds#/book/bookflight");
			driver.manage().window().maximize();

			WebElement radio1 = driver.findElement(By.xpath("//input[@id='bookFlights']"));
			radio1.click();
			Thread.sleep(2000);
			System.out.println(radio1.isSelected());
			WebElement radio2 = driver.findElement(By.xpath("//input[@id='redeemFlights']"));
			radio2.click();
			Thread.sleep(2000);
			System.out.println(radio2.isSelected());
			
			
	}

}
