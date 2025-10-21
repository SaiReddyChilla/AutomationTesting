package excel79;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelRead1 {

	public static void main(String[] args) throws IOException {

		FileInputStream fis1 = new FileInputStream("D:\\SeleniumWS\\AutomationTesting\\jars\\Book1.xlsx");
		
		XSSFWorkbook wb=new XSSFWorkbook(fis1);
		
		XSSFSheet ws = wb.getSheet("Sheet1");
		
		System.out.println("getLastRowNum is: "+ws.getLastRowNum());
		System.out.println("getPhysicalNumOfRows: "+ws.getPhysicalNumberOfRows());
		
		//Row row = ws.getRow(1);
		XSSFRow row = ws.getRow(1);
		System.out.println(row.getLastCellNum());
		System.out.println(row.getPhysicalNumberOfCells());
		
		XSSFCell cell = row.getCell(0);
		System.out.println(cell); 
		
		
	}

}
