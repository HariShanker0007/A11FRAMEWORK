package prac;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Iframe {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.selenium.dev/selenium/web/iframes.html");
		WebElement frame = driver.findElement(By.xpath("//iframe[@src=\"formPage.html\"]"));
		driver.switchTo().frame(frame);
		driver.findElement(By.id("email")).sendKeys("Hari");
	}
}
