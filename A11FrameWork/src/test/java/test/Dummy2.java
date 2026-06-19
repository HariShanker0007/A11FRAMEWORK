package test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Dummy2 {
	public static WebDriver driver;

	@Test
	public void fb() {
		driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
	}

	@Test
	public void hotstar() {
		driver = new ChromeDriver();
		driver.get("https://www.hotstar.com/in/home");
	}
}
