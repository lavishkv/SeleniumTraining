package ui;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterGroups;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeGroups;
import org.testng.annotations.Test;

@Test(groups = "testinggroup")
public class BeforeGroupBeforeClass {	
	
	@BeforeGroups(value="group1")
	public void beforegroup() {
		System.out.println("Run this before group");
	}
	
	@AfterGroups(value="group1")
	public void aftergroup() {
		System.out.println("Run this after group");
	}

	@BeforeClass
	public void beforeclass() {
		System.out.println("Run this before class");
	}
	
	@AfterClass
	public void afterclass() {
		System.out.println("Run this after class");
	}

	@Test(groups = "group1")
	public void test1() {
		System.out.println("Test1");
	}
	@Test(groups = "group2")
	public void test2() {
		System.out.println("Test2");
	}
	@Test(groups = "group1")
	public void test3() {
		System.out.println("Test3");
	}
	@Test(groups = "group2")
	public void test4() {
		System.out.println("Test4");
	}
}
