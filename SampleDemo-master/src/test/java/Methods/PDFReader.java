package Methods;

import PageRepository.HomePage;
import org.apache.pdfbox.cos.COSDocument;
import org.apache.pdfbox.io.RandomAccessFile;
import org.apache.pdfbox.io.RandomAccessRead;
import org.apache.pdfbox.pdfparser.PDFParser;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.openqa.selenium.WebElement;

import java.io.*;
import java.net.URL;


public class PDFReader extends GenericMethod{
    public void BrowserPDFReader(String Url) {
        try {
            java.net.URL u = new URL(Url);
            InputStream input = u.openStream();
            BufferedInputStream Bufferstream = new BufferedInputStream(input);
            PDDocument doc = PDDocument.load(Bufferstream);
            int NumberOfPages = doc.getNumberOfPages();
            log.info("Number of page found "+NumberOfPages);

            PDFTextStripper pdfStrip = new PDFTextStripper();
            pdfStrip.setStartPage(1);
            pdfStrip.getText(doc);
            String getPDFText = pdfStrip.getText(doc);
            log.info(getPDFText);
        }
        catch (Exception e) {
            log.error(e.getMessage());
        }

    }

    public String LocalPDFReader(String fileName) {
        PDFParser parser = null;
        COSDocument cosDoc = null;
        PDFTextStripper pdfStripper = null;
        PDDocument pdDoc = null;
        PDFParser pdfParser = null;
        String parsedText=null;
        try {
            log.info("Parsing text from PDF file " + fileName + "....");
            File f = new File(fileName);
            if (!f.isFile()) {
                log.info("File " + fileName + " does not exist.");
                return null;
            }

            try {
                parser = new PDFParser(new RandomAccessFile(f,"r"));
            } catch (Exception e) {
                log.error("Unable to open PDF Parser.");
                return null;
            }

            try {
                parser.parse();
                cosDoc = parser.getDocument();
                pdfStripper = new PDFTextStripper();
                pdDoc = new PDDocument(cosDoc);
                parsedText = pdfStripper.getText(pdDoc);
            } catch (Exception e) {
                log.error("An exception occured in parsing the PDF Document.");
                e.printStackTrace();
                try {
                    if (cosDoc != null) cosDoc.close();
                    if (pdDoc != null) pdDoc.close();
                } catch (Exception e1) {
                    e.printStackTrace();
                }
                return null;
            }
            log.info("Done.");

        } catch (Exception e) {
            log.error(e.getMessage());
        }
      return parsedText;
    }

    public boolean FileExitOrNot(String location)
    {
        boolean flag=false;
        int defaultdonwloadTime=60;
        try{
            File file=new File(location);
            for (int i=0;i<defaultdonwloadTime;i++) {
                if(file.exists()){
                    log.info("File is exist");
                    flag=true;
                     break;}
                else {
                    flag=false;
                    Thread.sleep(1000);
                }
            }
        }catch (Exception e) {
            log.error(e.getMessage());
        }
       return flag;
    }

    public boolean DeleteFile(String location)
    {
        boolean flag=false;
        try{
            File file=new File(location);
                if(file.exists())
                {
                    file.delete();
                    log.info("File is deleted.............");
                    flag=true;
                }
                else {
                    flag=false;
                }
           }
        catch (Exception e) {
            log.error(e.getMessage());
        }
        return flag;
    }

    public boolean DownloadandVerifyCRMFile(String path)
    {
        boolean flag=false;
        try{
            ClickElement(HomePage.DownloadPDF);
            flag=FileExitOrNot(path);
        }
        catch (Exception e) {
            log.error(e.getMessage());
        }
        return flag;
    }
}
