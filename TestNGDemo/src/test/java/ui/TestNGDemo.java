package ui;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TestNGDemo {
	 
	
	@Test(priority = 1, description = "This is a Login Test")
	public void Login() {
		System.out.println("Login is successfull");
	}
	
	@Test(priority = 2, description = "This is a Logout Test")
	public void Logout() {
		System.out.println("Logout is successfull");
	}

	@BeforeTest
	public void beforetest() {
		System.out.println("This is going to run Before Test");
	}
	
	@AfterTest
	public void aftertest() {
		System.out.println("This is going to run After Test");
	}
	
	@BeforeMethod
	public void beforemethod() {
		System.out.println("This is going to run before each method");
	}
	
	@AfterMethod
	public void aftermethod() {
		System.out.println("This is going to run after each method");
	}

}
