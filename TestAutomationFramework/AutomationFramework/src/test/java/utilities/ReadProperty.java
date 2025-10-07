package utilities;

import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

public class ReadProperty {

	public static void main(String[] args) throws IOException {
		
		FileReader fr = new FileReader("C:\\Users\\lavis\\eclipse-workspace\\TestAutomationFramework\\AutomationFramework\\src\\test\\resources\\configfiles\\properties");
		Properties prop = new Properties();
		
		prop.load(fr);
		
		System.out.println(prop.getProperty("browser"));
		System.out.println(prop.getProperty("zoho_login_url"));
	}

}
