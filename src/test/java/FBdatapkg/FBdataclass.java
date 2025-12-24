package FBdatapkg;

import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class FBdataclass {
	
	public static int rowcount(String x1,String sheet)
	{
		
			try (FileInputStream fi = new FileInputStream(x1);
			XSSFWorkbook wb = new XSSFWorkbook(fi)) {
				return wb.getSheet(sheet).getLastRowNum()+1;
			
		}
		catch(Exception e)
		{
			return 0;
		}	
		
		
	}

	
	public static String getcellvalue(String x1,String sheet,int r, int c)
	{
		
			try (FileInputStream fi = new FileInputStream(x1);
			XSSFWorkbook wb = new XSSFWorkbook(fi)) {
				XSSFCell cell = wb.getSheet(sheet).getRow(r).getCell(c);
				if(cell.getCellType()== CellType.STRING)	
				{
					return cell.getStringCellValue();
				}
				else
				{
					double v= cell.getNumericCellValue();
					return String.valueOf((int) v);		
				}
			
		}
		catch(Exception e)
		{
			return "";
		}	
	}
	

}


