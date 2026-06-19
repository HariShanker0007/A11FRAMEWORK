package prac;

import java.io.FileInputStream;
import java.time.Duration;
import java.util.Properties;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class OrangeHrmLogin {

	public static void main(String[] args) throws Throwable {

		WebDriver driver;

		// Reading Data from Property file
		FileInputStream pfis = new FileInputStream("C:\\Users\\JspidersPC\\Desktop\\commData.properties");
		Properties prop = new Properties();
		prop.load(pfis);

		String BROWSER = prop.getProperty("browser");
		String URL = prop.getProperty("url");

		// Reading data from excel file
		FileInputStream efis = new FileInputStream("C:\\Users\\JspidersPC\\Desktop\\OrangeTestData.xlsx");
		Workbook wb = WorkbookFactory.create(efis);
		String firstName = wb.getSheet("Sheet1").getRow(1).getCell(0).getStringCellValue();
		String surName = wb.getSheet("Sheet1").getRow(1).getCell(1).getStringCellValue();
		String mNo = wb.getSheet("Sheet1").getRow(1).getCell(2).getStringCellValue();
		String pw = wb.getSheet("Sheet1").getRow(1).getCell(3).getStringCellValue();
		wb.close();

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

		driver.findElement(By.name("firstname")).sendKeys(firstName);
		driver.findElement(By.name("lastname")).sendKeys(surName);
		driver.findElement(By.name("reg_email__")).sendKeys(mNo);
		driver.findElement(By.name("reg_passwd__")).sendKeys(pw);

	}
}
