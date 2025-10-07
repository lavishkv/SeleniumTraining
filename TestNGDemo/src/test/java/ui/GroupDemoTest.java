package ui;

import org.testng.annotations.Test;

@Test(groups = "testinggroup")
public class GroupDemoTest {	
	
	@Test(groups = "testinggroup1")
	public void test1() {
		System.out.println("Test1");
	}
	@Test(groups = {"testinggroup2","testinggroup3"})
	public void test2() {
		System.out.println("Test2");
	}
	@Test(groups = "testinggroup1")
	public void test3() {
		System.out.println("Test3");
	}
	@Test(groups = "testinggroup2")
	public void test4() {
		System.out.println("Test4");
	}
}
