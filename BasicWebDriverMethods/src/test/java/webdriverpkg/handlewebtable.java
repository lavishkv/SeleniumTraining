package webdriverpkg;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;


import io.github.bonigarcia.wdm.WebDriverManager;

public class handlewebtable {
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
			
			driver.get("https://www.marketindex.com.au/asx200");
			driver.manage().window().maximize();

			//Step1:Switch to frame which has particular table. If there is no frame, continue to Step2
			//Step2:Get numbers of rows
			//Step3:Get numbers of columns
			//Step4:Iterate rows and columns and get text and print it. 
			
			List<WebElement> rowelements = driver.findElements(By.xpath("//*[@id=\"sticky-table\"]/div/div/table/tbody/tr"));
			System.out.println(rowelements.size());
			int rowsize = rowelements.size();
			
			List<WebElement> columnelements = driver.findElements(By.xpath("//*[@id=\"sticky-table\"]/div/div/table/tbody/tr[1]/td"));
			System.out.println(columnelements.size());
			int colsize = columnelements.size();
			
			
			for (int i=1;i<=rowsize;i++) {
				for(int j=1;j<=colsize;j++) {
					System.out.print(driver.findElement(By.xpath("//*[@id=\"sticky-table\"]/div/div/table/tbody/tr["+  i  + "]/td["+  j  +"]")).getText());
				}
				System.out.println();
			}
	}

}
