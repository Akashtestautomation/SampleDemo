package MainScript;
import java.lang.reflect.Method;
import java.lang.reflect.Parameter;
import java.util.*;
import java.util.List;
import java.util.concurrent.TimeUnit;

import Methods.*;
import PageRepository.*;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import org.apache.commons.mail.EmailException;
import org.apache.poi.ss.formula.functions.Index;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.xmlbeans.impl.xb.xsdschema.Public;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchSessionException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.ITestContext;
import org.testng.ITestResult;
import org.testng.annotations.*;
import Drivers.EnvironmentVariables;

public class TestRunner extends GenericMethod {

    private String EnvType;
    private String BrowserType;

    private  String ScenarioName;

    private String Test_Case;
    private String Username;
    private String Password;
    private String OperationDesk;
    private String RequestType;
    private String RequestChannel;
    private String InsuredRoleType;
    private String CoverType;
    private String PolicyNumber;
    private String DeceasedID;
    private String PolicyHolderID;
    private String BeneficiaryID;
    private String AccountNumber;
    private String BranchCode;
    private String FirstName;
    private String LastName;
    private String EmailID;
    private String EmailUsername;
    private String EmailPassword;
    private String EmailSubject;
    private String EmailBody;
    private String VOPD_Status;
    private String VOPD_DOD;
    private String CauseOfDeath;
    private String PlaceOfDeath;
    private String DeathDescription;
    private String ValidationSource;
    private String Status;
    private String ValidationOutcome;
    private String DeathValidationComments;
    private String VOPD_FinalOutcome;

    private String VOPD_FinalOutcomeReason;
    private String VOPDAdditionalComments;

    private  String Complex_FinalOutcome ;
    private  String Complex_FinalOutcomeReason ;
    private  String Complex_AdditionalComments ;
    private String BeneficiaryType;
    private String BeneficiaryNo;
    private String BeneficiaryAccount;
    private String BeneficiaryBranchCode;
    private String RelationToDeceased;
    private String RelationSource;
    private String BeneficiaryOutcome;
    private String BeneficiaryAdditionalComments;
    private String HyphenBeneficiaryType;
    private String HyphenBeneficiaryBankName;
    private String HyphenBeneficiaryNumber;
    private String HyphenBeneficiaryAccountType;
    private String HyphenBeneficiaryAccountNumber;
    private String HyphenBeneficiaryAccBranchCode;
    private String HyphenRelationtoDeceasedDropdown;
    private String HyphenRelationSource;
    private String HyphenRelationshipSource;
    private String HyphenValidationSource;
    private String HyphenStatus;
    private String HyphenValidationOutcome;
    private String BeneficiaryAccountExist;
    private String BeneficiaryAccountAcceptPayment;
    private String IsBeneficiaryAccountHolder;
    private String IsBenficiaryAccountTypeValid;
    private String IsBeneficiaryAccountOpen;
    private String IsBenficiaryAccOpen3Months;
    private String HyphenFinalOutcome;
    private String HyphenAdditionalComments;
    private String RTSReferenceNumber;
    private String RTSResult;
    private String MS5DocumentStatus;
    private String MS5DocumentReference;
    private String MS5PractitionerType;
    private String MS5HPCSANumber;
    private String MS5PractitionerName;
    private String MS5PractitionerSurname;
    private String MS5FacilityName;
    private String MS5PractitionerNumber;
    private String MS5PracticeContact;
    private String MS5BusinessAddress;
    private String MS5PracticeCity;
    private String MS5PracticePostalcode;
    private String MS5PracticeProvice;
    private String MS5PractitionerValidationOutcome;
    private String MS5PractitionerValidationSource;
    private String MS5PractionerReferenceNo;
    private String MS5PractitionerComments;
    private String MS5FuneralParlourName;
    private String MS5FuneralDHANo;
    private String MS5FuneralCompanyRegistrationNo;
    private String MS5FuneralSARSNo;
    private String MS5FuneralValidationOutcome;
    private String MS5FuneralValidationSource;
    private String MS5FuneralReferenceNo;
    private String MS5FuneralComments;
    private String MS5InformantID;
    private String MS5InformantDOB;
    private String MS5InformantName;
    private String MS5InformantSurname;
    private String MS5InformantAddress;
    private String MS5InformantCity;
    private String MS5InformantPostalCode;
    private String MS5InformantProvince;
    private String MS5InformantRelationToDeceased;
    private String MS5InformantContact;
    private String MS5InformantValidationOutcome;
    private String MS5InformantValidationSource;
    private String MS5InformantReferenceNo;
    private String MS5InformantComments;
    private String MS5IndunaCauseofDeath;
    private String MS5IndunaPlaceOfDeath;
    private String MS5IndunaDeceaseSource;
    private String MS5IndunaName;
    private String MS5IndunaSurname;
    private String MS5IndunaID;
    private String MS5IndunaContactNo;
    private String MS5IndunaAddress;
    private String MS5IndunaCity;
    private String MS5IndunaPostalCode;
    private String MS5IndunaProvince;
    private String MS5IndunaValidationOutcome;
    private String MS5IndunaValidationSource;
    private String MS5IndunaReferenceNo;
    private String MS5IndunaComments;
    private String MS6APractitionerType;
    private String MS6AHPCSANumber;
    private String MS6APractitionerName;
    private String MS6APractitionerSurname;
    private String MS6AFacilityName;
    private String MS6APractitionerNumber;
    private String MS6APracticeContact;
    private String MS6ABusinessAddress;
    private String MS6APracticeCity;
    private String MS6APracticePostalcode;
    private String MS6APracticeProvice;
    private String MS6APractitionerValidationOutcome;
    private String MS6APractitionerValidationSource;
    private String MS6APractionerReferenceNo;
    private String MS6APractitionerComments;
    private String MS6AFuneralParlourName;
    private String MS6AFuneralDHANo;
    private String MS6AFuneralCompanyRegistrationNo;
    private String MS6AFuneralSARSNo;
    private String MS6AFuneralValidationOutcome;
    private String MS6AFuneralValidationSource;
    private String MS6AFuneralReferenceNo;
    private String MS6AFuneralComments;
    private String MS6AInformantID;
    private String MS6AInformantDOB;
    private String MS6AInformantName;
    private String MS6AInformantSurname;
    private String MS6AInformantAddress;
    private String MS6AInformantCity;
    private String MS6AInformantPostalCode;
    private String MS6AInformantProvince;
    private String MS6AInformantRelationToDeceased;
    private String MS6AInformantContact;
    private String MS6AInformantValidationOutcome;
    private String MS6AInformantValidationSource;
    private String MS6AInformantReferenceNo;
    private String MS6AInformantComments;
    private String MS6AIndunaCauseofDeath;
    private String MS6AIndunaPlaceOfDeath;
    private String MS6AIndunaDeceaseSource;
    private String MS6AIndunaName;
    private String MS6AIndunaSurname;
    private String MS6AIndunaID;
    private String MS6AIndunaContactNo;
    private String MS6AIndunaAddress;
    private String MS6AIndunaCity;
    private String MS6AIndunaPostalCode;
    private String MS6AIndunaProvince;
    private String MS6AIndunaValidationOutcome;
    private String MS6AIndunaValidationSource;
    private String MS6AIndunaReferenceNo;
    private String MS6AIndunaComments;
    GenericMethod gm = null;
    HomePage home = null;
    FlowPage flow = null;
    LoginPage login = null;
    ClaimDeclinePage Decline = null;
    VOPDDeathValidations VOPD = null;
    ReviewClaimInfo MS2B=null;;
    ReviewClaimInfo_OCR MS2A=null;;
    GenericLocators genericLocator = null;
    BeneficiaryTracing BeneficiaryTrace = null;
    BeneficiaryAccountValidation Hyphen = null;
    BeneficiaryAccountValidation_8B MS_8B=null;
    FraudDesktopAssessment MS6 = null;
    RealTimeScreening RTS = null;
    ComplexClaimAssessment MS5 = null;
    DiarizeFunction Diarise = null;
    RobotClass robot = null;
    EmailFunctions email = null;
    PDFReader pdf=null;

    public Map<String,String> Getvalues;


    public TestRunner(Map<String,String> Getvalues){
        this.Getvalues=Getvalues;
    }
    public String getValue(String key) {
        return Getvalues.get(key);
    }

    public TestRunner()
     {
            this. gm = new GenericMethod();
            this. home = new HomePage();
            this. flow = new FlowPage();
            this. login = new LoginPage();
            this. Decline = new ClaimDeclinePage();
            this. VOPD = new VOPDDeathValidations();
            this. MS2B=new ReviewClaimInfo();
            this. MS2A=new ReviewClaimInfo_OCR();
            this. genericLocator = new GenericLocators();
            this. BeneficiaryTrace = new BeneficiaryTracing();
            this. Hyphen = new BeneficiaryAccountValidation();
            this. MS_8B=new BeneficiaryAccountValidation_8B();
            this. MS6 = new FraudDesktopAssessment();
            this. RTS = new RealTimeScreening();
            this. MS5 = new ComplexClaimAssessment();
            this. Diarise = new DiarizeFunction();
            this. robot = new RobotClass();
            this. email = new EmailFunctions();
            this. pdf = new PDFReader();

        }

    @BeforeTest()
    public void BeforeTest_Initialization() throws Exception {

        List<Map<String, String>> ReadEnvironmentType=GenericMethod.ReadEnvironmentTypeFromExcel(EnvironmentVariables.ExcelsheetPath,"TestCase");
        EnvType=ReadEnvironmentType.get(0).get("EnvironmentType");
        BrowserType=ReadEnvironmentType.get(0).get("BrowserType");

        gm.DeleteExistingScreenshots();
        gm.DeleteExistingLogContent();

    }

    @BeforeMethod()
    public void TestData_Initialization(ITestContext context, Object [] ob, Method method ) throws Exception {



        Map<String, String> referenceKey = (Map<String, String>) ob[0];
        Username = referenceKey.get("Username");
        Password = referenceKey.get("Password");
        OperationDesk = referenceKey.get("OperationDesk");
        RequestType = referenceKey.get("RequestType");
        RequestChannel = referenceKey.get("RequestChannel");
        InsuredRoleType = referenceKey.get("InsuredRoleType");
        CoverType = referenceKey.get("CoverType");
        PolicyNumber = referenceKey.get("PolicyNumber");
        DeceasedID = referenceKey.get("DeceasedID");
        PolicyHolderID = referenceKey.get("PolicyHolderID");
        BeneficiaryID = referenceKey.get("BeneficiaryID");
        AccountNumber = referenceKey.get("AccountNumber");
        BranchCode = referenceKey.get("BranchCode");
        FirstName = referenceKey.get("FirstName");
        LastName = referenceKey.get("LastName");
        EmailID = referenceKey.get("EmailID");
        EmailUsername = referenceKey.get("EmailUsername");
        EmailPassword = referenceKey.get("EmailPassword");
        EmailSubject = referenceKey.get("EmailSubject");
        EmailBody = referenceKey.get("EmailBody");
        VOPD_Status = referenceKey.get("VOPD_Status");
        VOPD_DOD = referenceKey.get("VOPD_DOD");
        CauseOfDeath = referenceKey.get("CauseOfDeath");
        PlaceOfDeath = referenceKey.get("PlaceOfDeath");
        DeathDescription = referenceKey.get("DeathDescription");
        ValidationSource = referenceKey.get("ValidationSource");
        Status = referenceKey.get("Status");
        ValidationOutcome = referenceKey.get("ValidationOutcome");
        DeathValidationComments = referenceKey.get("DeathValidationComments");
        VOPD_FinalOutcome = referenceKey.get("VOPD_FinalOutcome");
        VOPD_FinalOutcome = referenceKey.get("VOPD_FinalOutcomeReason");
        VOPDAdditionalComments = referenceKey.get("VOPDAdditionalComments");

        Complex_FinalOutcome = referenceKey.get("ComplexDeath_FinalOutcome");
        Complex_FinalOutcomeReason = referenceKey.get("ComplexDeath_FinalOutcomeReason");
        Complex_AdditionalComments = referenceKey.get("ComplexDeath_AdditionalComments");

        BeneficiaryType = referenceKey.get("BeneficiaryType");
        BeneficiaryNo = referenceKey.get("BeneficiaryNo");
        BeneficiaryAccount = referenceKey.get("BeneficiaryAccount");
        BeneficiaryBranchCode = referenceKey.get("BeneficiaryBranchCode");
        RelationToDeceased = referenceKey.get("RelationToDeceased");
        RelationSource = referenceKey.get("RelationSource");
        BeneficiaryOutcome = referenceKey.get("BeneficiaryOutcome");
        BeneficiaryAdditionalComments = referenceKey.get("BeneficiaryAdditionalComments");
        HyphenBeneficiaryType = referenceKey.get("HyphenBeneficiaryType");
        HyphenBeneficiaryBankName = referenceKey.get("HyphenBeneficiaryBankName");
        HyphenBeneficiaryNumber = referenceKey.get("HyphenBeneficiaryNumber");
        HyphenBeneficiaryAccountType = referenceKey.get("HyphenBeneficiaryAccountType");
        HyphenBeneficiaryAccountNumber = referenceKey.get("HyphenBeneficiaryAccountNumber");
        HyphenBeneficiaryAccBranchCode = referenceKey.get("HyphenBeneficiaryAccBranchCode");
        HyphenRelationtoDeceasedDropdown = referenceKey.get("HyphenRelationtoDeceasedDropdown");
        HyphenRelationSource = referenceKey.get("HyphenRelationSource");
        HyphenRelationshipSource = referenceKey.get("HyphenRelationshipSource");
        HyphenValidationSource = referenceKey.get("HyphenValidationSource");
        HyphenStatus = referenceKey.get("HyphenStatus");
        HyphenValidationOutcome = referenceKey.get("HyphenValidationOutcome");
        BeneficiaryAccountExist = referenceKey.get("BeneficiaryAccountExist");
        BeneficiaryAccountAcceptPayment = referenceKey.get("BeneficiaryAccountAcceptPayment");
        IsBeneficiaryAccountHolder = referenceKey.get("IsBeneficiaryAccountHolder");
        IsBenficiaryAccountTypeValid = referenceKey.get("IsBenficiaryAccountTypeValid");
        IsBeneficiaryAccountOpen = referenceKey.get("IsBeneficiaryAccountOpen");
        IsBenficiaryAccOpen3Months = referenceKey.get("IsBenficiaryAccOpen3Months");
        HyphenFinalOutcome = referenceKey.get("HyphenFinalOutcome");
        HyphenAdditionalComments = referenceKey.get("HyphenAdditionalComments");
        RTSReferenceNumber = referenceKey.get("RTSReferenceNumber");
        RTSResult = referenceKey.get("RTSResult");
        MS5DocumentStatus = referenceKey.get("MS5DocumentStatus");
        MS5DocumentReference = referenceKey.get("MS5DocumentReference");
        MS5PractitionerType = referenceKey.get("MS5PractitionerType");
        MS5HPCSANumber = referenceKey.get("MS5HPCSANumber");
        MS5PractitionerName = referenceKey.get("MS5PractitionerName");
        MS5PractitionerSurname = referenceKey.get("MS5PractitionerSurname");
        MS5FacilityName = referenceKey.get("MS5FacilityName");
        MS5PractitionerNumber = referenceKey.get("MS5PractitionerNumber");
        MS5PracticeContact = referenceKey.get("MS5PracticeContact");
        MS5BusinessAddress = referenceKey.get("MS5BusinessAddress");
        MS5PracticeCity = referenceKey.get("MS5PracticeCity");
        MS5PracticePostalcode = referenceKey.get("MS5PracticePostalcode");
        MS5PracticeProvice = referenceKey.get("MS5PracticeProvice");
        MS5PractitionerValidationOutcome = referenceKey.get("MS5PractitionerValidationOutcome");
        MS5PractitionerValidationSource = referenceKey.get("MS5PractitionerValidationSource");
        MS5PractionerReferenceNo = referenceKey.get("MS5PractionerReferenceNo");
        MS5PractitionerComments = referenceKey.get("MS5PractitionerComments");
        MS5FuneralParlourName = referenceKey.get("MS5FuneralParlourName");
        MS5FuneralDHANo = referenceKey.get("MS5FuneralDHANo");
        MS5FuneralCompanyRegistrationNo = referenceKey.get("MS5FuneralCompanyRegistrationNo");
        MS5FuneralSARSNo = referenceKey.get("MS5FuneralSARSNo");
        MS5FuneralValidationOutcome = referenceKey.get("MS5FuneralValidationOutcome");
        MS5FuneralValidationSource = referenceKey.get("MS5FuneralValidationSource");
        MS5FuneralReferenceNo = referenceKey.get("MS5FuneralReferenceNo");
        MS5FuneralComments = referenceKey.get("MS5FuneralComments");
        MS5InformantID = referenceKey.get("MS5InformantID");
        MS5InformantDOB = referenceKey.get("MS5InformantDOB");
        MS5InformantName = referenceKey.get("MS5InformantName");
        MS5InformantSurname = referenceKey.get("MS5InformantSurname");
        MS5InformantAddress = referenceKey.get("MS5InformantAddress");
        MS5InformantCity = referenceKey.get("MS5InformantCity");
        MS5InformantPostalCode = referenceKey.get("MS5InformantPostalCode");
        MS5InformantProvince = referenceKey.get("MS5InformantProvince");
        MS5InformantRelationToDeceased = referenceKey.get("MS5InformantRelationToDeceased");
        MS5InformantContact = referenceKey.get("MS5InformantContact");
        MS5InformantValidationOutcome = referenceKey.get("MS5InformantValidationOutcome");
        MS5InformantValidationSource = referenceKey.get("MS5InformantValidationSource");
        MS5InformantReferenceNo = referenceKey.get("MS5InformantReferenceNo");
        MS5InformantComments = referenceKey.get("MS5InformantComments");
        MS5IndunaCauseofDeath = referenceKey.get("MS5IndunaCauseofDeath");
        MS5IndunaPlaceOfDeath = referenceKey.get("MS5IndunaPlaceOfDeath");
        MS5IndunaDeceaseSource = referenceKey.get("MS5IndunaDeceaseSource");
        MS5IndunaName = referenceKey.get("MS5IndunaName");
        MS5IndunaSurname = referenceKey.get("MS5IndunaSurname");
        MS5IndunaID = referenceKey.get("MS5IndunaID");
        MS5IndunaContactNo = referenceKey.get("MS5IndunaContactNo");
        MS5IndunaAddress = referenceKey.get("MS5IndunaAddress");
        MS5IndunaCity = referenceKey.get("MS5IndunaCity");
        MS5IndunaPostalCode = referenceKey.get("MS5IndunaPostalCode");
        MS5IndunaProvince = referenceKey.get("MS5IndunaProvince");
        MS5IndunaValidationOutcome = referenceKey.get("MS5IndunaValidationOutcome");
        MS5IndunaValidationSource = referenceKey.get("MS5IndunaValidationSource");
        MS5IndunaReferenceNo = referenceKey.get("MS5IndunaReferenceNo");
        MS5IndunaComments = referenceKey.get("MS5IndunaComments");
        MS6APractitionerType = referenceKey.get("MS6APractitionerType");
        MS6AHPCSANumber = referenceKey.get("MS6AHPCSANumber");
        MS6APractitionerName = referenceKey.get("MS6APractitionerName");
        MS6APractitionerSurname = referenceKey.get("MS6APractitionerSurname");
        MS6AFacilityName = referenceKey.get("MS6AFacilityName");
        MS6APractitionerNumber = referenceKey.get("MS6APractitionerNumber");
        MS6APracticeContact = referenceKey.get("MS6APracticeContact");
        MS6ABusinessAddress = referenceKey.get("MS6ABusinessAddress");
        MS6APracticeCity = referenceKey.get("MS6APracticeCity");
        MS6APracticePostalcode = referenceKey.get("MS6APracticePostalcode");
        MS6APracticeProvice = referenceKey.get("MS6APracticeProvice");
        MS6APractitionerValidationOutcome = referenceKey.get("MS6APractitionerValidationOutcome");
        MS6APractitionerValidationSource = referenceKey.get("MS6APractitionerValidationSource");
        MS6APractionerReferenceNo = referenceKey.get("MS6APractionerReferenceNo");
        MS6APractitionerComments = referenceKey.get("MS6APractitionerComments");
        MS6AFuneralParlourName = referenceKey.get("MS6AFuneralParlourName");
        MS6AFuneralDHANo = referenceKey.get("MS6AFuneralDHANo");
        MS6AFuneralCompanyRegistrationNo = referenceKey.get("MS6AFuneralCompanyRegistrationNo");
        MS6AFuneralSARSNo = referenceKey.get("MS6AFuneralSARSNo");
        MS6AFuneralValidationOutcome = referenceKey.get("MS6AFuneralValidationOutcome");
        MS6AFuneralValidationSource = referenceKey.get("MS6AFuneralValidationSource");
        MS6AFuneralReferenceNo = referenceKey.get("MS6AFuneralReferenceNo");
        MS6AFuneralComments = referenceKey.get("MS6AFuneralComments");
        MS6AInformantID = referenceKey.get("MS6AInformantID");
        MS6AInformantDOB = referenceKey.get("MS6AInformantDOB");
        MS6AInformantName = referenceKey.get("MS6AInformantName");
        MS6AInformantSurname = referenceKey.get("MS6AInformantSurname");
        MS6AInformantAddress = referenceKey.get("MS6AInformantAddress");
        MS6AInformantCity = referenceKey.get("MS6AInformantCity");
        MS6AInformantPostalCode = referenceKey.get("MS6AInformantPostalCode");
        MS6AInformantProvince = referenceKey.get("MS6AInformantProvince");
        MS6AInformantRelationToDeceased = referenceKey.get("MS6AInformantRelationToDeceased");
        MS6AInformantContact = referenceKey.get("MS6AInformantContact");
        MS6AInformantValidationOutcome = referenceKey.get("MS6AInformantValidationOutcome");
        MS6AInformantValidationSource = referenceKey.get("MS6AInformantValidationSource");
        MS6AInformantReferenceNo = referenceKey.get("MS6AInformantReferenceNo");
        MS6AInformantComments = referenceKey.get("MS6AInformantComments");
        MS6AIndunaCauseofDeath = referenceKey.get("MS6AIndunaCauseofDeath");
        MS6AIndunaPlaceOfDeath = referenceKey.get("MS6AIndunaPlaceOfDeath");
        MS6AIndunaDeceaseSource = referenceKey.get("MS6AIndunaDeceaseSource");
        MS6AIndunaName = referenceKey.get("MS6AIndunaName");
        MS6AIndunaSurname = referenceKey.get("MS6AIndunaSurname");
        MS6AIndunaID = referenceKey.get("MS6AIndunaID");
        MS6AIndunaContactNo = referenceKey.get("MS6AIndunaContactNo");
        MS6AIndunaAddress = referenceKey.get("MS6AIndunaAddress");
        MS6AIndunaCity = referenceKey.get("MS6AIndunaCity");
        MS6AIndunaPostalCode = referenceKey.get("MS6AIndunaPostalCode");
        MS6AIndunaProvince = referenceKey.get("MS6AIndunaProvince");
        MS6AIndunaValidationOutcome = referenceKey.get("MS6AIndunaValidationOutcome");
        MS6AIndunaValidationSource = referenceKey.get("MS6AIndunaValidationSource");
        MS6AIndunaReferenceNo = referenceKey.get("MS6AIndunaReferenceNo");
        MS6AIndunaComments = referenceKey.get("MS6AIndunaComments");
    }

   @Test(dataProvider = "ClaimSubmission",dataProviderClass = TestRunner.class)
    public void TC_1(Map<String,String> Getvalue, Method method) throws InterruptedException, EmailException {
        try {


            test = report.createTest("Insurewrox Duplicate Test");
            //gm.UpdatePolicyStatus("com.ibm.as400.access.AS400JDBCDriver", "jdbc:as400:fnbpre.fnb.co.za", Getvalue.get("Policy Number"), "FNBTTEST5", "FNBTTEST5", 6);
            //gm.ClearWorkItemFromDB("com.ibm.as400.access.AS400JDBCDriver", "jdbc:as400://fnbpre.fnb.co.za;libraries=WORKFLOW;", Getvalue.get("Policy Number"), "FNBFLOW", "FNBFLOW");
            //gm.DeleteClaimsFromDB("com.ibm.as400.access.AS400JDBCDriver", "jdbc:as400:fnbpre.fnb.co.za", Getvalue.get("Policy Number"), "FNBTTEST5", "FNBTTEST5");
            //email.SendEmail();


            gm.launchBrowser("chrome");
            gm.GoToURL(EnvironmentVariables.InsureworxPre);
            Boolean LoginStatus = login.LoginToInsureworx(Getvalue.get("Username"), Getvalue.get("Password"), EnvType,BrowserType);
            if (LoginStatus)
                gm.LogPass("Insureworx Login Page", "Insureworx Login successful");
            else
                gm.LogFail("Insureworx Login Page", "Insureworx Login Unsuccessful");

            //-------------------------Upload Functionality----------------------------
            /* home.FindPolicyUnderTask(HomePage.MyTask,Policy,300);
            MS5.ClickElement(MS5.ExpandForm(HomePage.MedicalPractitionerForm));
            String path=System.getProperty("user.dir")+"\\src\\test\\java\\InputData\\Welcome Letter-FI.pdf";
            //By locator=By.xpath("//app-medical-validations/div/app-validation-result/div/div/div/app-uploadfile//span[1]/mat-icon");
            robot.UploadFiles(HomePage.MediacalFileUpload,path);
            WaitforVisibilityOFElement(HomePage.UploadedFiles);
            boolean b1=home.VerifyCRMImage(path);
            boolean b2=pdf.DownloadandVerifyCRMFile(EnvironmentVariables.DownloadFilePath+"Welcome Letter-FI.pdf");
            home.ClosePDFDoc();
            pdf.DeleteFile(EnvironmentVariables.DownloadFilePath+"Welcome Letter-FI.pdf");
            */

            //--------------------------------------------------------------------------------------

            //Boolean IsPolicySubmitted = home.SubmitClaimForm(OperationDesk, RequestChannel, ProcessCategory, SubProcessCategory, Policy, deceased, Ph, Beneficiary, Fname, Lname, "7124634535", Email, Account, Branch);
            Boolean IsPolicySubmitted=home.SubmitClaimForm(OperationDesk,RequestType,RequestChannel,InsuredRoleType,CoverType,PolicyNumber,DeceasedID,PolicyHolderID,BeneficiaryID,AccountNumber,BranchCode,FirstName,LastName,EmailID);
            if (IsPolicySubmitted)
                gm.LogPass("Policy submitted successfully", "Policy submitted successfully");
            else
                gm.LogFail("Policy Not submitted successfully", "Policy Not submitted successfully");


            home.FindPolicyUnderTask(Getvalue.get("OperationDesk"),HomePage.TeamTask, Getvalue.get("Policy Number"), 800);
            home.FindPolicyUnderTask(Getvalue.get("OperationDesk"),HomePage.MyTask, Getvalue.get("Policy Number"), 800);
            String DeathValidationResult = getTextUsingJs(VOPDDeathValidations.DeathValidationResults);
            if (DeathValidationResult.equals("Auto Death Validation failed and waiver rules have NOT been applied - Please complete full Manual Validation for Deceased"))
                gm.LogPass("VOPD Outcome Validated", "VOPD Outcome Validated Successfully");
            else
                gm.LogFail("VOPD Outcome not Validation failed", "VOPD Outcome Validation Failed");
            //VOPD.SubmitVOPDValidationForm(VOPDStatus, VOPD_DOD, causeOfDeath, placeOfDeath, DeathDescription, ValidationSource, Status, ValidationOutcome, DeathValidationsComments, FinalOutcome, AdditionalComments);
            VOPD.SubmitVOPDValidationForm(Getvalue.get("VOPD_Status"), Getvalue.get("VOPD_DOD"), Getvalue.get("CauseOfDeath"),Getvalue.get("PlaceOfDeath"), Getvalue.get("DeathDescription"), Getvalue.get("ValidationSource"), Getvalue.get("Status"), Getvalue.get("ValidationOutcome"), Getvalue.get("DeathValidationComments"), Getvalue.get("VOPD_FinalOutcome"),Getvalue.get("VOPD_FinalOutcomeReason") ,Getvalue.get("VOPDAdditionalComments"));

            //-----------------Beneficiary Tracing--------------------
            System.out.println("Beneficiary Tracing - MS-7 Started");
            //home.FindPolicyUnderTask(HomePage.TeamTask, Policy, 300);
            //home.FindPolicyUnderTask(HomePage.MyTask, Policy, 300);
            home.FindPolicyUnderTask(Getvalue.get("OperationDesk"),HomePage.TeamTask, Getvalue.get("Policy Number"), 300);
            home.FindPolicyUnderTask(Getvalue.get("OperationDesk"),HomePage.MyTask, Getvalue.get("Policy Number"), 300);

            String BeneficiaryResult = home.getTextUsingJs(BeneficiaryTrace.BeneficiaryValidationResult);
            if (BeneficiaryResult.equals("Client Initiated Claim Request Received - The Claimant details provided does not match the Beneficiary details for the Policy. Please attempt to contact the correct Beneficiary and inform of the potential claim. Beneficiary details were retrieved from MINT."))
                gm.LogPass("Beneficiary Outcome Validated", "Beneficiary Outcome Validated Successfully");
            else
                gm.LogFail("Beneficiary Outcome not Validation failed", "Beneficiary Outcome Validation Failed");
            BeneficiaryTrace.SubmitBeneficiaryTracingForm(Getvalue.get("BeneficiaryType"), Getvalue.get("BeneficiaryNo"), Getvalue.get("BeneficiaryAccount"), Getvalue.get("BeneficiaryBranchCode"), Getvalue.get("RelationToDeceased"), Getvalue.get("RelationSource"), Getvalue.get("BeneficiaryOutcome"), Getvalue.get("BeneficiaryAdditionalComments"));

            //home.FindPolicyUnderTask(HomePage.TeamTask,Policy,800);
            //home.FindPolicyUnderTask(HomePage.MyTask,Policy,800);
            Diarise.Diarization("Documents Required"," Beneficiary form and related IDs ");
            //home.FindPolicyUnderTask(HomePage.MyTask,Policy,800);

            String ProductName = home.GetOverviewData(HomePage.OverviewTabName.Policy, HomePage.PolicyOverview.productName);
            String PolicyStatus = home.GetOverviewData(HomePage.OverviewTabName.Policy, HomePage.PolicyOverview.policyStatus);
            String PolicyNumber = home.GetOverviewData(HomePage.OverviewTabName.Policy, HomePage.PolicyOverview.policyNumber);
            String PolicyHolderID = home.GetOverviewData(HomePage.OverviewTabName.Policy, HomePage.PolicyOverview.policyHolderId);
            String DeceasedID = home.GetOverviewData(HomePage.OverviewTabName.Deceased, HomePage.DeceasedOverview.idNumber);
            String DeceasedDOB = home.GetOverviewData(HomePage.OverviewTabName.Deceased, HomePage.DeceasedOverview.dateOfBirth);
            String DeceasedStatus = home.GetOverviewData(HomePage.OverviewTabName.Deceased, HomePage.DeceasedOverview.deceasedStatus);
            String DateOfDeath = home.GetOverviewData(HomePage.OverviewTabName.Deceased, HomePage.DeceasedOverview.dateOfDeath);
            String CauseOfDeath = home.GetOverviewData(HomePage.OverviewTabName.Deceased, HomePage.DeceasedOverview.causeOfDeath);
            String PlaceOfDeath = home.GetOverviewData(HomePage.OverviewTabName.Deceased, HomePage.DeceasedOverview.placeOfDeath);

            ArrayList<String> list = new ArrayList<String>();
            list.add(ProductName);
            list.add(PolicyStatus);
            list.add(PolicyNumber);
            list.add(PolicyHolderID);
            list.add(DeceasedStatus);
            list.add(DateOfDeath);
            list.add(CauseOfDeath);
            list.add(PlaceOfDeath);

            Iterator iltr = list.iterator();
            while (iltr.hasNext()) {
                System.out.println(iltr.next());
            }
            home.SubmitClaim(HomePage.SubmitFormNotification);
            System.out.println("Beneficiary Tracing - MS-7 Ended");

            //-------------------------Beneficiary Account Validations-----------------------------------

            System.out.println("Beneficiary Account Validations - MS-8C Started");
            home.FindPolicyUnderTask(Getvalue.get("OperationDesk"),HomePage.TeamTask, Getvalue.get("Policy Number"), 300);
            home.FindPolicyUnderTask(Getvalue.get("OperationDesk"),HomePage.MyTask, Getvalue.get("Policy Number"), 300);
            String HyphenResult = home.getTextUsingJs(BeneficiaryAccountValidation.HyphenAccountResult);
            System.out.println("Client Account Validation Failed - Hyphen Unable to Complete Validation Request - Please Confirm and Validate Account Details Manually");
            if (HyphenResult.equals("Client Account Validation Failed - Hyphen Unable to Complete Validation Request - Please Confirm and Validate Account Details Manually"))
                gm.LogPass("Beneficiary Account Validations", "Beneficiary Account Validations Form Submitted Successfully");
            else
                gm.LogFail("Beneficiary Account Validations", "Beneficiary Account Validations Form Submitted Failed");
            System.out.println("Beneficiary Account Validations - MS-8C Ended");
            Hyphen.SubmitAccountValidationForm(Getvalue.get("HyphenBeneficiaryType"), Getvalue.get("HyphenBeneficiaryBankName"), Getvalue.get("HyphenBeneficiaryNumber"), Getvalue.get("HyphenBeneficiaryAccountType"), Getvalue.get("HyphenBeneficiaryAccountNumber"),Getvalue.get("HyphenBeneficiaryAccBranchCode"), Getvalue.get("HyphenRelationtoDeceasedDropdown"), Getvalue.get("HyphenRelationSource"), Getvalue.get("HyphenRelationshipSource"), Getvalue.get("HyphenValidationSource"), Getvalue.get("HyphenStatus"), Getvalue.get("HyphenValidationOutcome"), Getvalue.get("BeneficiaryAccountExist"), Getvalue.get("BeneficiaryAccountAcceptPayment"), Getvalue.get("IsBeneficiaryAccountHolder"), Getvalue.get("IsBenficiaryAccountTypeValid"), Getvalue.get("IsBeneficiaryAccountOpen"), Getvalue.get("IsBenficiaryAccOpen3Months"), Getvalue.get("HyphenFinalOutcome"), Getvalue.get("HyphenAdditionalComments"));


            //--------------------------Real Time screening------------------------------------------
            home.FindPolicyUnderTask(Getvalue.get("OperationDesk"),HomePage.TeamTask, Getvalue.get("Policy Number"), 200);
            home.FindPolicyUnderTask(Getvalue.get("OperationDesk"),HomePage.MyTask, Getvalue.get("Policy Number"), 200);

            String RTS_Result = home.getTextUsingJs(RealTimeScreening.RTS_Result);
            System.out.println("Unable to Screen Beneficiary via CIS/Hogan – Please Screen Beneficiary via RTS Tool");
            if (RTS_Result.equals("Unable to Screen Beneficiary via CIS/Hogan – Please Screen Beneficiary via RTS Tool"))
                gm.LogPass("RTS Validations", "RTS Validations Form Submitted Successfully");
            else
                gm.LogFail("RTS Validations", "RTS Validations Form Submitted Failed");

            RTS.SubmitRTSForm(Getvalue.get("RTSReferenceNumber"), Getvalue.get("RTSResult"));
            //-------------------------ComplexClaimAssessment(MS-5)-----------------------------------

            home.FindPolicyUnderTask(Getvalue.get("OperationDesk"),HomePage.TeamTask, Getvalue.get("Policy Number"), 300);
            home.FindPolicyUnderTask(Getvalue.get("OperationDesk"),HomePage.MyTask, Getvalue.get("Policy Number"), 300);
            String ComplexAssessment = "Business Filter\n" + "Manual Assessment - Business Rules Not Passed - Review System Assessment Results and complete Manual Claims Assessment\n" + "\n" + "Risk Filter\n" + "Fraud Assessment - Fraud Assessment Required - Risk Score >= 150 - Review Risk Model Outcomes and Refer the Claim to Forensics";
            //MS5.SubmitMS5MandatoryValidationsForm(MS5DocumentStatus, MS5DocumentReference, MS5PractitionerType, MS5HPCSANumber, MS5PractitionerName, MS5PractitionerSurname, MS5FacilityName, MS5PractitionerNumber, MS5PracticeContact, MS5BusinessAddress, MS5PracticeCity, MS5PracticePostalcode, MS5PracticeProvice, MS5PractitionerValidationOutcome, MS5PractitionerValidationSource, MS5PractionerReferenceNo, MS5PractitionerComments, MS5FuneralParlourName, MS5FuneralDHANo, MS5FuneralCompanyRegistrationNo, MS5FuneralSARSNo, MS5FuneralValidationOutcome, MS5FuneralValidationSource, MS5FuneralReferenceNo, MS5FuneralComments, MS5InformantID, MS5InformantDOB, MS5InformantName, MS5InformantSurname, MS5InformantAddress, MS5InformantCity, MS5InformantPostalCode, MS5InformantProvince, MS5InformantRelationToDeceased, MS5InformantContact, MS5InformantValidationOutcome, MS5InformantValidationSource, MS5InformantReferenceNo, MS5InformantComments, MS5IndunaCauseofDeath, MS5IndunaPlaceOfDeath, MS5IndunaDeceaseSource, MS5IndunaName, MS5IndunaSurname, MS5IndunaID, MS5IndunaContactNo, MS5IndunaAddress, MS5IndunaCity, MS5IndunaPostalCode, MS5IndunaProvince, MS5IndunaValidationOutcome, MS5IndunaValidationSource, MS5IndunaReferenceNo, MS5IndunaComments);
            MS5.SubmitMS5MandatoryValidationsForm(Getvalue.get("MS5DocumentStatus"),Getvalue.get("MS5DocumentReference"),Getvalue.get("MS5PractitionerType"),Getvalue.get("MS5HPCSANumber"),Getvalue.get("MS5PractitionerName"),Getvalue.get("MS5PractitionerSurname"),Getvalue.get("MS5FacilityName"),Getvalue.get("MS5PractitionerNumber"),Getvalue.get("MS5PracticeContact"),Getvalue.get("MS5BusinessAddress"),Getvalue.get("MS5PracticeCity"),Getvalue.get("MS5PracticePostalcode"),Getvalue.get("MS5PracticeProvice"),Getvalue.get("MS5PractitionerValidationOutcome"),Getvalue.get("MS5PractitionerValidationSource"),Getvalue.get("MS5PractionerReferenceNo"),Getvalue.get("MS5PractitionerComments"),Getvalue.get("MS5FuneralParlourName"),Getvalue.get("MS5FuneralDHANo"),Getvalue.get("MS5FuneralCompanyRegistrationNo"),Getvalue.get("MS5FuneralSARSNo"),Getvalue.get("MS5FuneralValidationOutcome"),Getvalue.get("MS5FuneralValidationSource"),Getvalue.get("MS5FuneralReferenceNo"),Getvalue.get("MS5FuneralComments"),Getvalue.get("MS5InformantID"),Getvalue.get("MS5InformantDOB"),Getvalue.get("MS5InformantName"),Getvalue.get("MS5InformantSurname"),Getvalue.get("MS5InformantAddress"),Getvalue.get("MS5InformantCity"),Getvalue.get("MS5InformantPostalCode"),Getvalue.get("MS5InformantProvince"),Getvalue.get("MS5InformantRelationToDeceased"),Getvalue.get("MS5InformantContact"),Getvalue.get("MS5InformantValidationOutcome"),Getvalue.get("MS5InformantValidationSource"),Getvalue.get("MS5InformantReferenceNo"),Getvalue.get("MS5InformantComments"),Getvalue.get("MS5IndunaCauseofDeath"),Getvalue.get("MS5IndunaPlaceOfDeath"),Getvalue.get("MS5IndunaDeceaseSource"),Getvalue.get("MS5IndunaName"),Getvalue.get("MS5IndunaSurname"),Getvalue.get("MS5IndunaID"),Getvalue.get("MS5IndunaContactNo"),Getvalue.get("MS5IndunaAddress"),Getvalue.get("MS5IndunaCity"),Getvalue.get("MS5IndunaPostalCode"),Getvalue.get("MS5IndunaProvince"),Getvalue.get("MS5IndunaValidationOutcome"),Getvalue.get("MS5IndunaValidationSource"),Getvalue.get("MS5IndunaReferenceNo"),Getvalue.get("MS5IndunaComments"));
            String MS5AdditionalComments = "Submitted to Recalculate Risk Score";
            SendText(HomePage.AdditionalComments, MS5AdditionalComments);
            String MS5_Results = home.getTextUsingJs(ComplexClaimAssessment.ComplexAssessmentResults);
            if (MS5_Results.equals(ComplexAssessment))
                gm.LogPass("MS-5 Recalculation", "MS-5 Submitted for Recalculation Successfully");
            else
                gm.LogFail("MS-5 Recalculation", "MS-5 Forms Submitted for Recalculation Failed");
            MS5.RecalculateRisk(HomePage.SubmitFormNotification);

            //--------------------------------------Back to MS-5--------------------------
            home.FindPolicyUnderTask(Getvalue.get("OperationDesk"),HomePage.MyTask, Getvalue.get("Policy Number"), 300);

            String[] MedicalPractitionerFields = new String[]{Getvalue.get("MS5PractitionerType"), Getvalue.get("MS5HPCSANumber"), Getvalue.get("MS5PractitionerName"), Getvalue.get("MS5PractitionerSurname"), Getvalue.get("MS5FacilityName"), Getvalue.get("MS5PractitionerNumber"), Getvalue.get("MS5PracticeContact"), Getvalue.get("MS5BusinessAddress"),Getvalue.get("MS5PracticeCity"), Getvalue.get("MS5PracticePostalcode.toString()"), Getvalue.get("MS5PracticeProvice"), Getvalue.get("MS5PractitionerValidationOutcome"), Getvalue.get("MS5PractitionerValidationSource"), Getvalue.get("MS5PractionerReferenceNo"), Getvalue.get("MS5PractitionerComments")};
            String[] FuneralFields = new String[]{Getvalue.get("MS5FuneralValidationOutcome"), Getvalue.get("MS5FuneralValidationSource"), Getvalue.get("MS5FuneralReferenceNo"), Getvalue.get("MS5FuneralComments"), Getvalue.get("MS5FuneralParlourName"), Getvalue.get("MS5FuneralDHANo"), Getvalue.get("MS5FuneralCompanyRegistrationNo"), Getvalue.get("MS5FuneralSARSNo")};
            String[] Informant = new String[]{Getvalue.get("MS5InformantValidationOutcome"), Getvalue.get("MS5InformantValidationSource"), Getvalue.get("MS5InformantReferenceNo"), Getvalue.get("MS5InformantComments"), Getvalue.get("MS5InformantID"), Getvalue.get("MS5InformantDOB"), Getvalue.get("MS5InformantName"), Getvalue.get("MS5InformantSurname"), Getvalue.get("MS5InformantAddress"), Getvalue.get("MS5InformantCity"), Getvalue.get("MS5InformantPostalCode"), Getvalue.get("MS5InformantProvince"),Getvalue.get("MS5InformantRelationToDeceased"), Getvalue.get("MS5InformantContact")};
            String[] Induna = new String[]{Getvalue.get("MS5IndunaValidationOutcome"), Getvalue.get("MS5IndunaValidationSource"), Getvalue.get("MS5IndunaReferenceNo"), Getvalue.get("MS5IndunaComments"), Getvalue.get("MS5IndunaCauseofDeath"), Getvalue.get("MS5IndunaPlaceOfDeath"),Getvalue.get("MS5IndunaDeceaseSource"), Getvalue.get("MS5IndunaName"), Getvalue.get("MS5IndunaSurname"), Getvalue.get("MS5IndunaID"), Getvalue.get("MS5IndunaContactNo"), Getvalue.get("MS5IndunaAddress"), Getvalue.get("MS5IndunaCity"), Getvalue.get("MS5IndunaPostalCode"), Getvalue.get("MS5IndunaProvince")};

            boolean MedicalPracOverviewData = home.CompareValidationsForms("Medical Practitioner Validation", MedicalPractitionerFields, HomePage.OverviewTabName.Manual);
            boolean FuneralOverviewData = home.CompareValidationsForms("Funeral Undertaker Validation", FuneralFields, HomePage.OverviewTabName.Manual);
            boolean InformantPracOverviewData = home.CompareValidationsForms("Informant Validation", Informant, HomePage.OverviewTabName.Manual);
            boolean IndunaOverviewData = home.CompareValidationsForms("Induna/Traditional Leader Validation", Induna, HomePage.OverviewTabName.Manual);

            String finalOutcome = home.GetOverviewData(HomePage.OverviewTabName.Manual, HomePage.ManualAssessmentOverview.finalOutcome);
            String DecisionReason = home.GetOverviewData(HomePage.OverviewTabName.Manual, HomePage.ManualAssessmentOverview.finalOutcomeReason);
            String additionalComments = home.GetOverviewData(HomePage.OverviewTabName.Manual, HomePage.ManualAssessmentOverview.additionalComments);

            if (!MedicalPracOverviewData && !FuneralOverviewData && !InformantPracOverviewData && !IndunaOverviewData && additionalComments.equals(MS5AdditionalComments) && finalOutcome.equals("") && DecisionReason.equals(""))
                gm.LogPass("MS-5 after Recalculation", "Back to MS-5 after recalculation Successfully");
            else
                gm.LogFail("MS-5 after Recalculation", "Back to MS-5 after recalculation Failed");
            /*
            String medicalPractitionerType =home.GetOverviewData(HomePage.OverviewTabName.Manual,"Medical Practitioner Validation", HomePage.MedicalPractitionerFormFields.medicalPractitionerType);
            String registrationNumber=home.GetOverviewData(HomePage.OverviewTabName.Manual,"Medical Practitioner Validation", HomePage.MedicalPractitionerFormFields.registrationNumber);
            String practiceName=home.GetOverviewData(HomePage.OverviewTabName.Manual,"Medical Practitioner Validation", HomePage.MedicalPractitionerFormFields.practiceName);
            String practiceNumber=home.GetOverviewData(HomePage.OverviewTabName.Manual,"Medical Practitioner Validation", HomePage.MedicalPractitionerFormFields.practiceNumber);
            String contactNumber=home.GetOverviewData(HomePage.OverviewTabName.Manual,"Medical Practitioner Validation", HomePage.MedicalPractitionerFormFields.contactNumber);
            String name=home.GetOverviewData(HomePage.OverviewTabName.Manual,"Medical Practitioner Validation", HomePage.MedicalPractitionerFormFields.name);
            String surname=home.GetOverviewData(HomePage.OverviewTabName.Manual,"Medical Practitioner Validation", HomePage.MedicalPractitionerFormFields.surname);
            String address=home.GetOverviewData(HomePage.OverviewTabName.Manual,"Medical Practitioner Validation", HomePage.MedicalPractitionerFormFields.address);
            String city=home.GetOverviewData(HomePage.OverviewTabName.Manual,"Medical Practitioner Validation", HomePage.MedicalPractitionerFormFields.city);
            String postalCode=home.GetOverviewData(HomePage.OverviewTabName.Manual,"Medical Practitioner Validation", HomePage.MedicalPractitionerFormFields.postalCode);
            String province=home.GetOverviewData(HomePage.OverviewTabName.Manual,"Medical Practitioner Validation", HomePage.MedicalPractitionerFormFields.province);
            String postalcode=home.GetOverviewData(HomePage.OverviewTabName.Manual,"Medical Practitioner Validation", HomePage.MedicalPractitionerFormFields.postalCode);

            String validationOutcome=home.GetOverviewData(HomePage.OverviewTabName.Manual,"Medical Practitioner Validation", HomePage.MedicalPractitionerFormFields.validationOutcome);
            String validationSource=home.GetOverviewData(HomePage.OverviewTabName.Manual,"Medical Practitioner Validation", HomePage.MedicalPractitionerFormFields.validationSource);
            String sourceReferenceNumber=home.GetOverviewData(HomePage.OverviewTabName.Manual,"Medical Practitioner Validation", HomePage.MedicalPractitionerFormFields.sourceReferenceNumber);
            String comments=home.GetOverviewData(HomePage.OverviewTabName.Manual,"Medical Practitioner Validation", HomePage.MedicalPractitionerFormFields.comments);
            System.out.println(registrationNumber+"\t"+practiceName+"\t"+practiceNumber+"\t"+contactNumber+"\t"+name+"\t"+surname+"\t"+address+"\t"+city+"\t"+postalCode+"\t"+province+"\t"+postalCode+"\t"+validationOutcome+"\t"+validationSource+"\t"+sourceReferenceNumber+"\t"+comments);
            //String [] str=home.GetOverviewDataList(HomePage.OverviewTabName.Manual);
            String [] str=home.GetOverviewDataList(HomePage.OverviewTabName.Manual);
            */

            MS5.SelectFinalDecisionAndReason(ComplexClaimAssessment.ReferToFraud, ComplexClaimAssessment.Policy_Abuse);
            String MS5_AdditionalComment = "Submitted to Fraud Investigator";
            gm.SendText(HomePage.AdditionalComments, MS5_AdditionalComment);
            ClickElement(ComplexClaimAssessment.ConfirmationCheckbox);
            home.SubmitClaim();

            //---------------------------------MS-6------------------------------------
            waitforPageload();
            home.FindPolicyUnderTask("Fraud",HomePage.TeamTask, Getvalue.get("Policy Number"), 300);
            home.FindPolicyUnderTask("Fraud",HomePage.MyTask, Getvalue.get("Policy Number"), 300);
            waitforPageload();
            ClickElement(MS5.ExpandForm(HomePage.MedicalPractitionerForm));
            MS5.SubmitValidationsResult(ComplexClaimAssessment.ValidationForm.medical, Getvalue.get("MS6APractitionerValidationOutcome"), Getvalue.get("MS6APractitionerValidationSource"), Getvalue.get("MS6APractionerReferenceNo"), Getvalue.get("MS6APractitionerComments"));

            ClickElement(MS5.ExpandForm(HomePage.FuneralUndertakerFrom));
            MS5.SubmitValidationsResult(ComplexClaimAssessment.ValidationForm.undertaker, Getvalue.get("MS6AFuneralValidationOutcome"), Getvalue.get("MS6AFuneralValidationSource"), Getvalue.get("MS6AFuneralReferenceNo"), Getvalue.get("MS6AFuneralComments"));

            ClickElement(MS5.ExpandForm(HomePage.InformantFrom));
            MS5.SubmitValidationsResult(ComplexClaimAssessment.ValidationForm.informant, Getvalue.get("MS6AInformantValidationOutcome"), Getvalue.get("MS6AInformantValidationSource"), Getvalue.get("MS6AInformantReferenceNo"), Getvalue.get("MS6AInformantComments"));

            ClickElement(MS5.ExpandForm(HomePage.InndunaFrom));
            MS5.SubmitValidationsResult(ComplexClaimAssessment.ValidationForm.induna, Getvalue.get("MS6AIndunaValidationOutcome"), Getvalue.get("MS6AIndunaValidationSource"), Getvalue.get("MS6AIndunaReferenceNo"), Getvalue.get("MS6AIndunaComments"));

            MS6.SelectFinalDecisionOutcome(FraudDesktopAssessment.Invalid_Referral, FraudDesktopAssessment.Simple);
            //MS6.SelectFinalDecisionOutcome("Refer to Field Investigator","F5401542","Simple");
            //MS6.SelectFinalDecisionOutcome("Fraud Confirmed","Fraudulent Documentation","Decline Recommended","Simple");
            String MS6A_AdditionalComments = "Submitted back to Claim Assessor";
            gm.SendText(HomePage.AdditionalComments, MS6A_AdditionalComments);
            String MS6AResult = home.getTextUsingJs(FraudDesktopAssessment.MS6AManualAssessmentResult);
            System.out.println(MS6AResult);
            System.out.println("Potential Fraud Suspected by Assessor - Claim Referred to Fraud Desktop Assessment\n" +
                    "\n" +
                    "Fraud Referral Reason: Fraud Input Required\n" +
                    "\n" +
                    "Additional Comments from Manual Assessor: Sending to MS-6A");

            finalOutcome = home.GetOverviewData(HomePage.OverviewTabName.Manual, HomePage.ManualAssessmentOverview.finalOutcome);
            DecisionReason = home.GetOverviewData(HomePage.OverviewTabName.Manual, HomePage.ManualAssessmentOverview.finalOutcomeReason);
            additionalComments = home.GetOverviewData(HomePage.OverviewTabName.Manual, HomePage.ManualAssessmentOverview.additionalComments);

            if (finalOutcome.equals(ComplexClaimAssessment.ReferToFraud) && DecisionReason.equals(ComplexClaimAssessment.Policy_Abuse) && additionalComments.equals(MS5_AdditionalComment))
                gm.LogPass("Final Outcome for Manual Assessment", "Final Outcome for Manual Assessment validated Successfully on MS-6A");
            else
                gm.LogFail("Final Outcome for Manual Assessment", "Final Outcome for Manual Assessment on MS-6A failed");

            home.SubmitClaim();
            //-----------------------------Back to MS-5--------------------------------------
            home.FindPolicyUnderTask(Getvalue.get("OperationDesk"),HomePage.MyTask, Getvalue.get("Policy Number"), 300);
            //ClickElement(MS5.ExpandForm(HomePage.MedicalPractitionerForm));
            String[] MS6A_MedicalPractitionerFields = new String[]{Getvalue.get("MS5PractitionerType"), Getvalue.get("MS5HPCSANumber"), Getvalue.get("MS5PractitionerName"), Getvalue.get("MS5PractitionerSurname"), Getvalue.get("MS5FacilityName"), Getvalue.get("MS5PractitionerNumber"), Getvalue.get("MS5PracticeContact"), Getvalue.get("MS5BusinessAddress"), Getvalue.get("MS5PracticeCity"), Getvalue.get("MS5PracticePostalcode.toString()"), Getvalue.get("MS5PracticeProvice"),Getvalue.get("MS6APractitionerValidationOutcome"), Getvalue.get("MS6APractitionerValidationSource"), Getvalue.get("MS6APractionerReferenceNo"), Getvalue.get("MS6APractitionerComments")};
            String[] MS6A_FuneralFields = new String[]{Getvalue.get("MS5FuneralParlourName"), Getvalue.get("MS5FuneralDHANo"), Getvalue.get("MS5FuneralCompanyRegistrationNo"), Getvalue.get("MS5FuneralSARSNo"), Getvalue.get("MS6AFuneralValidationOutcome"), Getvalue.get("MS6AFuneralValidationSource"), Getvalue.get("MS6AFuneralReferenceNo"), Getvalue.get("MS6AFuneralComments")};
            String[] MS6A_Informant = new String[]{Getvalue.get("MS5InformantID"), Getvalue.get("MS5InformantDOB"), Getvalue.get("MS5InformantName"), Getvalue.get("MS5InformantSurname"), Getvalue.get("MS5InformantAddress"), Getvalue.get("MS5InformantCity"), Getvalue.get("MS5InformantPostalCode"), Getvalue.get("MS5InformantProvince"), Getvalue.get("MS5InformantRelationToDeceased"), Getvalue.get("MS5InformantContact"), Getvalue.get("MS6AInformantValidationOutcome"), Getvalue.get("MS6AInformantValidationSource"), Getvalue.get("MS6AInformantReferenceNo"), Getvalue.get("MS6AInformantComments")};
            String[] MS6A_Induna = new String[]{Getvalue.get("MS5IndunaCauseofDeath"), Getvalue.get("MS5IndunaPlaceOfDeath"), Getvalue.get("MS5IndunaDeceaseSource"), Getvalue.get("MS5IndunaName"), Getvalue.get("MS5IndunaSurname"), Getvalue.get("MS5IndunaID"), Getvalue.get("MS5IndunaContactNo"), Getvalue.get("MS5IndunaAddress"), Getvalue.get("MS5IndunaCity"), Getvalue.get("MS5IndunaPostalCode"), Getvalue.get("MS5IndunaProvince"), Getvalue.get("MS6AIndunaValidationOutcome"), Getvalue.get("MS6AIndunaValidationSource"), Getvalue.get("MS6AIndunaReferenceNo"), Getvalue.get("MS6AIndunaComments")};

            boolean MS6A_MedicalOverviewData = home.CompareValidationsForms("Medical Practitioner Validation", MS6A_MedicalPractitionerFields, HomePage.OverviewTabName.Fraud);
            boolean MS6A_FuneralOverviewData = home.CompareValidationsForms("Funeral Undertaker Validation", MS6A_FuneralFields, HomePage.OverviewTabName.Fraud);
            boolean MS6A_InformantOverviewData = home.CompareValidationsForms("Informant Validation", MS6A_Informant, HomePage.OverviewTabName.Fraud);
            boolean MS6A_IndunaOverviewData = home.CompareValidationsForms("Induna/Traditional Leader Validation", MS6A_Induna, HomePage.OverviewTabName.Fraud);

            boolean FraudOverviewData = false;
            boolean FraudOutcomeData = false;
            if (!MS6A_MedicalOverviewData && !MS6A_FuneralOverviewData && !MS6A_InformantOverviewData && !MS6A_IndunaOverviewData)
                FraudOverviewData = true;
            else
                FraudOverviewData = false;

            finalOutcome = home.GetOverviewData(HomePage.OverviewTabName.Fraud, HomePage.FraudAssessmentOverview.fraudOutcome);
            String Complexity = home.GetOverviewData(HomePage.OverviewTabName.Fraud, HomePage.FraudAssessmentOverview.complexityType);
            additionalComments = home.GetOverviewData(HomePage.OverviewTabName.Fraud, HomePage.FraudAssessmentOverview.fraudAssessmentComments);

            String MS6A_FraudAdditionalComments = home.getTextUsingJs(ComplexClaimAssessment.FraudAssessmentResults);

            if (finalOutcome.equals(FraudDesktopAssessment.Invalid_Referral) && Complexity.equals(FraudDesktopAssessment.Simple) && additionalComments.equals(MS6A_AdditionalComments))
                FraudOutcomeData = true;
            else
                FraudOutcomeData = false;

            if (FraudOverviewData && FraudOutcomeData && MS6A_FraudAdditionalComments.equals(MS6A_AdditionalComments))
                gm.LogPass("Final Outcome for Manual Assessment", "Final Outcome for Fraud Assessment validated Successfully on MS-5");
            else
                gm.LogFail("Final Outcome for Manual Assessment", "Final Outcome for Fraud Assessment Not validated on MS-5");

            MS5.SelectFinalDecisionAndReason(ComplexClaimAssessment.Approve_Claim);
            String ApproveComment = "Submitted as approved from MS-5";
            gm.SendText(HomePage.AdditionalComments, ApproveComment);
            ClickElement(ComplexClaimAssessment.ConfirmationCheckbox);
            home.SubmitClaim();


        /* String str=gm.GetText(ClaimDeclinePage.SystemRecommendedAction);
        System.out.println("----------------"+str+"----------------");
        gm.SelectDeclineDecision("Decision","Valid Decline");
        gm.SelectDeclineDecision("Reason","The terms and conditions of this Plan are not met");
        gm.SendText(ClaimDeclinePage.AdditionalComments, "adsvh nds h vcdfh vndf ");*/

        /*String v1=home.GetOverviewDataList(HomePage.OverviewTabName.Claim, "Claim Channel");
        String v2=home.GetOverviewDataList(HomePage.OverviewTabName.Policy, "Policy Number");
        String v3=home.GetOverviewDataList(HomePage.OverviewTabName.Deceased, "Deceased ID");
        */

            System.out.println("=====================Flow Search===================");
            gm.GoToURL(EnvironmentVariables.FlowURLForPre);
            flow.LoginToFlow("F7890124", "password",EnvType,BrowserType);
            flow.SearchPolicyNumber(Getvalue.get("Policy Number"));
            flow.OpenFlowComments("APPROVED");
            flow.GetCommentDescriptions("New Documents Appended - Greenline Claim in Progress on InsureWorX");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

    }



    @Test(dataProvider = "ClaimSubmission", description = "Duplicate claim identify on IW")
    public void TC_2(Map<String,String> Getvalue, Method method)  {
        try {
            log.info("================================"+method.getName()+"==================================");
            //test = report.createTest("Duplicate test");
            //test = report.createTest(method.getName()+"Test Duplicate");
            //email.SendEmail();

            //gm.UpdatePolicyStatus("com.ibm.as400.access.AS400JDBCDriver", "jdbc:as400:fnbpre.fnb.co.za", Getvalue.get("Policy Number"), "FNBTTEST5", "FNBTTEST5", 6);
            //gm.ClearWorkItemFromDB("com.ibm.as400.access.AS400JDBCDriver", "jdbc:as400://fnbpre.fnb.co.za;libraries=WORKFLOW;", Getvalue.get("Policy Number"), "FNBFLOW", "FNBFLOW");
            //gm.DeleteClaimsFromDB("com.ibm.as400.access.AS400JDBCDriver", "jdbc:as400:fnbpre.fnb.co.za", Getvalue.get("Policy Number"), "FNBTTEST5", "FNBTTEST5");

            Boolean LoginStatus = login.LoginToInsureworx(Username, Password, EnvType,BrowserType);
            if (LoginStatus)
                gm.LogPass("Insureworx Login Page", "Insureworx Login successful");
                 else
                   gm.LogFail("Insureworx Login Page", "Insureworx Login Unsuccessful");

            //Diarise.Diarization("Documents Required"," Beneficiary form and related IDs ");


            Boolean IsPolicySubmitted = home.SubmitClaimForm(OperationDesk,RequestType,RequestChannel,InsuredRoleType,CoverType,PolicyNumber,DeceasedID,PolicyHolderID,BeneficiaryID,AccountNumber,BranchCode,FirstName,LastName,EmailID);
            if (IsPolicySubmitted)
                gm.LogPass("Policy submitted successfully", "Policy submitted successfully");
                  else
                   gm.LogFail("Policy Not submitted successfully", "Policy Not submitted successfully");


            home.FindPolicyUnderTask(OperationDesk,HomePage.TeamTask, PolicyNumber, 15);
            home.FindPolicyUnderTask(OperationDesk,HomePage.MyTask, PolicyNumber, 15);
            //Diarise.Diarization("Documents Required"," Beneficiary form and related IDs ");
            String DeathValidationResult = getTextUsingJs(VOPDDeathValidations.DeathValidationResults);
            if (DeathValidationResult.equals("Auto Death Validation failed and waiver rules have NOT been applied - Please complete full Manual Validation for Deceased"))
                gm.LogPass("VOPD Outcome Validated", "VOPD Outcome Validated Successfully");
            else
                gm.LogFail("VOPD Outcome not Validation failed", "VOPD Outcome Validation Failed");
            //VOPD.SubmitVOPDValidationForm(VOPD_Status,VOPD_DOD,CauseOfDeath,PlaceOfDeath,DeathDescription,ValidationSource,Status,ValidationOutcome,DeathValidationComments,VOPD_FinalOutcome,VOPDAdditionalComments);

            log.info("=====================Submitting duplicate claim=======================");
            home.SubmitClaimForm(OperationDesk,RequestType,RequestChannel,InsuredRoleType,CoverType,PolicyNumber,DeceasedID,PolicyHolderID,BeneficiaryID,AccountNumber,BranchCode,FirstName,LastName,EmailID);

            log.info("=====Flow Search=====");
            if(EnvType.equals("INT"))
                gm.GoToURL(EnvironmentVariables.FlowURLForInt);
            else
                gm.GoToURL(EnvironmentVariables.FlowURLForPre);

            flow.LoginToFlow("F7890124", "password",EnvType,BrowserType);
            flow.SearchPolicyNumber(PolicyNumber);
            flow.OpenFlowComments("DUPLICATE");
            boolean VerifyDuplicateComments = flow.GetCommentDescriptions("New Documents Appended - Greenline Claim in Progress on InsureWorX");
            if(VerifyDuplicateComments)
                    gm.LogPass("Duplicate Claim-appended to existing open item", "Duplicate Claim-appended to existing open item successfully");
                else
                    gm.LogFail("Duplicate Claim NOT appended to existing open item", "Duplicate Claim NOT appended existing open item");

        } catch (Exception e) {
            gm.LogFail("Failed screen","Test Steps Failed due to exception"+e.getMessage() );
            log.error(e.getMessage());
        }
    }


    @Test(dataProvider = "ClaimSubmission", description = "Declined claim on MS-4")
    public void TC_3(Map<String,String> Getvalue, Method method)  {
        try {
            log.info("================================"+method.getName()+"==================================");
            //email.SendEmail();

            //gm.UpdatePolicyStatus("com.ibm.as400.access.AS400JDBCDriver", "jdbc:as400:fnbpre.fnb.co.za", Getvalue.get("Policy Number"), "FNBTTEST5", "FNBTTEST5", 6);
            //gm.ClearWorkItemFromDB("com.ibm.as400.access.AS400JDBCDriver", "jdbc:as400://fnbpre.fnb.co.za;libraries=WORKFLOW;", Getvalue.get("Policy Number"), "FNBFLOW", "FNBFLOW");
            //gm.DeleteClaimsFromDB("com.ibm.as400.access.AS400JDBCDriver", "jdbc:as400:fnbpre.fnb.co.za", Getvalue.get("Policy Number"), "FNBTTEST5", "FNBTTEST5");

            //gm.launchBrowser("chrome");
            //gm.GoToURL(EnvironmentVariables.InsureworxPre);
            try{
                Boolean LoginStatus = login.LoginToInsureworx(Username, Password, EnvType,BrowserType);
                if (LoginStatus)
                    gm.LogPass("Insureworx Login Page", "Insureworx Login successful");
                else
                    gm.LogFail("Insureworx Login Page", "Insureworx Login Unsuccessful");
            }
            catch (Exception e){
                 gm.LogFail("Insureworx Login Page",e.getMessage());
            }

            try{
            Boolean IsPolicySubmitted = home.SubmitClaimForm(OperationDesk,RequestType,RequestChannel,InsuredRoleType,CoverType,PolicyNumber,DeceasedID,PolicyHolderID,BeneficiaryID,AccountNumber,BranchCode,FirstName,LastName,EmailID);
            if (IsPolicySubmitted)
                gm.LogPass("Policy submitted successfully", "Policy submitted successfully");
                 else
                   gm.LogFail("Policy Not submitted successfully", "Policy Not submitted successfully");
           }
           catch (Exception e){
            gm.LogFail("Claim submission Page","Claim submission failed due to "+e.getMessage());
           }

            //-----------------------------------MS-10 Station---------------------------------------------------
            log.info("===============Manual Astute Death Validation -MS-10A Started===================");
            LogInfo("Manual Astute Death Validation -MS-10A- In progress ");

            try{
            //home.FindPolicyUnderTask(OperationDesk,HomePage.TeamTask, PolicyNumber, 15);
            home.FindPolicyUnderTask(OperationDesk,HomePage.MyTask, PolicyNumber, 15);

            String DeathValidationResult = getTextUsingJs(VOPDDeathValidations.DeathValidationResults);

            if (DeathValidationResult.equals("Auto Death Validation failed and waiver rules have NOT been applied - Please complete full Manual Validation for Deceased"))
                gm.LogPass("VOPD Outcome Validated", "VOPD Outcome Validated Successfully");
            else
                gm.LogFail("VOPD Outcome not Validation failed", "VOPD Outcome Validation Failed");
            VOPD.SubmitVOPDValidationForm(VOPD_Status,VOPD_DOD,CauseOfDeath,PlaceOfDeath,DeathDescription,ValidationSource,Status,ValidationOutcome,DeathValidationComments,VOPD_FinalOutcome,VOPD_FinalOutcomeReason,VOPDAdditionalComments);
            }
            catch (Exception e){
                gm.LogFail("Death validation failed","VOPD Outcome Validation Failed due to "+e.getMessage());
            }
            log.info("===============Declined Station MS-4 Started===================");

            try{
            home.FindPolicyUnderTask(OperationDesk,HomePage.TeamTask, PolicyNumber, 15);
            home.FindPolicyUnderTask(OperationDesk,HomePage.MyTask, PolicyNumber, 15);
            String DeclinedValidationResult = getTextUsingJs(ClaimDeclinePage.SystemRecommendedAction);
            if (DeclinedValidationResult.equals("Suggested Decline - Invalid Claim - Policy Paused During Event Date"))
                gm.LogPass("MS4 Outcome Validated", "Claim Declined Successfully on MS-4");
                  else
                   gm.LogFail("MS4 Outcome not Validation failed", "Failed to declined Successfully on MS-4");

            Decline.DeclineReviewValidationForm("Valid Decline","Death occurred due to the participation in a criminal act","Declined claim on MS-4","R3526");
           }
           catch (Exception e){
            gm.LogFail("Claim decline failed ","Claim decline failed due to "+e.getMessage());
           }


            log.info("=====================Flow Search===================");
            try{
            if(EnvType.equals("INT"))
                gm.GoToURL(EnvironmentVariables.FlowURLForInt);
            else
                gm.GoToURL(EnvironmentVariables.FlowURLForPre);

            flow.LoginToFlow("F7890124", "password",EnvType,BrowserType);
            flow.SearchPolicyNumber(PolicyNumber);
            flow.OpenFlowComments("DECLINED");
            boolean VerifyDuplicateComments = flow.GetCommentDescriptions("Unable to Initiate Claim - Death occurred due to the participation in a criminal act");

            if(VerifyDuplicateComments)
                gm.LogPass("Insureworx Declined", "Claim Declined on Flow Successfully");
                 else
                  gm.LogFail("Insureworx not Declined", "Failed to Decline claim on Flow");
           }
           catch (Exception e){
           gm.LogFail("Declined failed","Failed to decline claim due to "+e.getMessage());
           }
        } catch (Exception e) {
            gm.LogFail("Failed screen","Test Steps Failed due to "+e.getMessage() );
            log.error(e.getMessage());
        }
    }


    @Test(dataProvider = "ClaimSubmission", description="Task diarization limit ")
    public void TC_4(Map<String,String> Getvalue, Method method)  {
        try {

            //gm.UpdatePolicyStatus("com.ibm.as400.access.AS400JDBCDriver", "jdbc:as400:fnbpre.fnb.co.za", Getvalue.get("Policy Number"), "FNBTTEST5", "FNBTTEST5", 6);
            //gm.ClearWorkItemFromDB("com.ibm.as400.access.AS400JDBCDriver", "jdbc:as400://fnbpre.fnb.co.za;libraries=WORKFLOW;", Getvalue.get("Policy Number"), "FNBFLOW", "FNBFLOW");
            //gm.DeleteClaimsFromDB("com.ibm.as400.access.AS400JDBCDriver", "jdbc:as400:fnbpre.fnb.co.za", Getvalue.get("Policy Number"), "FNBTTEST5", "FNBTTEST5");

            //gm.launchBrowser("chrome");
            //gm.GoToURL(EnvironmentVariables.InsureworxPre);
            Boolean LoginStatus = login.LoginToInsureworx(Username, Password, EnvType,BrowserType);
            if (LoginStatus)
                gm.LogPass("Insureworx Login Page", "Insureworx Login successful");
            else
                gm.LogFail("Insureworx Login Page", "Insureworx Login Unsuccessful");



            Boolean IsPolicySubmitted = home.SubmitClaimForm(OperationDesk,RequestType,RequestChannel,InsuredRoleType,CoverType,PolicyNumber,DeceasedID,PolicyHolderID,BeneficiaryID,AccountNumber,BranchCode,FirstName,LastName,EmailID);
            if (IsPolicySubmitted)
                gm.LogPass("Policy submitted successfully", "Policy submitted successfully");
            else
                gm.LogFail("Policy Not submitted successfully", "Policy Not submitted successfully");


            try {
                home.FindPolicyUnderTask(OperationDesk,HomePage.TeamTask, PolicyNumber, 15);
                home.FindPolicyUnderTask(OperationDesk, HomePage.MyTask, PolicyNumber, 15);
                String DeathValidationResult = getTextUsingJs(VOPDDeathValidations.DeathValidationResults);
                if (DeathValidationResult.equals("Manual Astute Death Assessment Required - Automated death validation failed - Please perform a manual death validation check on Astute to confirm the deceased status. Upload the results evidence"))
                    gm.LogPass("MS-10A Outcome Validated", "MS-10A Validated Successfully");
                else
                    gm.LogFail("MS-10A Outcome  Validation failed", "MS-10A Outcome Validation Failed");
            }catch (Exception e){
                gm.LogFail("MS-10A Outcome Validation failed", "MS-10A Outcome Validation Failed");
                log.error("MS-10 field to validate");
            }

            log.info("=======Perform diarization more than 3 time to offboard to flow=====================");

            boolean isDiarizedSuccess=Diarise.processDiarizationExceed(OperationDesk, PolicyNumber,3);
            if(isDiarizedSuccess)
                gm.LogPass("Diarization limit validated", "Diarization limit reached");
            else
                gm.LogFail("Diarization limint failed", "Diarization limit Not reached");

            /*try{
                boolean flag=false;
                int diarizedCount=0;
                for(int i=0;i<=3;i++) {
                Diarise.Diarization(ConfigValue.Client_Uncontactable,ConfigValue.Funeral_Claim_Form);
                if(i<3){
                    WaitforVisibilityOFElement(By.xpath("//div[contains(text(),'A diarised task for policy FI8109639 has expired')]" ), 240);
                    ClickElement(By.xpath("//Span[contains(text(),'Open Task')]"));
                    WaitforVisibilityOFElement(By.xpath("//mat-label[contains(text(),'Task Status')]/ancestor::mat-form-field//input"));
                    String TaskStats=gm.GetText(By.xpath("//mat-label[contains(text(),'Task Status')]/ancestor::mat-form-field//input"));
                    if(TaskStats.equals("expired")){
                        flag=true;
                        diarizedCount++;
                     }else {
                        flag=false; break;
                     }
                }
             }
              if(flag && diarizedCount==3)
                  gm.LogPass( "Task diarized above its diarized limit");
              else
                  gm.LogFail("Task Not diarized  its diarized limit");
            }catch (Exception e){
                gm.LogFail("Task Not diarized  its diarized limit");
            }*/


            //VOPD.SubmitVOPDValidationForm(VOPD_Status,VOPD_DOD,CauseOfDeath,PlaceOfDeath,DeathDescription,ValidationSource,Status,ValidationOutcome,DeathValidationComments,VOPD_FinalOutcome,VOPD_FinalOutcomeReason,VOPDAdditionalComments);
            //String AdditionalComments="Invalid claim identified";
            //MS2B.SubmitPASReviewFormAsInvalid(ReviewClaimInfo.CloseClaim,ReviewClaimInfo.InsufficientClaimDetails,AdditionalComments);

            log.info("=======================Flow Execution============================");

            flow.LoginToFlow("F7890124","password", EnvType,BrowserType);
            flow.SearchPolicyNumber(PolicyNumber);
            boolean VerifyWorkItem=flow.VerifyFlowWorkItem("FUNERLCLM","NTU","FNRWRK");
            flow.OpenFlowComments("NTU");
            boolean VerifyDuplicateComments = flow.GetCommentDescriptions("Client Uncontactable on InsureWorX - Claim Closed");
            if(VerifyDuplicateComments && VerifyWorkItem)
                gm.LogPass("Insureworx Refer to flow", "Claim sent to on Flow Successfully");
                 else
                   gm.LogFail("Insureworx Refer to flow", "Failed to send claim on Flow");

        } catch (Exception e) {
            gm.LogFail("Failed screen","Test Steps Failed due to "+e.getMessage() );
            log.error(e.getMessage());
        }
    }



    @Test(dataProvider = "ClaimSubmission", description="Repeatedly returned status as alive")
    public void TC_5(Map<String,String> Getvalue, Method method)  {
        try {

            //gm.UpdatePolicyStatus("com.ibm.as400.access.AS400JDBCDriver", "jdbc:as400:fnbpre.fnb.co.za", Getvalue.get("Policy Number"), "FNBTTEST5", "FNBTTEST5", 6);
            //gm.ClearWorkItemFromDB("com.ibm.as400.access.AS400JDBCDriver", "jdbc:as400://fnbpre.fnb.co.za;libraries=WORKFLOW;", Getvalue.get("Policy Number"), "FNBFLOW", "FNBFLOW");
            //gm.DeleteClaimsFromDB("com.ibm.as400.access.AS400JDBCDriver", "jdbc:as400:fnbpre.fnb.co.za", Getvalue.get("Policy Number"), "FNBTTEST5", "FNBTTEST5");


            Boolean LoginStatus = login.LoginToInsureworx(Username, Password, EnvType,BrowserType);
            if (LoginStatus)
                gm.LogPass("Insureworx Login Page", "Insureworx Login successful");
            else
                gm.LogFail("Insureworx Login Page", "Insureworx Login Unsuccessful");




            Boolean IsPolicySubmitted = home.SubmitClaimForm(OperationDesk,RequestType,RequestChannel,InsuredRoleType,CoverType,PolicyNumber,DeceasedID,PolicyHolderID,BeneficiaryID,AccountNumber,BranchCode,FirstName,LastName,EmailID);
            if (IsPolicySubmitted)
                gm.LogPass("Policy submitted successfully", "Policy submitted successfully");
            else
                gm.LogFail("Policy Not submitted successfully", "Policy Not submitted successfully");



            try {
                home.FindPolicyUnderTask(OperationDesk,HomePage.TeamTask, PolicyNumber, 15);
                home.FindPolicyUnderTask(OperationDesk, HomePage.MyTask, PolicyNumber, 15);
                String DeathValidationResult = getTextUsingJs(VOPDDeathValidations.DeathValidationResults);
                log.info("Astute Death Validation Results: "+DeathValidationResult);

                if (DeathValidationResult.equals("Manual Astute Death Assessment Required - Automated death validation failed - Please perform a manual death validation check on Astute to confirm the deceased status. Upload the results evidence"))
                    gm.LogPass("MS-10A Outcome Validated", "MS-10A Validated Successfully");
                else
                    gm.LogFail("MS-10A Outcome  Validation failed", "MS-10A Outcome Validation Failed");
                VOPD.SubmitVOPDValidationForm(VOPD_Status,VOPD_DOD,CauseOfDeath,PlaceOfDeath,DeathDescription,ValidationSource,Status,ValidationOutcome,DeathValidationComments,VOPD_FinalOutcome,VOPD_FinalOutcomeReason,VOPDAdditionalComments);
            }catch (Exception e){
                gm.LogFail("MS-10A Outcome Validation failed", "MS-10A Outcome Validation Failed");
                log.error("MS-10 field to validate");
            }



            try {
                home.FindPolicyUnderTask(OperationDesk,HomePage.TeamTask, PolicyNumber, 15);
                home.FindPolicyUnderTask(OperationDesk, HomePage.MyTask, PolicyNumber, 15);
                String DeathValidationResult = getTextUsingJs(VOPDDeathValidations.DeathValidationResults);
                log.info("Complex Death Validation Results: "+DeathValidationResult);

                String [] AstuteComments=DeathValidationResult.split(":");
                boolean CommentReceived=VOPDAdditionalComments.equals(AstuteComments[1].trim());
                log.info("Astute comments received : "+AstuteComments[1].trim());

                boolean DeathValidationResult_Comments=DeathValidationResult.contains("Manual Astute Death Assessment Required - Automated death validation failed - Please perform a manual death validation check on Astute to confirm the deceased status. Upload the results evidence");
                log.info("MS-10 Death Validation comments "+DeathValidationResult);
                if(CommentReceived && DeathValidationResult_Comments)
                    gm.LogPass("MS-10B outcome Validated", "MS-10B Validated Successfully");
                else
                    gm.LogFail("MS-10B Outcome  Validation failed", "MS-10B Outcome Validation Failed");
                VOPD.SubmitComplexValidationForm(VOPD_Status,VOPD_DOD,CauseOfDeath,PlaceOfDeath,DeathDescription,ValidationSource,Status,ValidationOutcome,DeathValidationComments,Complex_FinalOutcome,Complex_FinalOutcomeReason,Complex_AdditionalComments);
            }catch (Exception e){
                gm.LogFail("MS-10B Outcome Validation failed", "MS-10B Outcome Validation Failed");
                log.error("MS-10 field to validate");
            }


            log.info("=======================Flow Execution============================");

            flow.LoginToFlow("F7890124","password", EnvType,BrowserType);
            flow.SearchPolicyNumber(PolicyNumber);
            boolean VerifyWorkItem=flow.VerifyFlowWorkItem("FUNERLCLM","NTU","END");
            flow.OpenFlowComments("NTU");
            boolean VerifyDuplicateComments = flow.GetCommentDescriptions("ALIVE Status Repeatedly Returned from Death Validation Service");
            if(VerifyDuplicateComments && VerifyWorkItem)
                gm.LogPass("Insureworx Refer to flow", "Claim sent to on Flow Successfully");
            else
                gm.LogFail("Insureworx Refer to flow", "Failed to send claim on Flow");

        } catch (Exception e) {
            log.error(e.getMessage());
        }
    }




    /*
        @Test(dataProvider = "ClaimSubmission")
        public void TC_6(Map<String,String> Getvalue, Method method)  {
            try {
                test = report.createTest(method.getName());
                //email.SendEmail();
                gm.UpdatePolicyStatus("com.ibm.as400.access.AS400JDBCDriver", "jdbc:as400:fnbpre.fnb.co.za", Getvalue.get("Policy Number"), "FNBTTEST5", "FNBTTEST5", 6);
                gm.ClearWorkItemFromDB("com.ibm.as400.access.AS400JDBCDriver", "jdbc:as400://fnbpre.fnb.co.za;libraries=WORKFLOW;", Getvalue.get("Policy Number"), "FNBFLOW", "FNBFLOW");
                gm.DeleteClaimsFromDB("com.ibm.as400.access.AS400JDBCDriver", "jdbc:as400:fnbpre.fnb.co.za", Getvalue.get("Policy Number"), "FNBTTEST5", "FNBTTEST5");

                gm.launchBrowser("chrome");
                gm.GoToURL(EnvironmentVariables.InsureworxPre);
                Boolean LoginStatus = login.LoginToInsureworx(Getvalue.get("Username"), Getvalue.get("Password"));
                if (LoginStatus)
                    gm.LogPass("Insureworx Login Page", "Insureworx Login successful");
                else
                    gm.LogFail("Insureworx Login Page", "Insureworx Login Unsuccessful");

                //--------------------------------------------------------------------------------------

                Boolean IsPolicySubmitted = home.SubmitClaimForm(Getvalue.get("OperationDesk"),Getvalue.get("RequestType"), Getvalue.get("RequestChannel"), Getvalue.get("ProcessCategory"), Getvalue.get("SubProcessCategory"), Getvalue.get("Policy Number"), Getvalue.get("DeceasedID"), Getvalue.get("PolicyHolderID"), Getvalue.get("BeneficiaryID"), Getvalue.get("FirstName"), Getvalue.get("LastName"), Getvalue.get("7124634535"), Getvalue.get("EmailID"), Getvalue.get("AccountNumber"), Getvalue.get("BranchCode"));
                if (IsPolicySubmitted)
                    gm.LogPass("Policy submitted successfully", "Policy submitted successfully");
                else
                    gm.LogFail("Policy Not submitted successfully", "Policy Not submitted successfully");


                home.FindPolicyUnderTask(Getvalue.get("OperationDesk"),HomePage.TeamTask, Getvalue.get("Policy Number"), 800);
                home.FindPolicyUnderTask(Getvalue.get("OperationDesk"),HomePage.MyTask, Getvalue.get("Policy Number"), 800);
                String DeathValidationResult = getTextUsingJs(VOPDDeathValidations.DeathValidationResults);
                if (DeathValidationResult.equals("Auto Death Validation failed and waiver rules have NOT been applied - Please complete full Manual Validation for Deceased"))
                    gm.LogPass("VOPD Outcome Validated", "VOPD Outcome Validated Successfully");
                else
                    gm.LogFail("VOPD Outcome not Validation failed", "VOPD Outcome Validation Failed");
                VOPD.SubmitVOPDValidationForm(Getvalue.get("VOPD_Status"), Getvalue.get("VOPD_DOD"), Getvalue.get("CauseOfDeath"),Getvalue.get("PlaceOfDeath"), Getvalue.get("DeathDescription"), Getvalue.get("ValidationSource"), Getvalue.get("Status"), Getvalue.get("ValidationOutcome"), Getvalue.get("DeathValidationComments"), Getvalue.get("VOPD_FinalOutcome"), Getvalue.get("VOPDAdditionalComments"));


                //-----------------Beneficiary Tracing--------------------
                System.out.println("Beneficiary Tracing - MS-7 Started");
                home.FindPolicyUnderTask(Getvalue.get("OperationDesk"),HomePage.TeamTask, Getvalue.get("Policy Number"), 300);
                home.FindPolicyUnderTask(Getvalue.get("OperationDesk"),HomePage.MyTask, Getvalue.get("Policy Number"), 300);
                String BeneficiaryResult = home.getTextUsingJs(BeneficiaryTrace.BeneficiaryValidationResult);
                if (BeneficiaryResult.equals("Client Initiated Claim Request Received - The Claimant details provided does not match the Beneficiary details for the Policy. Please attempt to contact the correct Beneficiary and inform of the potential claim. Beneficiary details were retrieved from MINT."))
                    gm.LogPass("Beneficiary Outcome Validated", "Beneficiary Outcome Validated Successfully");
                else
                    gm.LogFail("Beneficiary Outcome not Validation failed", "Beneficiary Outcome Validation Failed");
                BeneficiaryTrace.SubmitBeneficiaryTracingForm(Getvalue.get("BeneficiaryType"), Getvalue.get("BeneficiaryNo"), Getvalue.get("BeneficiaryAccount"), Getvalue.get("BeneficiaryBranchCode"), Getvalue.get("RelationToDeceased"), Getvalue.get("RelationSource"), Getvalue.get("BeneficiaryOutcome"), Getvalue.get("BeneficiaryAdditionalComments"));
                home.SubmitClaim(HomePage.SubmitFormNotification);

                gm.GoToURL(EnvironmentVariables.FlowURLForPre);
                flow.LoginToFlow("F7890124", "password");
                flow.SearchPolicyNumber(Getvalue.get("Policy Number"));
                boolean VerifyWorkItem=flow.VerifyFlowWorkItem("FUNERLCLM","INDEXED","FNRWRK");
                flow.OpenFlowComments("INDEXED");
                boolean VerifyDuplicateComments = flow.GetCommentDescriptions("Claim Referred to Flow for Long-Term Beneficiary Tracing");
                if(VerifyDuplicateComments && VerifyWorkItem)
                    gm.LogPass("Insureworx Refer to flow", "Claim sent to on Flow Successfully");
                else
                    gm.LogFail("Insureworx Refer to flow", "Failed to send claim on Flow");


            } catch (Exception e) {
                log.error(e.getMessage());
            }
        }
    */

    @Test(dataProvider = "ClaimSubmission")
    public void TC_7(Map<String,String> Getvalue, Method method) throws InterruptedException, EmailException {
        try {


            test = report.createTest("Insureworx Approved Test");
            //gm.UpdatePolicyStatus("com.ibm.as400.access.AS400JDBCDriver", "jdbc:as400:fnbtst.fnb.co.za", Getvalue.get("Policy Number"), "FNBTTEST5", "FNBTTEST5", 6);
            //gm.ClearWorkItemFromDB("com.ibm.as400.access.AS400JDBCDriver", "jdbc:as400://fnbtst.fnb.co.za;libraries=WORKFLOW;", Getvalue.get("Policy"), "FNBFLOW", "FNBFLOW");
            //gm.DeleteClaimsFromDB("com.ibm.as400.access.AS400JDBCDriver", "jdbc:as400:fnbtst.fnb.co.za", Getvalue.get("Policy Number"), "FNBTTEST5", "FNBTTEST5");
            //email.SendEmail(EmailUsername,EmailPassword,EmailSubject,EmailBody);

            //gm.launchBrowser("chrome");
            //gm.GoToURL(EnvironmentVariables.InsureworxPre)    ;


            Boolean LoginStatus = login.LoginToInsureworx(Username,Password, EnvType,BrowserType);
            if (LoginStatus)
                gm.LogPass("Insureworx Login Page", "Insureworx Login successful");
            else
                gm.LogFail("Insureworx Login Page", "Insureworx Login Unsuccessful");


            //-------------------------Upload Functionality----------------------------
             /*
            home.FindPolicyUnderTask(HomePage.MyTask,Policy,300);
            MS5.ClickElement(MS5.ExpandForm(HomePage.MedicalPractitionerForm));
            String path=System.getProperty("user.dir")+"\\src\\test\\java\\InputData\\Welcome Letter-FI.pdf";
            //By locator=By.xpath("//app-medical-validations/div/app-validation-result/div/div/div/app-uploadfile//span[1]/mat-icon");
            robot.UploadFiles(HomePage.MediacalFileUpload,path);
            WaitforVisibilityOFElement(HomePage.UploadedFiles);
            boolean b1=home.VerifyCRMImage(path);
            boolean b2=pdf.DownloadandVerifyCRMFile(EnvironmentVariables.DownloadFilePath+"Welcome Letter-FI.pdf");
            home.ClosePDFDoc();
            pdf.DeleteFile(EnvironmentVariables.DownloadFilePath+"Welcome Letter-FI.pdf");
            */


            //--------------------------------------------------------------------------------------
            log.info("===============Claim Submitted===================");
            Boolean IsPolicySubmitted = home.SubmitClaimForm(OperationDesk,RequestType,RequestChannel,InsuredRoleType,CoverType,PolicyNumber,DeceasedID,PolicyHolderID,BeneficiaryID,AccountNumber,BranchCode,FirstName,LastName,EmailID);
            if (IsPolicySubmitted)
                gm.LogPass("Policy submitted successfully", "Policy submitted successfully");
            else
                gm.LogFail("Policy Not submitted successfully", "Policy Not submitted successfully");


            //-----------------------------------MS-10 Station---------------------------------------------------
            log.info("===============Manual Astute Death Validation -MS-10A Started===================");

            home.FindPolicyUnderTask(OperationDesk,HomePage.TeamTask, PolicyNumber, 150);
            home.FindPolicyUnderTask(OperationDesk,HomePage.MyTask, PolicyNumber, 150);

            LogInfo("Manual Astute Death Validation -MS-10A- In progress ");
            String DeathValidationResult = getTextUsingJs(VOPDDeathValidations.DeathValidationResults);

            if (DeathValidationResult.equals("Auto Death Validation failed and waiver rules have NOT been applied - Please complete full Manual Validation for Deceased"))
                gm.LogPass("VOPD Outcome Validated", "VOPD Outcome Validated Successfully");
            else
                gm.LogFail("VOPD Outcome not Validation failed", "VOPD Outcome Validation Failed");
            VOPD.SubmitVOPDValidationForm(VOPD_Status,VOPD_DOD,CauseOfDeath,PlaceOfDeath,DeathDescription,ValidationSource,Status,ValidationOutcome,DeathValidationComments,VOPD_FinalOutcome,VOPD_FinalOutcomeReason,VOPDAdditionalComments);


            //-----------------Beneficiary Account Validation MS-8B--------------------
            /*
            System.out.println("Beneficiary Tracing - MS-7 Started");

            home.FindPolicyUnderTask(operationDesk,HomePage.TeamTask, policyNumber, 300);
            home.FindPolicyUnderTask(operationDesk,HomePage.MyTask, policyNumber, 300);

            String BeneficiaryResult = home.getTextUsingJs(BeneficiaryTrace.BeneficiaryValidationResult);
            if (BeneficiaryResult.equals("Client Account Validation Failed - Account Does Not Exist - Please Review and Confirm Account Details"))
                gm.LogPass("Beneficiary Outcome Validated", "Beneficiary Outcome Validated Successfully");
            else
                gm.LogFail("Beneficiary Outcome not Validation failed", "Beneficiary Outcome Validation Failed");
            MS_8B.SubmitBeneficiaryForm_8B(Getvalue.get("BeneficiaryType"), Getvalue.get("BeneficiaryNo"), Getvalue.get("BeneficiaryAccount"), Getvalue.get("BeneficiaryBranchCode"), Getvalue.get("RelationToDeceased"), Getvalue.get("RelationSource"), Getvalue.get("BeneficiaryOutcome"), Getvalue.get("BeneficiaryAdditionalComments"));
            */
            //-------------------------Beneficiary Account Validations-MS8C-----------------------------------

            log.info("===============Beneficiary Account Validations -MS-8C Started===================");
            home.FindPolicyUnderTask(OperationDesk,HomePage.TeamTask, PolicyNumber, 800);
            home.FindPolicyUnderTask(OperationDesk,HomePage.MyTask, PolicyNumber, 800);
            LogInfo("Manual Astute Death Validation -MS-8C- In progress ");
            String HyphenResult = home.getTextUsingJs(BeneficiaryAccountValidation.HyphenAccountResult);
            if (HyphenResult.equals("Client Account Validation Failed - Account Does Not Exist - Please Review and Confirm Account Details"))
                gm.LogPass("Beneficiary  Account Validations", "Beneficiary Account Validations Form Submitted Successfully");
            else
                gm.LogFail("Beneficiary Account Validations", "Beneficiary Account Validations Form Submitted Failed");
            log.info("Beneficiary Account Validations - MS-8C Ended");
            Hyphen.SubmitAccountValidationForm(HyphenBeneficiaryType,HyphenBeneficiaryBankName,HyphenBeneficiaryNumber,HyphenBeneficiaryAccountType,HyphenBeneficiaryAccountNumber,HyphenBeneficiaryAccBranchCode,HyphenRelationtoDeceasedDropdown,HyphenRelationSource,HyphenRelationshipSource,HyphenValidationSource,HyphenStatus,HyphenValidationOutcome,BeneficiaryAccountExist,BeneficiaryAccountAcceptPayment,IsBeneficiaryAccountHolder,IsBenficiaryAccountTypeValid,IsBeneficiaryAccountOpen,IsBenficiaryAccOpen3Months,HyphenFinalOutcome,HyphenAdditionalComments);


            //--------------------------Real Time screening------------------------------------------
            log.info("===============Real Time Screening- MS-3 Started===================");
            home.FindPolicyUnderTask(OperationDesk,HomePage.MyTask, PolicyNumber, 300);

            String RTS_Result = home.getTextUsingJs(RealTimeScreening.RTS_Result);
            if (RTS_Result.equals("Unable to Screen Beneficiary via CIS/Hogan – Please Screen Beneficiary via RTS Tool"))
                gm.LogPass("RTS Validations", "RTS Validations Form Submitted Successfully");
                 else
                  gm.LogFail("RTS Validations", "RTS Validations Form Submitted Failed");

            RTS.SubmitRTSForm(RTSReferenceNumber, RTSResult);

            //-------------------------ComplexClaimAssessment(MS-5)-----------------------------------

            log.info("===============Complex ClaimAssessment Validations- MS-5 Started===================");
            //home.FindPolicyUnderTask(operationDesk,HomePage.TeamTask, policyNumber, 300);
            home.FindPolicyUnderTask(OperationDesk,HomePage.MyTask, PolicyNumber, 300);
            String ComplexAssessment = "Business Filter\n" +
                    "Manual Assessment - Business Rules Not Passed - Deceased Cover Changed in the Last 12 Months - Unnatural Death - Review System Assessment Results and complete Manual Claims Assessment\n" +
                    "\n" +
                    "Risk Filter\n" +
                    "Manual Assessment - Manual Assessment Required - Account Validated Manually - Review Results, Request Documents if Required and Complete Manual Claims Assessment";
            String MS5_Results = home.getTextUsingJs(ComplexClaimAssessment.ComplexAssessmentResults);
            if (MS5_Results.equals(ComplexAssessment))
                gm.LogPass("MS-5 Recalculation", "MS-5 Submitted for Recalculation Successfully");
                 else
                   gm.LogFail("MS-5 Recalculation", "MS-5 Forms Submitted for Recalculation Failed");

            MS5.SelectFinalDecisionAndReason(ComplexClaimAssessment.Approve_Claim);
            String ApproveComment = "Submitted as approved from MS-5";
            gm.SendText(HomePage.AdditionalComments, ApproveComment);
            ClickElement(ComplexClaimAssessment.ConfirmationCheckbox);
            home.SubmitClaim();

            log.info("=====================Flow Search===================");
            if(EnvType.equals("INT"))
                gm.GoToURL(EnvironmentVariables.FlowURLForInt);
                 else
                   gm.GoToURL(EnvironmentVariables.FlowURLForPre);

            flow.LoginToFlow("F7890124", "password",EnvType,BrowserType);
            flow.SearchPolicyNumber(Getvalue.get("Policy Number"));
            flow.OpenFlowComments("APPROVED");
            Boolean flag=flow.GetCommentDescriptions("Claim Approved on InsureWorX");
            if(flag)
              gm.LogPass("Approved on Flow", "Approved on Flow Successfully");
                 else
                  gm.LogFail("Not Approved", "Not Approved on Flow");

        } catch (Exception e) {
            gm.LogFail("Failed screen","Test Steps Failed due to "+e.getMessage());
            log.error(e.getMessage());
        }

    }


   /* @DataProvider(name="ClaimSubmission")
    public Object[][] value(ITestContext context) throws Exception
   {
	   String sheetname=context.getCurrentXmlTest().getParameter("sheetName");
	   System.out.println(sheetname);
	   Object[][] c1=gm.ReadExcel(EnvironmentVariables.ExcelsheetPath,sheetname);
	   return c1;	   
   }*/


    /*
    @DataProvider(name = "ClaimSubmission")
    public static Object[][] value(Method m) throws Exception {
        String TestCase = m.getName();
        List<Map<String, String>> list = GenericMethod.ReadExcelSheet(EnvironmentVariables.ExcelsheetPath, "TestData");
        List<Map<String, String>> ExecutionList = new ArrayList<>();
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).get("Test_Case").equalsIgnoreCase(TestCase)) {
                ExecutionList.add(list.get(i));
            }
        }
        return (Object[][]) ExecutionList.toArray();
    }
    */

    @Test(dataProvider = "ClaimSubmission")
    public void TC_8(Map<String,String> Getvalue, Method method)  {
        try {
            test = report.createTest(method.getName());

            gm.UpdatePolicyStatus("com.ibm.as400.access.AS400JDBCDriver", "jdbc:as400:fnbpre.fnb.co.za", Getvalue.get("Policy Number"), "FNBTTEST5", "FNBTTEST5", 6);
            gm.ClearWorkItemFromDB("com.ibm.as400.access.AS400JDBCDriver", "jdbc:as400://fnbpre.fnb.co.za;libraries=WORKFLOW;", Getvalue.get("Policy Number"), "FNBFLOW", "FNBFLOW");
            gm.DeleteClaimsFromDB("com.ibm.as400.access.AS400JDBCDriver", "jdbc:as400:fnbpre.fnb.co.za", Getvalue.get("Policy Number"), "FNBTTEST5", "FNBTTEST5");
            //String url=gm.getURL();

            Boolean LoginStatus = login.LoginToInsureworx(Getvalue.get("Username"), Getvalue.get("Password"), EnvType,BrowserType);
            if (LoginStatus)
                gm.LogPass("Insureworx Login Page", "Insureworx Login successful");
            else
                gm.LogFail("Insureworx Login Page", "Insureworx Login Unsuccessful");

            //--------------------------------------------------------------------------------------

            home.FindPolicyUnderTask(Getvalue.get("OperationDesk"),HomePage.TeamTask, Getvalue.get("Policy Number"), 800);
            home.FindPolicyUnderTask(Getvalue.get("OperationDesk"),HomePage.MyTask, Getvalue.get("Policy Number"), 800);
            String OCRValidationResult = getTextUsingJs(ReviewClaimInfo_OCR.ReviewValidationResults_OCR);
            if (OCRValidationResult.equals("No Deceased ID Number captured/extracted"))
                gm.LogPass("OCR Outcome Validated", "OCR Outcome Validated Successfully");
            else
                gm.LogFail("OCR Outcome not Validation failed", "OCR Outcome Validation Failed");

            String AdditionalComments="Non funeral request identified";
            MS2B.SubmitPASReviewFormAsInvalid(ReviewClaimInfo.NonFuneralClaimRequest,ReviewClaimInfo.FuneralClaimRequest,AdditionalComments);

            gm.GoToURL(EnvironmentVariables.FlowURLForInt);
            flow.LoginToFlow("F7890124", "password",EnvType,BrowserType);
            flow.SearchPolicyNumber(Getvalue.get("Policy Number"));
            flow.OpenFlowComments("NEW");
            boolean NonFuneralRequest = flow.GetCommentDescriptions("Claim Request Referred to Flow For Manual Indexing - Non-Funeral (FI) Claim Request Identified");
            if(NonFuneralRequest)
                gm.LogPass("Non funeral indexing", "Claim offboarded on Flow Successfully");
                 else
                   gm.LogFail("Non funeral indexing", "Failed to offboard claim on Flow");


        } catch (Exception e) {
            log.error(e.getMessage());
        }
    }

    @Test(dataProvider = "ClaimSubmission")
    public void TC_9(Map<String,String> Getvalue, Method method)  {
        try {
            test = report.createTest(method.getName());

            gm.UpdatePolicyStatus("com.ibm.as400.access.AS400JDBCDriver", "jdbc:as400:fnbpre.fnb.co.za", Getvalue.get("Policy Number"), "FNBTTEST5", "FNBTTEST5", 6);
            gm.ClearWorkItemFromDB("com.ibm.as400.access.AS400JDBCDriver", "jdbc:as400://fnbpre.fnb.co.za;libraries=WORKFLOW;", Getvalue.get("Policy Number"), "FNBFLOW", "FNBFLOW");
            gm.DeleteClaimsFromDB("com.ibm.as400.access.AS400JDBCDriver", "jdbc:as400:fnbpre.fnb.co.za", Getvalue.get("Policy Number"), "FNBTTEST5", "FNBTTEST5");
            email.SendEmail(Getvalue.get("EmailUsername"),Getvalue.get("EmailPassword"),Getvalue.get("Email Subject"),Getvalue.get("Email Body"));

            String url=gm.getURL();
            Boolean LoginStatus = login.LoginToInsureworx(Getvalue.get("Username"), Getvalue.get("Password"), EnvType,BrowserType);
            if (LoginStatus)
                gm.LogPass("Insureworx Login Page", "Insureworx Login successful");
            else
                gm.LogFail("Insureworx Login Page", "Insureworx Login Unsuccessful");

            //--------------------------------------------------------------------------------------

            home.FindPolicyUnderTask(Getvalue.get("OperationDesk"),HomePage.TeamTask, Getvalue.get("Policy Number"), 800);
            home.FindPolicyUnderTask(Getvalue.get("OperationDesk"),HomePage.MyTask, Getvalue.get("Policy Number"), 800);
            String OCRValidationResult = getTextUsingJs(ReviewClaimInfo_OCR.ReviewValidationResults_OCR);
            if (OCRValidationResult.equals("No Deceased ID Number captured/extracted"))
                gm.LogPass("OCR Outcome Validated", "OCR Outcome Validated Successfully");
            else
                gm.LogFail("OCR Outcome not Validation failed", "OCR Outcome Validation Failed");

            String AdditionalComments="Closing funeral request";
            MS2B.SubmitPASReviewFormAsInvalid(ReviewClaimInfo.CloseClaim,ReviewClaimInfo.InsufficientClaimDetails,AdditionalComments);

            gm.GoToURL(EnvironmentVariables.FlowURLForInt);
            flow.LoginToFlow("F7890124", "password",EnvType,BrowserType);
            flow.SearchPolicyNumber(Getvalue.get("Policy Number"));
            flow.OpenFlowComments("NTU");
            boolean NonFuneralRequest = flow.GetCommentDescriptions("Unable to Initiate Claim - Insufficient Details Provided");
            if(NonFuneralRequest)
                gm.LogPass("Closing claim", "Claim offboarded on Flow Successfully");
            else
                gm.LogFail("Closing claim", "Failed to offboard claim on Flow");


        } catch (Exception e) {
            log.error(e.getMessage());
        }
    }


    @DataProvider(name = "ClaimSubmission")
    public Object[][] values(Method m, ITestContext context) throws Exception {
        String TestCase = m.getName();
        List<Map<String, String>> ReadEnvironmentType=GenericMethod.ReadEnvironmentTypeFromExcel(EnvironmentVariables.ExcelsheetPath,"TestCase");
        String EnvType=ReadEnvironmentType.get(0).get("EnvironmentType");
        String BrowserType=ReadEnvironmentType.get(0).get("BrowserType");

        //gm.launchBrowser(BrowserType);
        List<Map<String, String>> list=null;
        if(EnvType.equals("INT")) {
            list= GenericMethod.ReadExcelSheet(EnvironmentVariables.ExcelsheetPath, "INT_TestData");
        }
        else {
            list = GenericMethod.ReadExcelSheet(EnvironmentVariables.ExcelsheetPath, "QA_TestData");
        }
        List<Map<String, String>> ExecutionList = new ArrayList<>();
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).get("Test_Case").equalsIgnoreCase(TestCase)) {
                ExecutionList.add(list.get(i));}
        }

        return new Object[][]{
                ExecutionList.toArray()
        };
    }

    @AfterMethod
    public void teardown() {
        try{
            if(driver!=null){
                driver.quit();
            }
        }catch (NoSuchSessionException e){
            log.error(e.getMessage());
        }
    }

    @AfterTest
    public void FlushReport(){
        report.flush();
    }


}