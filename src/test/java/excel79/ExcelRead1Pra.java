package excel79;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelRead1Pra {

	
	public static void main(String[] args) throws IOException
	{
		
		
	FileInputStream fis=new FileInputStream("D:\\SeleniumWS\\AutomationTesting\\jars\\Book2.xlsx");
		
	//Creating Workbook object using XSSFWorkbook Constructor
		XSSFWorkbook wb =new XSSFWorkbook(fis);
		
		//Creating WorkSheet using Workbook object is called Non-static factor method
		//taking reference object as XSSFWorkbook 
		
		XSSFSheet ws =wb.getSheet("Sheet1");
		
		System.out.println("getLastRowNum: "+ws.getLastRowNum());
		System.out.println("getPhysicalNumberOfRows: "+ws.getPhysicalNumberOfRows());
		
		//Creating Row object using XSSFWorkSheet
		
		Row row = ws.getRow(1);
		
		System.out.println("getLastCellNum: "+row.getLastCellNum());
		System.out.println("getPhysicalNumberOfCells: "+row.getPhysicalNumberOfCells());
		
		Cell cell=  row.getCell(1);
		System.out.println("cell Value: "+cell);
	}
	
	
}
