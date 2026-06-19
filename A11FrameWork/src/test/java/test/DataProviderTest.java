package test;

import java.io.FileInputStream;
import java.time.Duration;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderTest {
	// public static WebDriver driver;

	@Test(dataProvider = "details")
	public void InstaLogin(String un, String pw) throws Throwable {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.instagram.com/");
		driver.findElement(By.name("email")).sendKeys(un);
		driver.findElement(By.name("pass")).sendKeys(pw);
	//	Thread.sleep(2000);
		driver.quit();
	}

	@DataProvider
	public Object[][] details() throws Throwable {

		FileInputStream fis = new FileInputStream("C:\\Users\\JspidersPC\\Desktop\\Dataprov.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet("Sheet1");
		int rowCount = sh.getLastRowNum();
		Object[][] objarr = new Object[rowCount][2];
		for (int i = 0; i < rowCount; i++) {
			objarr[i][0] = sh.getRow(i+1).getCell(0).getStringCellValue();
			objarr[i][1] = sh.getRow(i+1).getCell(1).getStringCellValue();
		}
		return objarr;

	}
}
