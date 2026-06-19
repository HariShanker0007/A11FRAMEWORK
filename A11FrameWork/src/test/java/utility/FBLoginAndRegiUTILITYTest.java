package utility;

import java.io.FileInputStream;
import java.time.Duration;
import java.util.Properties;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import pomPack.FbLoginPage;
import pomPack.FbRegPage;

public class FBLoginAndRegiUTILITYTest {
	public static void main(String[] args) throws Throwable {
		
		WebDriver driver;
		
		//Reading the data from Property file
		FileInputStream fis = new FileInputStream("C:\\Users\\JspidersPC\\Desktop\\fbComm.properties");
		Properties prop = new Properties();
		prop.load(fis);
		String BROWSER = prop.getProperty("browser");
		String URL = prop.getProperty("url");
		String UN = prop.getProperty("un");
		String PW = prop.getProperty("pwd");
		
		//Reading the Data from Excel sheet
		FileInputStream efis = new FileInputStream("C:\\Users\\JspidersPC\\Desktop\\OrangeTestData.xlsx");	
		Workbook workbook = WorkbookFactory.create(efis);		
		Sheet sheet = workbook.getSheet("Sheet1");
		
		String fn = sheet.getRow(1).getCell(0).getStringCellValue();
		String sn = sheet.getRow(1).getCell(1).getStringCellValue();
		String mbNo = sheet.getRow(1).getCell(2).getStringCellValue();
		String pwd = sheet.getRow(1).getCell(3).getStringCellValue();
		
		//Launch the Browser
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
		
		//Using POM classes calling Methods
		FbLoginPage lp = new FbLoginPage(driver);
		lp.fbLoginMeth(UN, PW);
		
		
		FbRegPage rp = new FbRegPage(driver);
		rp.regPage(fn, sn, mbNo, pwd);
		
	}
}
