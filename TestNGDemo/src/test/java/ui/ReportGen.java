package ui;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class ReportGen {

	@Test
	public void reportstest1() {
		Reporter.log("Logged in Reports");
		System.out.println("Print Reports Test1");
	}
	
	@Test
	public void reportstest2() {
		System.out.println("Print Reports Test2");
	}

	@Test
	public void reportstest3() {
		Reporter.log("Logged in Reports");
		System.out.println("Print Reports Test3");
	}

	@Test
	public void reportstest4() {
		System.out.println("Print Reports Test4");
	}

}
