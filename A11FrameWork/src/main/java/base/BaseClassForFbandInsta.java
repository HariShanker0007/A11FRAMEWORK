package base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import generic_Utilities.ExcelUtility;
import generic_Utilities.PropertyUtility;

public class BaseClassForFbandInsta {

	public static WebDriver driver;

	// Create Object of Utilities
	public PropertyUtility plib = new PropertyUtility();
	public ExcelUtility elib = new ExcelUtility();

	@BeforeClass
	public void beforeClass() throws Throwable {
		// Reading the data from Property file
		String BROWSER = plib.toReadDataFromPropertyFile("browser");
		// Launch the Browser
		if (BROWSER.equalsIgnoreCase("Chrome")) {
			driver = new ChromeDriver();
		} else if (BROWSER.equalsIgnoreCase("Edge")) {
			driver = new EdgeDriver();
		} else {
			driver = new FirefoxDriver();
		}
		System.out.println("Launched the Browser Successfully");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	}
	

	@AfterClass
	public void afterClass() throws Throwable {
		driver.quit();
		System.out.println("Closed the browser Successfully");
	}
}
