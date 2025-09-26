package idartefact;

import java.io.FileNotFoundException;

import com.itextpdf.io.exceptions.IOException;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfReader;
import com.itextpdf.kernel.pdf.canvas.parser.PdfTextExtractor;
import com.itextpdf.kernel.pdf.canvas.parser.listener.SimpleTextExtractionStrategy;

public class Main {

	public static void main(String[] args) throws FileNotFoundException {
//		System.out.print("Ini");
//		
//		String path = "D:\\Documentos\\Aprendizaje\\extractorTexto\\firstPDF.pdf";
//		PdfWriter pdfWriter = new PdfWriter(path);
//		
//		PdfDocument pdfDocument = new PdfDocument(pdfWriter);
//		pdfDocument.addNewPage();
//		
//		Document document = new Document(pdfDocument);
//		
//		document.close();
//		
//		System.out.print("fin");
		
		String text = "";
		try (PdfDocument document = new PdfDocument(new PdfReader("D:\\Documentos\\Aprendizaje\\extractorTexto\\2025-09-24_1.pdf"))) {
			SimpleTextExtractionStrategy strategy = new SimpleTextExtractionStrategy();
	        for (int i = 1; i <= document.getNumberOfPages(); i++) {
	            text = PdfTextExtractor.getTextFromPage(document.getPage(i), strategy);
//	            System.out.println(text);
	        }
	    } catch (IOException e) {
			e.printStackTrace();
		} catch (java.io.IOException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		String[] parrafos = text.split("\n");

		// Imprimir cada párrafo
		for (String parrafo : parrafos) {
			System.out.println("---------------------------");
		    System.out.println(parrafo);
		}
		//String texto2 = text.replaceAll("\n"," ");

//		System.out.println(text);
		
		
		//System.out.println(texto2.contains("SHARON CRISTINA VALDEZ CHACÓN")?texto2.indexOf("SHARON CRISTINA VALDEZ CHACÓN"):"No encontrado");
		
		
	}
	
}
