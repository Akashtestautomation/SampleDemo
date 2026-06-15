package PageRepository;

import Methods.GenericMethod;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;

import javax.annotation.Nullable;
import java.time.DateTimeException;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.TimeUnit;

public class DiarizeFunction extends GenericMethod {

    HomePage home=new HomePage();

    public static By DiarizationButton=By.xpath("//button//mat-label[contains(text(),'Diarise')]");
    public static By PreferredDiarizedDate=By.xpath("//input[@name='prefContactDate']");
    public static By PreferredDiarizedTime=By.xpath("//input[@name='prefContactTime']");
    public static By DiarizedReason=By.xpath("//mat-select[@name='diariseReason']");
    public static By DocumentRequired=By.xpath("//mat-select[@name='documents']");
    public static By DocumentRequiredPopUpWindow=By.xpath("//div[@id='mat-select-26-panel']");
    public static By SelectCurrentDate=By.xpath("@class='mat-calendar-body-cell-content mat-focus-indicator mat-calendar-body-today']");
    public static By DiarizationScreen=By.cssSelector("app-diarizetask");
    public static By DiarizationComments=By.xpath("//textarea[@name='comments']");
    public static By TimePickerDialogueBox=By.cssSelector("mat-timepicker-dialog");
    public static By SelectHrsFromlIst=By.xpath("//div[@class='circle']//button ");
    public static By SelectMinsFromlIst=By.xpath("//div[@class='circle']//button[@class='number ng-star-inserted']");
    public static By FocusCLockSeconds=By.xpath("//span[@class='time fixed-font-size select']");
    public static By ClickOk=By.xpath("//button//span[text()='Ok']");
    public static By ClickCancel=By.xpath("//button//span[text()='Cancel']");
    public static By Scheduler=By.xpath("//div[text()='Scheduler']");
    public static By ContinueDiarization=By.xpath("//button[1]//mat-label[contains(text(),'Continue')]");
    public static By OnClick_Spinner=By.xpath("//mat-spinner");
    public static By ClientCommunicationScreen=By.xpath("//span[contains(text(),'Client Communication')]");
    public static By DiarizandSendButton=By.xpath("//mat-label[contains(text(),'Diarise and Send')]");
    public static By DiarizationIndicator=By.xpath("//span[contains(text(),'Task has been diarized for')]");

    public static By OpenTask=By.xpath("//Span[contains(text(),'Open Task')]");
    public static By Dismiss=By.xpath("//Span[contains(text(),'Dismiss')]");
    public static By CloseOpenTask=By.xpath("//mat-label[text()=' My Task ']/../mat-icon[text()=' close ']");

    public static By TaskExpiredNotification(String PolicyNo){
        return By.xpath("//div[contains(text(),'A diarised task for policy "+PolicyNo+" has expired')]");
    }
    public WebElement SelectDiarizedReason(String str)
    {
        WebElement wb=null;
        try
        {
            ClickElement(DiarizedReason);
            wb=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//mat-option//span[contains(text(),'" + str + "')]")));
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
        return  wb;
    }

    public WebElement SelectRequiredDocument(String str)
    {
        WebElement wb=null;
        try
        {
            ClickElement(DocumentRequired);
            wb=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//mat-option//span[contains(text(),'" + str + "')]")));
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
        return  wb;
    }

    public void Diarization(String DiarizationReason, String DocumentType)
    {
        try
        {
            WaitforVisibilityOFElement(DiarizationButton,10);
            ClickElement(DiarizationButton);
            WaitforVisibilityOFElement(DiarizationScreen,10);

            DateTimeFormatter datetime=DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            LocalDateTime LocalTime=LocalDateTime.now();
            String s=datetime.format(LocalTime);
            String [] word=s.split(" ");
            String val=word[0]+"T"+word[1];
            log.info("Time at the time of diarization "+val);
            //System.out.println(val);
            String [] Date=word[0].split("-");
            String Month=RetrieveMonthNameByNumber(Integer.parseInt(Date[1]));
            String []Time=word[1].split(":");
            //int [] Return_Time=addTime(Integer.parseInt(Time[0]),Integer.parseInt(Time[1]));
            //System.out.println(Return_Time[0]+Return_Time[1]);
            //int [] AddedTime=IncreaseMins(Integer.parseInt(Time[0]),Integer.parseInt(Time[1]),Integer.parseInt(Time[2]));
            int [] AddedTime=IncreaseMins(2);
            String v1=word[0]+"T"+AddedTime[0]+":"+AddedTime[1]+":"+AddedTime[2];
            SelectCalenderDate(Integer.parseInt(Date[0]),Month,Integer.parseInt(Date[2]));
            //Two mins will be automatically added to the current system time for diarization purpose
            SelectTimeFromClock(AddedTime[0],AddedTime[1],AddedTime[2]);
            //SelectTimeFromClock(Return_Time[0],Return_Time[1]);

            String DiarizedDate=GetElement(PreferredDiarizedDate).getAttribute("ng-reflect-model").substring(0,10);
            String DiarizedTime=GetElement(PreferredDiarizedTime).getAttribute("ng-reflect-model");

            String DiarizedSetTime=DiarizedTime.substring(16,DiarizedTime.length()-6);
            String Diarization_DateTime=DiarizedDate+"T"+DiarizedSetTime;
            log.info(Diarization_DateTime);

            if(DiarizationReason.equals("Documents Required")) {
                ClickElement(SelectDiarizedReason(DiarizationReason));
                ClickElement(SelectRequiredDocument(DocumentType));
                MoveAndClick(GetElement(Scheduler));
                ClickElement(Scheduler);
            }
            else {
                ClickElement(SelectDiarizedReason(DiarizationReason));
            }

            ScollToElement(ContinueDiarization);
            ClickElement(ContinueDiarization);
            WaitforInvisibilityOfElement(OnClick_Spinner,60);
            WaitforVisibilityOFElement(ClientCommunicationScreen,30);
            ScollToElement(DiarizandSendButton);
            ClickElement(DiarizandSendButton);
            WaitforInvisibilityOfElement(OnClick_Spinner,60);
            WaitforVisibilityOFElement(DiarizationIndicator,20);
            String datetimes=GetElement(DiarizationIndicator).getText();
            System.out.println("After Diarization "+datetimes);
            //Thread.sleep(8000);
            WaitforVisibilityOFElement(DiarizationIndicator,20);
            WaitforInvisibilityOfElement(DiarizationIndicator,20);

        }
        catch (Exception e)
        {
            log.error(e.getMessage());
        }

    }

    public  void Diarization(String DiarizationReason)
    {
        try
        {
            ClickElement(DiarizationButton);
            WaitforVisibilityOFElement(DiarizationScreen,5);

            DateTimeFormatter datetime=DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            LocalDateTime LocalTime=LocalDateTime.now();
            String s=datetime.format(LocalTime);
            System.out.println(s);
            String [] word=s.split(" ");
            String val=word[0]+"T"+word[1];
            System.out.println("Local Time "+val);
            String [] Date=word[0].split("-");
            String Month=RetrieveMonthNameByNumber(Integer.parseInt(Date[1]));
            String []Time=word[1].split(":");
            //int [] Return_Time=addTime(Integer.parseInt(Time[0]),Integer.parseInt(Time[1]));
            //System.out.println(Return_Time[0]+Return_Time[1]);
            int [] AddedTime=IncreaseMins(2);
            String v1=word[0]+"T"+AddedTime[0]+":"+AddedTime[1]+":"+AddedTime[2];
            log.info("v1---------------"+v1);
            SelectCalenderDate(Integer.parseInt(Date[0]),Month,Integer.parseInt(Date[2]));
            //Two mins will be automatically added to the current system time for diarization purpose
            log.info("Added time inside Select time Method "+AddedTime[0]+AddedTime[1]+AddedTime[2]);
            SelectTimeFromClock(AddedTime[0],AddedTime[1],AddedTime[2]);
            //SelectTimeFromClock(Return_Time[0],Return_Time[1]);

            String DiarizedDate=GetElement(PreferredDiarizedDate).getAttribute("ng-reflect-model").substring(0,10);
            String DiarizedTime=GetElement(PreferredDiarizedTime).getAttribute("ng-reflect-model");

            String DiarizedSetTime=DiarizedTime.substring(16,DiarizedTime.length()-6);
            String Diarization_DateTime=DiarizedDate+"T"+DiarizedSetTime;
            System.out.println("Diarization_DateTime "+Diarization_DateTime);

            ClickElement(SelectDiarizedReason(DiarizationReason));

            ScollToElement(ContinueDiarization);
            ClickElement(ContinueDiarization);
            WaitforInvisibilityOfElement(OnClick_Spinner,60);
            WaitforVisibilityOFElement(ClientCommunicationScreen,30);
            ScollToElement(DiarizandSendButton);
            ClickElement(DiarizandSendButton);
            WaitforInvisibilityOfElement(OnClick_Spinner,60);
            WaitforVisibilityOFElement(DiarizationIndicator,20);
            String datetimes=GetElement(DiarizationIndicator).getText();
            String trimTime=datetimes.substring(27,46);
            if(trimTime.equals(Diarization_DateTime))
                System.out.println("SET");
                 else
                  System.out.println("Not Set");

            long minute[]=TimeSubstraction(DiarizedSetTime);
            int min= (int) minute[1];
            WaitforInvisibilityOfElement(DiarizationIndicator,20);
            TimeUnit.MINUTES.sleep(min+1);
            boolean flag=VerifyExpiredStatus(HomePage.MyTask,"FI1988816");
        }
        catch (Exception e)
        {
            System.out.println(e.getMessage());
        }
    }

    public boolean VerifyExpiredStatus( String FieldName, String EnterValue)
    {
        boolean value=false;
        try{
              WaitforVisibilityOFElement(CloseOpenTask,10);
              ClickElement(CloseOpenTask);
              WaitforInvisibilityOfElement(CloseOpenTask,10);
              home.FindPolicyUnderTask("Claims",FieldName,EnterValue,20);
              String s= driver.findElement(By.xpath("//app-task-management-in//mat-grid-tile[19]//mat-form-field//input")).getAttribute("ng-reflect-model");
              if(s.equals("Expired"))
                  value=true;
        }
        catch (Exception e) {
            System.out.println(e.getMessage());
        }
       return value;
    }


    public  void  SelectCalenderDate(int Year, String Month, int Date)
    {
        try{
            ClickElement(PreferredDiarizedDate);
            WaitforVisibilityOFElement(By.cssSelector("mat-datepicker-content"),5);
            ClickElement(By.xpath("//button[@aria-label='Choose month and year']"));
            WaitforVisibilityOFElement(By.xpath("//button[@aria-label='Choose date']"),5);
            List<WebElement>wb =driver.findElements(By.xpath("//div[contains(@class,'mat-calendar-body-cell-content mat-focus-indicator')]"));
            for(WebElement wb1 : wb)
            {
                String year=wb1.getText();
                if(Integer.parseInt(year)==Year)
                {
                    wb1.click();
                    break;
                }
            }

            WaitforVisibilityOFElement(By.cssSelector("thead[class='mat-calendar-table-header']"),5);
            List<WebElement>SelectMonth =driver.findElements(By.xpath("//div[contains(@class,'mat-calendar-body-cell-content mat-focus-indicator')]"));
            for(WebElement wb2 : SelectMonth)
            {
                String getMonth=wb2.getText();
                if(getMonth.equals(Month))
                {
                    wb2.click();
                    break;
                }
            }

            WaitforVisibilityOFElement(By.cssSelector("thead[class='mat-calendar-table-header']"),5);
            List<WebElement>SelectDate =driver.findElements(By.xpath("//div[contains(@class,'mat-calendar-body-cell-content mat-focus-indicator')]"));
            for(WebElement wb3 : SelectDate)
            {
                String getDate=wb3.getText();
                if(Integer.parseInt(getDate)==Date)
                {
                    wb3.click();
                    break;
                }
            }
        }
        catch (Exception e)
        {
            System.out.println(e.getMessage());
        }
    }


    /*public  void SelectTimeFromClock(int hours,int Min, int sec) {
        try {
            log.info("System Local time - "+hours+" : "+Min);
            int [] Return_Time=IncreaseMins(2);
            log.info("Increased time "+hours+":"+Min+":"+sec);
            ClickElement(PreferredDiarizedTime);
            GetElement(TimePickerDialogueBox);
            List<WebElement> hrs= driver.findElements(By.xpath("//div[@class='circle']//button"));
            for(WebElement getHrs : hrs) {
              String Hours=getHrs.getText();
                log.info("loop hrs "+Hours);
                  if(String.valueOf(hours).equals(Hours)) {
                      MoveAndClick(getHrs);
                      break;
                  }
               }
            Thread.sleep(2000);
            for(int i=0;i<6;i++) {
                if(Min%5==0) {
                    break;
                } else {
                    Min++;
                }
            }
            log.info("Time in Minute - "+Min);
            WaitforVisibilityOFElement(By.xpath("//span[text()=':']/../span[@class='time fixed-font-size select']"),5);
            List<WebElement> Mins=driver.findElements(SelectSecondsFromlIst);
                for(WebElement Minutes : Mins) {
                    String min=Minutes.getText();
                    log.info("loop mins "+min+" ***************** "+Minutes);
                    if(Min==Integer.parseInt(min)) {
                    MoveAndClick(Minutes);
                    break;
                }
            }
            ClickElement(ClickOk);

        } catch (Exception e) {
            log.error(e.getMessage());
        }
    }
*/


    public  void SelectTimeFromClock(int hours,int Min, int sec) {
        try {
            log.info("System Local time - "+hours+" : "+Min);
            int [] Return_Time=IncreaseMins(2);
            log.info("Time in hrs "+Return_Time[0]);
            ClickElement(PreferredDiarizedTime);
            GetElement(TimePickerDialogueBox);
            List<WebElement> Hrs=driver.findElements(SelectHrsFromlIst);

            for(WebElement getHrs : Hrs) {
                String hrs=getHrs.getText();
                log.info("Hours Time "+hrs);
                if(String.valueOf(Return_Time[0]).equals(hrs)) {
                    MoveAndClick(getHrs);break;
                }
            }
            Thread.sleep(2000);
            for(int i=0;i<6;i++) {
                if(Return_Time[1]%5==0) {
                    break;
                }
                else {
                    Return_Time[1]++;
                }
            }
            log.info("Increase in time by Minutes - "+Return_Time[1]);
            WaitforVisibilityOFElement(FocusCLockSeconds,5);
            List<WebElement> Minutes=driver.findElements(SelectMinsFromlIst);
            for(WebElement Minute : Minutes) {
                String min=Minute.getText();
                if(Return_Time[1]==Integer.parseInt(min)) {
                    MoveAndClick(Minute);break;
                }
            }
            ClickElement(ClickOk);

        } catch (Exception e) {
            log.error(e.getMessage());
        }
    }

    public boolean processDiarizationExceed(String OperationDesk,String PolicyNumber, int Diarization_Count) throws InterruptedException
    {
        boolean isVisible=false;
        for(int i=0;i<=Diarization_Count;i++) {
            if (i < Diarization_Count) {
                Diarization(ConfigValue.Client_Uncontactable, ConfigValue.Funeral_Claim_Form);
                isVisible =isElementVisible(TaskExpiredNotification(PolicyNumber),8);
                if(isVisible){
                    log.info("Diarization isvisible flag at "+i+" time is "+isVisible);
                    ClickElement(Dismiss);
                    home.FindPolicyUnderTask(OperationDesk, HomePage.MyTask, PolicyNumber, 10);
                }else {
                   isVisible=false;
                    log.info("Diarization isvisible flag at "+i+"is "+isVisible);
                   home.FindPolicyUnderTask(OperationDesk, HomePage.MyTask, PolicyNumber, 10);
                }
            }else{
                Diarization(ConfigValue.Client_Uncontactable, ConfigValue.Funeral_Claim_Form);
            }
        }
        return isVisible;
    }
}
