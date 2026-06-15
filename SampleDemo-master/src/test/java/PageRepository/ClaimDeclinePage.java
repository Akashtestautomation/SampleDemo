package PageRepository;

import com.ibm.db2.jcc.am.by;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import Methods.GenericMethod;

import java.time.Duration;

public class ClaimDeclinePage extends GenericMethod{
	
    WebDriverWait wait=null;
    HomePage home=new HomePage();

    public static By DeclineDecision=By.xpath("//mat-select[@name='finalOutcome']");
    public static By DeclineDecisionReason=By.xpath("//mat-select[@name='finalOutcomeReason']");
    public static By AdditionalComments=By.xpath("//app-sm-decline-review//textarea[@name='additionalComments'] ");
    public static By SystemRecommendedAction=By.xpath("//textarea[@name='systemRecommendedAction']");

    public static By DeclineLetterReview_Checkbox=By.xpath("//mat-checkbox//mat-label[contains(text(),'Decline letter details reviewed')]");

    public static By CAllRefNumber=By.xpath("//input[@name='callRefNumber']");
    public  WebElement SelectDeclineOption(String str)
    {
        WebElement wb=null;
        try{
            ClickElement(ClaimDeclinePage.DeclineDecision);
            WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
            wb=wait.until(ExpectedConditions.visibilityOfElementLocated(WaitforDropdownItemVisibility(str)));}
        catch (Exception e){
           log.error(e.getMessage());
        }
        return wb;
    }

    public  WebElement SelectDeclineReason(String str)
    {
        WebElement wb=null;
        try{
            ClickElement(ClaimDeclinePage.DeclineDecisionReason);
            WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
            wb=wait.until(ExpectedConditions.visibilityOfElementLocated(WaitforDropdownItemVisibility(str)));}
        catch (Exception e){
            log.error(e.getMessage());
        }
        return wb;
    }

    public boolean DeclineReviewValidationForm(String DeclinedDecision, String DeclinedReason, String DeclinedComments, String Ref_Number)
    {
        boolean flag=false;
        try{
            WaitforVisibilityOFElement(ClaimDeclinePage.DeclineDecisionReason);
            ClickElement(SelectDeclineOption(DeclinedDecision));
            WaitforVisibilityOFElement(ClaimDeclinePage.DeclineDecisionReason);
            ClickElement(SelectDeclineReason(DeclinedReason));
            SendText(ClaimDeclinePage.AdditionalComments,DeclinedComments);
            ClickElement(DeclineLetterReview_Checkbox);
            SendText(CAllRefNumber,Ref_Number);
            flag=home.SubmitClaim(HomePage.SubmitFormNotification);

            if(flag)
                flag=true;
        }
        catch (Exception e) {
            log.error(e.getMessage());
        }
        return flag;
    }

}
