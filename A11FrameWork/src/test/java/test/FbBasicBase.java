package test;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import generic_Utilities.ExcelUtility;
import generic_Utilities.PropertyUtility;
import pomPack.FbLoginPage;

public class FbBasicBase {

	public static WebDriver driver;

	public static void main(String[] args) throws Throwable {

		// Create Object of Utilities
		PropertyUtility plib = new PropertyUtility();
		ExcelUtility elib = new ExcelUtility();

		// Reading the data from Property file
		String BROWSER = plib.toReadDataFromPropertyFile("browser");

		// Read Test data
		String URL = elib.toReadDataFromExcelFile("Fb", 0, 1);
		String UN = elib.toReadDataFromExcelFile("Fb", 1, 1);
		String PW = elib.toReadDataFromExcelFile("Fb", 2, 1);

		// Launch the Browser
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

		// Using POM classes calling Methods
		FbLoginPage lp = new FbLoginPage(driver);
		lp.fbLoginMeth(UN, PW);

	}
}
