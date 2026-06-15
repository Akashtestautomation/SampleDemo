package Methods;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class ExtentManager extends GenericMethod {

    private static ExtentReports extent ;

    @BeforeSuite
    public static ExtentReports getInstance() {
        if (extent == null) {
            String path=System.getProperty("user.dir")+"\\Report\\IW_Automation_Report.html";
            ExtentSparkReporter reporter = new ExtentSparkReporter(path);
            reporter.config().setDocumentTitle("IW Automation Report");
            reporter.config().setReportName("IW Regression Test Report");
            extent = new ExtentReports();
            extent.attachReporter(reporter);

        }
        return extent;
    }
}
