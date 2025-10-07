package ui;

import java.lang.reflect.Method;

import org.testng.annotations.DataProvider;

public class DataProviderDataFile {

	@DataProvider(name = "data")
	public Object[][] dataset(Method m){
		 
		Object[][] testdata = null;
		
		if(m.getName().equals("Test1")) {
			
			testdata = new Object[][]
					{
					{"user1","pass1"},
					{"user2","pass2"},
					{"user3","pass3"},
					{"user4","pass4"}
					};
		}
		else if(m.getName().equals("Test2")) {
				
				testdata = new Object[][]
						{
						{"user1","pass1","third1"},
						{"user2","pass2","third2"},
						{"user3","pass3","third3"},
						{"user4","pass4","third4"}
				};
		}
		else if(m.getName().equals("Test3")) {
					
				testdata = new Object[][]
						{
						{"user1","pass1","third1","fourth1"},
						{"user2","pass2","third2","fourth2"},
						{"user3","pass3","third3","fourth3"},
						{"user4","pass4","third4","fourth4"}
					};
		}
		return testdata;
	}
}
