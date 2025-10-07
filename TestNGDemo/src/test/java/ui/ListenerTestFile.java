package ui;

import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.Test;

public class ListenerTestFile {

	@Test
	public void Test1() {
		System.out.println("Test1");
	}
	
	@Test
	public void Test2() {
		System.out.println("Test2");
	}
	
	@Test
	public void Test3() {
		System.out.println("Test3");
		Assert.assertTrue(false);
	}
	
	@Test
	public void Test4() {
		System.out.println("Test4");
		throw new SkipException("Just want to skip this TestCase");
	}
}
