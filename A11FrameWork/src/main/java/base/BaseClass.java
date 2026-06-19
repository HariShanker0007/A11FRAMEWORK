package base;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

public class BaseClass {

	WebDriver driver;

	@BeforeClass
	public void beforeClass() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

		System.out.println("Browser Launched");
	}

	@BeforeMethod
	public void beforeMethod() {
		driver.get("https://www.instagram.com/");
		driver.findElement(By.name("email")).sendKeys("priya@123");
		driver.findElement(By.name("pass")).sendKeys("priya@123");
		System.out.println("Login");
	}

	@AfterMethod
	public void afterMethod() {
		System.out.println("Logout");
	}

	@AfterClass
	public void afterClass() {
		driver.quit();
		System.out.println("CLosed Browser");
	}
}
