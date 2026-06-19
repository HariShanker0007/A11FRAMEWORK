package generic_Utilities;

import java.io.FileInputStream;
import java.util.Properties;

public class PropertyUtility {

	public String toReadDataFromPropertyFile(String key) throws Throwable {
		FileInputStream fis = new FileInputStream("C:\\Users\\JspidersPC\\Desktop\\SauceComm.properties");
		Properties prop = new Properties();
		prop.load(fis);
		String value = prop.getProperty(key);
		return value;
	}
	
}
