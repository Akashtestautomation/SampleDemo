package Methods;

import Drivers.EnvironmentVariables;
import PageRepository.HomePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.awt.*;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.concurrent.TimeUnit;

public class UploadFunction extends GenericMethod{

    //-----------------Upload elements------------------------------
    public static By CRM_Button=By.xpath("//*[contains(text(),'CRM')]");

    public static By Upload_Completed=By.xpath("//span[text()='Upload complete']");
    public static By DocumentsTab=By.xpath("//div[text()='Documents']");
    public static By NewDocumentsTab=By.xpath("//div[text()='New Documents']");
    //public static By PreviewIcon=By.xpath("//mat-icon[contains(text(),'preview')]");
    public static By PreviewIcon=By.xpath("//mat-card-content//mat-icon[contains(text(),'preview')]");
    public static By ImageViewer=By.xpath("pdf-viewer");

    public static By UploadFile_Icon=By.xpath("//mat-icon[contains(text(),'file_upload')]");
    public static By isImageLoaded=By.xpath("//div[@class='image-container']//img//following::div");

    //public static By UploadedFiles=By.xpath("//mat-label[text()='Uploaded Files:']");
    public static By UploadedFiles=By.xpath("//app-upload-files-v2//th[contains(text(),'Uploaded Files')]");
    public static By UploadTimeStamp=By.xpath("//app-file-card//span[contains(text(),'Indexed Date')]");
    //public static By PDFViewerPanel=By.xpath("//pdf-viewer");
    public static By PDFViewerPanel=By.xpath("//div[@id='viewerContainer']");
    public static By PreLoader=By.xpath("//mat-spinner");
    public static By ClosePDFDoc=By.xpath("//mat-dialog-container//mat-icon[text()=' close ']");
    public static By DownloadPDF=By.xpath("//mat-icon[contains(text(),'file_download')]");

    public static By Doc_Categorisation_Btn =By.xpath("//mat-label[contains(text(), 'Add Document Categorisation')]");
    public static By Bin_Btn =By.xpath("//button/span[text()='Bin']");
    public static By SelectAllPages =By.xpath("//mat-icon[contains(text(),'done_all')]");
    public static By Save_Btn =By.xpath("//button//mat-label[contains(text(),'Save')]");

    public static By UploadTOECM_Btn =By.xpath("//button//mat-label[contains(text(),'Upload to ECM/Bin')]");
    public static By Doc_processed_Notification_Msg =By.xpath("//span[(text()='Document(s) processed successfully')]");

    RobotClass robot=new RobotClass();
    PDFReader pdf=new PDFReader();


    public void UploadAndIndexFile(String Path, String IndexedOrBin) throws InterruptedException, AWTException {
        try {
            robot.UploadFiles(HomePage.UploadFile_Icon, Path);
            WaitforVisibilityOFElement(HomePage.UploadedFiles);
            WaitforVisibilityOFElement(Upload_Completed);
            WaitforInvisibilityOfElement(Upload_Completed);
            VerifyCRMImage(Path);
            pdf.DownloadandVerifyCRMFile(EnvironmentVariables.DownloadFilePath );
            Doc_Categorisation(IndexedOrBin);
            ClosePDFDoc();
            pdf.DeleteFile(EnvironmentVariables.DownloadFilePath);
        }catch (Exception e){
            log.error("Upload file failed due to "+e.getMessage());
        }
    }
    public boolean VerifyCRMImage(String Path)
    {
        boolean flag=false;
        try {
            LocalDateTime myDateObj = LocalDateTime.now();
            DateTimeFormatter myFormatObj = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
            String formattedDate ="Indexed Date: "+myDateObj.format(myFormatObj).trim();
            ClickElement(CRM_Button);
            Thread.sleep(3000);
            WaitforVisibilityOFElement(DocumentsTab);
            ClickElement(DocumentsTab);
            WaitforVisibilityOFElement(NewDocumentsTab);
            ClickElement(NewDocumentsTab);
            WaitforVisibilityOFElement(PreviewIcon);
            ClickElement(PreviewIcon);
            WaitforInvisibilityOfElement(Spinner,20);
            WaitforVisibilityOFElement(isImageLoaded);
            String TimeStamp=GetText(HomePage.UploadTimeStamp).trim();
            log.info("Upload Timestamp :"+TimeStamp+" ===== "+formattedDate);
            List<WebElement> w=driver.findElements(PDFViewerPanel);
            if (w.size()>0 && TimeStamp.equals(formattedDate))
                flag=true;
                   else
                     flag=false;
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
            flag=pdf.FileExitOrNot(path);
        }
        catch (Exception e) {
            log.error(e.getMessage());
        }
        return flag;
    }
    public  void ClosePDFDoc() {
        try {
            ClickElement(ClosePDFDoc);
            WaitforInvisibilityOfElement(ClosePDFDoc);
        }catch (Exception e) {
            log.error(e.getMessage());
        }
    }

    public void Doc_Categorisation(String IndexOrBin){
        try{
            List<WebElement> UCN_Required=driver.findElements(By.xpath("//input[@name='indexing.ucn']"));
            if(UCN_Required.size()>0){
                IndexOrBin="Bin";
                SendText(By.xpath("//input[@name='indexing.ucn']"),"5873");
                ClickElement(Save_Btn);
                ClickElement(driver.findElement(Doc_Categorisation_Btn));
                WaitforelementToBeClickable(Bin_Btn);
                ClickElement(driver.findElement(Bin_Btn));
                ClickElement(driver.findElement(SelectAllPages));
                WaitforelementToBeClickable(Save_Btn);
                ClickElement(driver.findElement(Save_Btn));

            } else if(IndexOrBin.equals("Bin")){
                 log.info("UCN is already linked to the policy for manual indexing");
                ClickElement(driver.findElement(Doc_Categorisation_Btn));
                WaitforelementToBeClickable(Bin_Btn);
                ClickElement(driver.findElement(Bin_Btn));
                ClickElement(driver.findElement(SelectAllPages));
                WaitforelementToBeClickable(Save_Btn);
                ClickElement(driver.findElement(Save_Btn));
            }
            else {
                log.info("indexing feature not yet auto,automated. Only bin facility is provided");
            }
            ClickElement(driver.findElement(By.xpath("//button//mat-label[contains(text(),'Upload to ECM/Bin')]")));
            WaitforVisibilityOFElement(By.xpath("//span[(text()='Document(s) processed successfully')]"));
            WaitforInvisibilityOfElement(By.xpath("//span[(text()='Document(s) processed successfully')]"));
        }catch(Exception e){
             log.error("Unable to index doc due to "+e.getMessage());
        }
    }

}
