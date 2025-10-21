package excel79;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelWrite1 {

	public static void main(String[] args) throws IOException

	{
	FileInputStream fis = new FileInputStream("D:\\SeleniumWS\\AutomationTesting\\jars\\Book1.xlsx");
	
	XSSFWorkbook wb =new XSSFWorkbook(fis);
	
	XSSFSheet ws =wb.getSheet("Sheet1");
	
	ws.getRow(0).getCell(1).setCellValue("xyz");
	
	FileOutputStream fos1 =new FileOutputStream("D:\\SeleniumWS\\AutomationTesting\\jars\\Book1.xlsx");
	
	wb.write(fos1);
	wb.close();
	
	}
}
