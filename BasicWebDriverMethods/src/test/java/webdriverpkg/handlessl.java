package webdriverpkg;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.remote.CapabilityType;
import org.openqa.selenium.remote.DesiredCapabilities;

import io.github.bonigarcia.wdm.WebDriverManager;

public class handlessl {
	public static String browser = "Edge";
	public static WebDriver driver;

	public static void main(String[] args) throws InterruptedException, IOException {
		// Global Profile
		DesiredCapabilities dc = new DesiredCapabilities();
		
		if (browser == "Chrome") {
			WebDriverManager.chromedriver().setup();
		
			//dc.setAcceptInsecureCerts(true);
			dc.setCapability(CapabilityType.ACCEPT_INSECURE_CERTS, true);

			ChromeOptions co = new ChromeOptions();
			co.addArguments("--remote-allow-origins=*");
			co.merge(dc);
			
			driver = new ChromeDriver(co);
		} 
		
		else {
			WebDriverManager.edgedriver().setup();
			dc.setCapability(CapabilityType.ACCEPT_INSECURE_CERTS, true);
			EdgeOptions eo = new EdgeOptions();
			eo.merge(dc);
			driver = new EdgeDriver(eo);
		}
		
		driver.navigate().to("https://expired.badssl.com/");

	}

}
