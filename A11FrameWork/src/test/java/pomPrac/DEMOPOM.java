package pomPrac;

import java.io.FileInputStream;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import pomPack.InstaLoginPage;

public class DEMOPOM {
	public static void main(String[] args) throws Throwable {
		WebDriver driver;

		FileInputStream fis = new FileInputStream("C:\\Users\\JspidersPC\\Desktop\\commData.properties");
		Properties prop = new Properties();
		prop.load(fis);
		String BROWSER = prop.getProperty("browser");
		String URL = prop.getProperty("url");
		String UN = prop.getProperty("un");
		String PW = prop.getProperty("pw");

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
