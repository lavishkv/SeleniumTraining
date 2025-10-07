package ui;

import org.testng.Assert;
import org.testng.annotations.Test;

import common.BaseTest;

public class ListenerCaptureSS extends BaseTest {
	
	@Test
	public void Launch() {
		driver.get("https://www.youtube.com/");
		Assert.assertTrue(false);
	}
}
