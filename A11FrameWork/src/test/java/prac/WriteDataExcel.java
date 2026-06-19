package prac;

import java.io.FileInputStream;
import java.io.FileOutputStream;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class WriteDataExcel {
	public static void main(String[] args) throws Throwable {
		FileInputStream fis = new FileInputStream("C:\\Users\\JspidersPC\\Desktop\\OrangeTestData.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		wb.createSheet("A11Batch").createRow(4).createCell(4).setCellValue("KeerthiVarman");
		
		FileOutputStream fos = new FileOutputStream("C:\\Users\\JspidersPC\\Desktop\\OrangeTestData.xlsx");
		wb.write(fos);
		wb.close();
		System.out.println("Written Data Back Successfully");
	}
}
