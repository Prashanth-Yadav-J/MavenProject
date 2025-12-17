package framework.utilities;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;

public class PdfUtilities {
	public static String readPdfData(String filename,int startpage,int endpage) throws IOException {
		String PdfData = "";
		FileInputStream fileinputstream=new FileInputStream(System.getProperty("user.dir")+"\\files\\"+filename);
		PDDocument pdfdocument=PDDocument.load(fileinputstream);
		PDFTextStripper pdf=new PDFTextStripper();
		pdf.setStartPage(startpage);
		pdf.setEndPage(endpage);
		PdfData=pdf.getText(pdfdocument);
		return PdfData;
	}
}
