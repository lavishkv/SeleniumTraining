package ui;

import org.testng.annotations.Test;

public class DataProviderTestFile {

	@Test(dataProvider = "data",dataProviderClass = DataProviderDataFile.class)
	public void Test1(String username, String password) {
		System.out.println("Username: " + username + " & " + "Password: " + password);
	}
	@Test(dataProvider = "data",dataProviderClass = DataProviderDataFile.class)
	public void Test2(String username, String password, String third) {
		System.out.println("Username: " + username + " & " + "Password: " + password);
	}
	@Test(dataProvider = "data",dataProviderClass = DataProviderDataFile.class)
	public void Test3(String username, String password, String third, String fourth) {
		System.out.println("Username: " + username + " & " + "Password: " + password);
	}
}
