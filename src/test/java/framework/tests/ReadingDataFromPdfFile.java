package framework.tests;

import java.io.IOException;

import framework.utilities.PdfUtilities;

public class ReadingDataFromPdfFile {

	public static void main(String[] args) throws IOException {
		String data=PdfUtilities.readPdfData("ICICI Credit Card Bill.pdf", 1, 1);
		System.out.println(data);
		System.out.println(data.contains("Total Amount due"));

	}

}
