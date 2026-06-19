package utility;

import java.io.FileInputStream;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import generic_Utilities.PropertyUtility;
import pomPack.InstaLoginPage;

public class DEMOPOMUTILITY {
	public static void main(String[] args) throws Throwable {
		
		WebDriver driver;

		//Generic Utility
		PropertyUtility plib = new PropertyUtility();
		String BROWSER = plib.toReadDataFromPropertyFile("browser");
		String URL = plib.toReadDataFromPropertyFile("url");
		String UN = plib.toReadDataFromPropertyFile("un");
		String PW = plib.toReadDataFromPropertyFile("pw");
		
		if (BROWSER.equalsIgnoreCase("Chrome")) {
			driver = new ChromeDriver();
		} else if (BROWSER.equalsIgnoreCase("Edge")) {
			driver = new EdgeDriver();
		} else {
			driver = new FirefoxDriver();
		}

		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get(URL);

		InstaLoginPage lp = new InstaLoginPage(driver);
		lp.instaLoginMeth(UN, PW);
		driver.navigate().refresh();
		lp.instaLoginMeth(UN, PW);
	}
}
