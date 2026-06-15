package PageRepository;

import java.time.Duration;
import java.util.*;
import java.util.concurrent.TimeUnit;

import Drivers.EnvironmentVariables;
import org.apache.xmlbeans.impl.xb.xsdschema.Public;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import Methods.GenericMethod;
import Methods.GenericMethod.Locators;

public class FlowPage extends GenericMethod 
{
	GenericMethod gm=new GenericMethod();
    WebElement wb=null;
    WebDriverWait wait=null;
 
    
    public static By FlowUsernameTextBox=By.id("j_idt15:username");
    public static By FlowPasswordTextBox=By.id("j_idt15:password");
    public static By FlowSubmitBtn=By.id("j_idt15:loginBtn");
    public static By PageHeaderLables=By.xpath("//span[@class='ui-menuitem-text']");
    public static By PolicySearchBox=By.xpath("//input[@id='createSearchItemView:searchPolicyNumber']");
    public static By PolicySearchBtn=By.xpath("//Button[@id='createSearchItemView:search']");
    public static By GetSearchResult=By.xpath("//*[@id='createSearchItemView:mainTabView:workItemtable']/div[@class='ui-datatable-scrollable-body']");
    public static By GetCommentsResult=By.id("createSearchItemView:mainTabView:commentstable_data");
    public static By NoItemFound=By.xpath("//p[text()='No work items found for search criteria.']");
    //public static By HeaerList=By.xpath("//thead[@id='createSearchItemView:mainTabView:workItemtable_head']//th//span[@class='ui-column-title']");
    public static By CommentSummaryBtn=By.id("createSearchItemView:mainTabView:commentstable:CommentsSummary");   
    public static By CommentsSummaryDetails=By.id("commentsSummaryView:commentsTextArea");
    public static By CommentsSummaryScreen=By.xpath("//*[@id='createSearchItemView:mainTabView:commentstable:CommentsSummary_dlg']");

	public WebElement SelectMenu(String MenuItem) {   wait=new WebDriverWait(driver, Duration.ofSeconds(5));
    	return wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='"+MenuItem+"']")));
    }
    public WebElement HeaerList(String HeaderName)
    { return driver.findElement(By.xpath("//thead[@id='createSearchItemView:mainTabView:workItemtable_head']//th//span[text()="+HeaderName+"]"));}
    
    public WebElement OpenStatusWiseComments(String PolicyStatus) {
		wait=new WebDriverWait(driver, Duration.ofSeconds(20));
		return wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//tbody[@id='createSearchItemView:mainTabView:commentstable_data']//td//span[text()='"+PolicyStatus+"']")));
		//return driver.findElement(By.xpath("//tbody[@id='createSearchItemView:mainTabView:commentstable_data']//td//span[text()='"+PolicyStatus+"']"));
	}

	public WebElement SelectWorkItemByStatus(String WorkItemStatus)
	{ return driver.findElement(By.xpath("//tbody[@id='createSearchItemView:mainTabView:workItemtable_data']//td//span[text()='"+WorkItemStatus+"']"));}
    
	public boolean LoginToFlow(String username, String Password, String EnvType, String BrowserType )
	{
		boolean flag=false;
		 try {
			if(driver!=null){
				driver.close();
			}

             gm.launchBrowser(BrowserType);
			 if(EnvType.equals("INT"))
				 gm.GoToURL(EnvironmentVariables.FlowURLForInt);
			 else
				 gm.GoToURL(EnvironmentVariables.FlowURLForPre);

			 //WebDriverWait wait=new WebDriverWait(driver,5);
	       //wait.until(ExpectedConditions.visibilityOfElementLocated(FlowPage.FlowSubmitBtn));
		   WaitforVisibilityOFElement(FlowPage.FlowSubmitBtn);
	       gm.SendText(Locators.id,FlowPage.FlowUsernameTextBox,username);
	       gm.SendText(Locators.id,FlowPage.FlowPasswordTextBox,Password);	
           gm.ClickElement(FlowPage.FlowSubmitBtn);
           wait.until(ExpectedConditions.visibilityOf(SelectMenu(username)));          
           flag=gm.VerifyTextFromList(PageHeaderLables, username);
           if(flag)       	   
              return true;          	   
		 }
		 catch(Exception e) {
			 log.error(e.getMessage());
		 }
		 return flag;
	}

	public boolean SearchPolicyNumber(String Policy)
	{
		boolean flag=false;
		try {
			String SubMenu="Create/Search Item";
			String Menu="Personal Queue";
			WebElement wb=SelectMenu(Menu);
			Actions action=new Actions(driver);
			action.moveToElement(wb).build().perform();
			ClickElement(SelectMenu(SubMenu));
			SwitchToWindow("Create Search Item");
			//WebDriverWait wait=new WebDriverWait(driver,20);
			//wait.until(ExpectedConditions.visibilityOfElementLocated(FlowPage.PolicySearchBox));
			WaitforVisibilityOFElement(FlowPage.PolicySearchBox,30);
			SendText(FlowPage.PolicySearchBox,Policy);
			ClickElement(FlowPage.PolicySearchBtn);
			//wait=new WebDriverWait(driver,50);
			//wait.until(ExpectedConditions.visibilityOfElementLocated(FlowPage.GetSearchResult));
			WaitforVisibilityOFElement(FlowPage.GetSearchResult,50);

		}
		catch(Exception e) {
			log.error(e.getMessage());
		}
		return flag;
	}

	public void NaviagteToSubMenu(String Menu, String SubMenu)
	{
		try {
			WebElement wb=SelectMenu(Menu);
			Actions action=new Actions(driver);
			action.moveToElement(wb).build().perform();
			ClickElement(SelectMenu(SubMenu));
		}
		catch (Exception e) {
			log.error(e.getMessage());
		}
	}


	public String getPolicyDetailsOnFlow(String HeaderName)
	{
		String value=null;
		try {
			String getHeaderName=driver.findElement(By.xpath("//thead[@id='createSearchItemView:mainTabView:workItemtable_head']//th//span[text()='"+HeaderName+"']")).getText();
			if(getHeaderName.equals("Work Type"))
				value=driver.findElement(By.xpath("//tbody[@id='createSearchItemView:mainTabView:workItemtable_data']//tr[1]//td[4]//span")).getText();
			else if(getHeaderName.equals("Status"))
				value=driver.findElement(By.xpath("//tbody[@id='createSearchItemView:mainTabView:workItemtable_data']//tr[1]//td[5]//span")).getText();
			else if(getHeaderName.equals("Queue"))
				value=driver.findElement(By.xpath("//tbody[@id='createSearchItemView:mainTabView:workItemtable_data']//tr[1]//td[6]//span")).getText();

		}
		catch (Exception e) {
           log.error(e.getMessage());
			// TODO: handle exception
		}
	  return value;	
	}
    	
    public void OpenFlowComments(String Status)
    {
    	try {
    	    WebElement wb=SelectWorkItemByStatus(Status);
    	    Actions action=new Actions(driver);
    	    action.moveToElement(wb).doubleClick().perform();
            gm.WaitforVisibilityOFElement(FlowPage.GetCommentsResult, 60);
			gm.ScollToElement(driver.findElement(FlowPage.GetCommentsResult));
            gm.ClickElement(OpenStatusWiseComments(Status));
            gm.ClickElement(CommentSummaryBtn);
            gm.WaitforFrameLoad(0,20);
			((JavascriptExecutor)driver).executeScript("window.scrollBy(0,600)");

		}
    	catch (Exception e) {
		  log.error(e.getMessage());	// TODO: handle exception
		}
    }

	public boolean VerifyFlowWorkItem(String WorkType, String Status,String Queue){
		boolean Flag=false;
		try{
			List<WebElement> rows=driver.findElements(By.xpath("//table//tbody[@id='createSearchItemView:mainTabView:workItemtable_data']//tr"));
			for(int i=1;i<= rows.size();i++) {
				String workType = driver.findElement(By.xpath("//table//tbody[@id='createSearchItemView:mainTabView:workItemtable_data']//tr["+i+"]//td[4]//span")).getText();
				String status   = driver.findElement(By.xpath("//table//tbody[@id='createSearchItemView:mainTabView:workItemtable_data']//tr["+i+"]//td[5]//span")).getText();
				String queue    = driver.findElement(By.xpath("//table//tbody[@id='createSearchItemView:mainTabView:workItemtable_data']//tr["+i+"]//td[6]//span")).getText();
				if(WorkType.equalsIgnoreCase(workType) && Status.equalsIgnoreCase(status) && Queue.equalsIgnoreCase(queue)){
                  Flag=true;
				  break;
				}
			}
	     }catch(Exception e){
			log.error(e.getMessage());
		}
		return Flag;
	}

    public boolean GetCommentDescriptions(String comments)
    {
    	int i=0;
    	String s[]=null;
		boolean flag=false;
    	try {
    		WebElement wb=driver.findElement(FlowPage.CommentsSummaryDetails);
    	    String str=wb.getText();
			log.info(str);
    	    s=str.split("\n");
    	    for(i=0;i<s.length;i++) {
    	    	if(s[i].contains(comments))
    	    	{ flag=true;break;}
    	    }
    	}
    	catch (Exception e) {
    		log.error(e.getMessage());
		}
    	return flag;
    }
    public String GetCommentDescriptions(String MSName,String comments)
    {
    	int actualComments=0;
    	String s[]=null;
    	try
    	{
    		WebElement wb=driver.findElement(FlowPage.CommentsSummaryDetails);
    	    String str=wb.getText();
    	    s=str.split("\n");	    
    	    for(int i=0;i<s.length;i++)
    	    {
    	    	boolean flag=false;
    	    	if(s[i].contains(MSName))
    	    	{
    	    		actualComments=i;	
    	    		for(int j=0;j<6;j++)
    	    		{
    	    		  if(s[actualComments].contains(comments))
    	    		  { 
    	    		    flag=true;
    	    		    break;
    	    		  }
    	    		  actualComments++;
    	    		}
    	    		
    	    		if(flag)
    	    			break;
    	    	}
    	    }	
    	}
    	catch (Exception e) {
			log.error(e.getMessage());
		}
    	return s[actualComments];
    }

	public void launchBrowser_IncognitoMode()
	{
		try {
			    ChromeOptions option=new ChromeOptions();
				Map<String, Object> prefs = new HashMap<String, Object>();
				prefs.put("download.default_directory", System.getProperty("user.dir")+"\\src\\test\\java\\Downloads");
				prefs.put("credentials_enable_service", false);
				prefs.put("profile.password_manager_enabled", false);
				prefs.put("profile.password_manager_leak_detection", false);
				prefs.put("profile.default_content_setting_values.zoom", 0.8);

				option.addArguments("start-maximized");
				option.addArguments("--disable-save-password-bubble");
				//option.addArguments();
				option.setExperimentalOption("excludeSwitches", Collections.singletonList("enable-automation"));
				option.setExperimentalOption("prefs", prefs);
				option.addArguments("enable-automation");
			    //option.addArguments("--incognito");
			    option.addArguments("--ignore-certificate-errors", "--allow-insecure-localhost");
				option.addArguments("--disable-web-security");
			    option.addArguments("--allow-running-insecure-content");

				driver=new ChromeDriver(option);
				wait=new WebDriverWait(driver, Duration.ofSeconds(5));
				log.info("Browser is launched successfully in Incognito mode");
				((JavascriptExecutor) driver).executeScript("document.body.style.zoom='0.8'");
		}
		catch (Exception e) {
			// TODO: handle exception
			//System.out.println("Exception occured due to "+e.getMessage()+"\n " +e.getStackTrace());
			log.error("Browser is failed to launch in Incognito mode\n"+e.getMessage());
		}
	}


}
