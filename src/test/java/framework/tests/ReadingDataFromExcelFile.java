package framework.tests;

import java.io.IOException;

import framework.utilities.ExcelUtilities;

public class ReadingDataFromExcelFile {

	public static void main(String[] args) throws IOException {
		String[][] datafromexcel=ExcelUtilities.readDataFromExcelFile("Testdata01.xlsx", "Sheet1");
		System.out.println(datafromexcel[2][1]);

	}

}
