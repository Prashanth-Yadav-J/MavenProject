package framework.utilities;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtilities {

	public static String[][] readDataFromExcelFile(String filename,String sheetname) throws IOException {
		String[][] exceldata= null;
		FileInputStream fileinputstream=new FileInputStream(System.getProperty("user.dir")+"\\testdataexcelfiles\\"+filename);
		XSSFWorkbook workbook=new XSSFWorkbook(fileinputstream); 
		XSSFSheet sheet=workbook.getSheet(sheetname);
		int totalnumberofrows=sheet.getPhysicalNumberOfRows();
		int totalnumberofcolumns=sheet.getRow(0).getPhysicalNumberOfCells();
		exceldata = new String[totalnumberofrows-1][totalnumberofcolumns];
		for(int r=1;r<totalnumberofrows;r++) {
			for(int c=0;c<totalnumberofcolumns;c++)
			{
				exceldata[r-1][c]=sheet.getRow(r).getCell(c).getStringCellValue();
			}
		}
	return exceldata;

	}

}
