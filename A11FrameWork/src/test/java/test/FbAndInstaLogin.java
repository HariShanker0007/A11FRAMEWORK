package test;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import base.BaseClassForFbandInsta;
import generic_Utilities.ExcelUtility;
import pomPack.FbLoginPage;
import pomPack.InstaLoginPage;

public class FbAndInstaLogin extends BaseClassForFbandInsta {

	@Test
	public void fbLogin() throws Throwable {

		// Create Object of Utilities
		ExcelUtility elib = new ExcelUtility();

		// Read Test data
		String URL = elib.toReadDataFromExcelFile("Fb", 0, 1);
		String UN = elib.toReadDataFromExcelFile("Fb", 1, 1);
		String PW = elib.toReadDataFromExcelFile("Fb", 2, 1);

		driver.get(URL);

		// Using POM classes calling Methods
		FbLoginPage lp = new FbLoginPage(driver);
		lp.fbLoginMeth(UN, PW);
	}

	@Test
	public void instaLogin() throws Throwable {

		// Create Object of Utilities
		ExcelUtility elib = new ExcelUtility();

		// Read Test data
		String URL = elib.toReadDataFromExcelFile("Insta", 0, 1);
		String UN = elib.toReadDataFromExcelFile("Insta", 1, 1);
		String PW = elib.toReadDataFromExcelFile("Insta", 2, 1);

		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get(URL);

		InstaLoginPage ilp = new InstaLoginPage(driver);
		ilp.instaLoginMeth(UN, PW);
	}
}
