package utils;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtils {
	
public static Object[][] getCellDaa(String filePath, String sheetName) throws IOException{
		
		FileInputStream f=new FileInputStream(filePath);
		XSSFWorkbook wb=new XSSFWorkbook(f);
		XSSFSheet sh=wb.getSheet(sheetName);
		int row=sh.getLastRowNum();
		System.out.println("rowcount="+row);
		int cell=sh.getRow(0).getLastCellNum();
		System.out.println("column count="+cell);
		
		Object[][] data=new Object[row][cell];
		
		DataFormatter formatter=new DataFormatter();
		for(int i=1;i<=row;i++) {
			for(int j=0;j<cell;j++) {
				data[i-1][j]=formatter.formatCellValue(sh.getRow(i).getCell(j));
				System.out.println(data[i-1][j]);
			}
		}
		wb.close();
		f.close();
		
		
		return data;
	}

}
