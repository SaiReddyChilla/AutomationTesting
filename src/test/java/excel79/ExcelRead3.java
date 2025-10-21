package excel79;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellPropertyType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import org.apache.poi.ss.usermodel.CellType;


public class ExcelRead3 {

	public static void main(String[] args) throws IOException
	{
	FileInputStream fis = new FileInputStream("D:\\SeleniumWS\\AutomationTesting\\jars\\Book2.xlsx");
		XSSFWorkbook wb =new XSSFWorkbook(fis);
		XSSFSheet ws =wb.getSheet("Sheet1");
		
		Row row =null;
		Cell cell = null;
		
		for(int i=0;i<=ws.getLastRowNum();i++)
		{
			row = ws.getRow(i);
			
			for(int j=1;j<row.getLastCellNum();j++)
			{
				cell=row.getCell(j);
				
				if(cell.getCellType()==CellType.STRING)
				{
					System.out.println(cell.getStringCellValue()+" is a String");
				
				}
				else if(cell.getCellType()==CellType.NUMERIC)
				{
					System.out.println(cell.getNumericCellValue()+" is a numeric");
				}
				
				}
			
		}
		
		
		
	}
	
	
}
