package XPath;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;


public class XPath {
	public static String browser ="Chrome";
	public static WebDriver driver;
	public static void main(String[] args) {
		
		if(browser =="Chrome") {
			WebDriverManager.chromedriver().setup();
			driver = new ChromeDriver();	
		}
		else {
			WebDriverManager.edgedriver().setup();
			driver = new EdgeDriver();
		}
		


	}

}
