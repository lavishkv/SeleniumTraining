package testpackage;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

public class rwfromproperties {

	public static void main(String[] args) throws IOException {
		
		Properties prop = new Properties();
		FileInputStream fis = new FileInputStream("C:\\Users\\lavis\\eclipse-workspace\\RWProject\\src\\test\\resources\\properties\\testdata.properties");
		prop.load(fis);
		
		System.out.println(prop.getProperty("browser"));
		System.out.println(prop.getProperty("url"));
		
		
		FileOutputStream fos = new FileOutputStream("C:\\Users\\lavis\\eclipse-workspace\\RWProject\\src\\test\\resources\\properties\\testdata.properties");
		
		prop.setProperty("testdata","12345");
		prop.store(fos, "TestComment");
		
	}

}
