package test;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

import generic_Utilities.PropertyUtility;
import pomPack.SauceDemoLoginPage;

public class Sauce {

	public static WebDriver driver;

	@Test
	public void SauceLogin() throws Throwable {

		// step1
		PropertyUtility plib = new PropertyUtility();
		String BROWSER = plib.toReadDataFromPropertyFile("browser");
		String URL = plib.toReadDataFromPropertyFile("url");
		String UN = plib.toReadDataFromPropertyFile("un");
		//String PW = plib.toReadDataFromPropertyFile("pwd");
		String PW = "secret_sauce";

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

		SauceDemoLoginPage lp = new SauceDemoLoginPage(driver);
		lp.login(UN, PW);
	}
}
