package webdriverpkg;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;


import io.github.bonigarcia.wdm.WebDriverManager;

public class checkbox {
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
			
			driver.get("https://accounts.google.com/signup/v2/webcreateaccount?service=mail&continue=https%3A%2F%2Fmail.google.com%2Fmail%2Fe-11-6264055a576376776259f373a53af-2d980767bdd6a52a7a9c1d446297896c25821bb6&flowName=GlifWebSignIn&flowEntry=SignUp");
			driver.manage().window().maximize();

			WebElement checkbox = driver.findElement(By.cssSelector("input.VfPpkd-muHVFf-bMcfAe"));
			checkbox.click();
			Thread.sleep(2000);
			System.out.println(checkbox.isSelected());
			checkbox.click();
			Thread.sleep(2000);
			System.out.println(checkbox.isSelected());
			
	}

}
