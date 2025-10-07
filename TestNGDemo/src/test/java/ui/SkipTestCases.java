package ui;

import org.testng.SkipException;
import org.testng.annotations.Test;

@Test
public class SkipTestCases {	
	
	boolean datasetup = true;
	
	@Test(enabled = false)
	public void test1() {
		System.out.println("This test is getting skipped directly");
	}
	@Test
	public void test2() {
		System.out.println("Test2");
		throw new SkipException("Just want to skip this test");
	}
	@Test
	public void test3() {
		System.out.println("Test3");
		if(datasetup == true) {
			System.out.println("Execute the test");
		}
		else {
			System.out.println("Skip the test");
			throw new SkipException("Just want to skip this test");
		}
	}
	
}
