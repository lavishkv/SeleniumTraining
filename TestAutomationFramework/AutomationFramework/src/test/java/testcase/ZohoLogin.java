package testcase;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import base.BaseTest;
import utilities.ReadExcel;

public class ZohoLogin extends BaseTest{
	
	@Test(dataProviderClass = ReadExcel.class, dataProvider = "logindata")
	public static void zohologin(String username, String password) throws InterruptedException{
		
		driver.manage().window().maximize();
		driver.findElement(By.xpath(prop2.getProperty("signin_link_xpath"))).click();
		driver.findElement(By.xpath(prop2.getProperty("username_xpath"))).sendKeys(username);
		driver.findElement(By.xpath(prop2.getProperty("nextbtn_xpath"))).click();
		Thread.sleep(4000);
		driver.findElement(By.xpath(prop2.getProperty("password_xpath"))).sendKeys(password);
		driver.findElement(By.xpath(prop2.getProperty("signin_btn_xpath"))).click();
		Thread.sleep(4000);
		
	}
	
	/*	@DataProvider(name="logindata")
		public Object[][] dataset(){
			return new Object[][] {
				{"lavish1@gmail.com","1234"},
				{"lavish2@gmail.com","2345"},
				{"lavish3@gmail.com","3456"},
				{"lavishkumarvars123@gmail.com","Palav@2580"}
			};
		}
	*/

}
