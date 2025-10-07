package ui;

import org.testng.Assert;
import org.testng.annotations.Test;

import common.BaseTest;

public class ReportGen2 extends BaseTest{

	@Test
	public void reportstest1() {
		System.out.println("Print Reports Test1");
	}
	
	@Test
	public void reportstest2() {
		System.out.println("Print Reports Test2");
	}

	@Test
	public void reportstest3() {
		System.out.println("Print Reports Test3");
	}

	@Test
	public void reportstest4() {
		System.out.println("Print Reports Test4");
		driver.get("https://salesforce.com");
		Assert.assertTrue(false);
		
	}

}
