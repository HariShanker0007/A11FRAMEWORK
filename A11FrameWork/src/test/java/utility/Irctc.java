package utility;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import generic_Utilities.ExcelUtility;
import generic_Utilities.Java_utlity;
import generic_Utilities.PropertyUtility;
import pomPack.IrctcRegPage;

public class Irctc {
	public static void main(String[] args) throws Throwable {

		WebDriver driver;

		// Create Object of Utilities
		PropertyUtility plib = new PropertyUtility();
		ExcelUtility elib = new ExcelUtility();
		Java_utlity jlib = new Java_utlity();
		
		//Java Utility
		int rnNum = jlib.getRandomNumber();
		long mbNo = jlib.getTenDigitRandomNumber();

		// Reading the Comm Data
		String BROWSER = plib.toReadDataFromPropertyFile("browser");
		String URL = plib.toReadDataFromPropertyFile("url");

		// Read Test data
		String un = elib.toReadDataFromExcelFile("Irctc", 1, 0);
		String fn = elib.toReadDataFromExcelFile("Irctc", 1, 1);
		String pwd = elib.toReadDataFromExcelFile("Irctc", 1, 2);
		String cnPwd = elib.toReadDataFromExcelFile("Irctc", 1, 3);
		String temp = elib.toReadDataFromExcelFile("Irctc", 1, 4);
		String email = temp+rnNum+"@gmail.com";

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
		
		//Pom Class
		IrctcRegPage regPage= new IrctcRegPage(driver);
		regPage.regIrctc(un, fn, pwd, cnPwd, email, mbNo);

	}
}
