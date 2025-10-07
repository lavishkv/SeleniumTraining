package ui;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

@Test(groups = "testinggroup")
public class BeforeSuiteAfterSuite {	
	
	@BeforeSuite
	public void beforesuite() {
		System.out.println("Run this before suite");
	}
	
	@AfterSuite
	public void aftersuite() {
		System.out.println("Run this after suite");
	}
	
	@Test(groups = "testinggp1")
	public void test1() {
		System.out.println("Test1");
	}
	@Test(groups = "testinggp2")
	public void test2() {
		System.out.println("Test2");
	}
	@Test(groups = "testinggp1")
	public void test3() {
		System.out.println("Test3");
	}
	@Test(groups = "testinggp2")
	public void test4() {
		System.out.println("Test4");
	}
}
