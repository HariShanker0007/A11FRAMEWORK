package prac;

import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class DemoExcel {
	public static void main(String[] args) throws Throwable {
		
		//step 1
		FileInputStream fis = new FileInputStream("C:\\Users\\JspidersPC\\Desktop\\OrangeTestData.xlsx");
		
		//step2
		Workbook workbook = WorkbookFactory.create(fis);
		
		//step3
		Sheet sheet = workbook.getSheet("Sheet1");
		
		//step4
		Row row = sheet.getRow(1);
		
		//step5
		Cell c1 = row.getCell(0);
		
		//step6
		String v1 = c1.getStringCellValue();
		
		String v2 = sheet.getRow(1).getCell(1).getStringCellValue();
		String v3 = sheet.getRow(1).getCell(2).getStringCellValue();
		String v4 = sheet.getRow(1).getCell(3).getStringCellValue();
		
		
		//step 7
		workbook.close();
		
		System.out.println("FirstName ===>  "+ v1);
		System.out.println("SurName ===>  "+ v2);
		System.out.println("Mobile No: ===>  "+ v3);
		System.out.println("PassWord ===>  "+ v4);

		
	}
}
