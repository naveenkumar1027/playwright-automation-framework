package listeners;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.microsoft.playwright.Page;
import driverfactory.DriverFactory;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.nio.file.Paths;

public class Listeners implements ITestListener {

    private static ExtentReports extent;
    private static final ThreadLocal<ExtentTest> test  = new ThreadLocal<>();

    @Override
    public void onStart(ITestContext context) {
        if (extent == null) {
            ExtentSparkReporter spark = new ExtentSparkReporter("Reports/Test-report.html");
            spark.config().setReportName("EventHub Automation Report");
            spark.config().setDocumentTitle("Test Report");
            extent = new ExtentReports();
            extent.attachReporter(spark);
            extent.setSystemInfo("Person", "Naveenkumar S");
        }
    }

    @Override
    public void onTestStart(ITestResult result) {
        String name = result.getMethod().getMethodName();
        String desc = result.getMethod().getDescription();
        test.set(extent.createTest(name, desc));
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        test.get().pass("Test passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        test.get().fail(result.getThrowable());
        Page page = DriverFactory.getPage();
        if (page != null) {
            String fileName = "Error Screenshot";
            page.screenshot(new Page.ScreenshotOptions()
                    .setPath(Paths.get("screenshots2/" + fileName))
                    .setFullPage(true));
            test.get().addScreenCaptureFromPath("screenshots3/" + fileName);
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        test.get().skip("Test skipped");
    }

    @Override
    public void onFinish(ITestContext context) {
        extent.flush();
    }
}