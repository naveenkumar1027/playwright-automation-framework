package listeners;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.microsoft.playwright.Page;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import driverfactory.DriverFactory;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class Listeners implements ITestListener {
    private static final String REPORT_DIR = "Suite-Reports";
    private static ExtentReports extent;
    private static final ThreadLocal<ExtentTest> test = new ThreadLocal<>();

    private static synchronized ExtentReports getExtent() {
        if (extent == null) {
            try {
                Files.createDirectories(Paths.get(REPORT_DIR, "screenshots"));
            } catch (IOException e) {
                throw new RuntimeException("Failed to create report output directory", e);
            }
            ExtentSparkReporter spark = new ExtentSparkReporter(REPORT_DIR + "/Test-report.html");
            spark.config().setReportName("EventHub Automation Report");
            spark.config().setDocumentTitle("Test Report");
            extent = new ExtentReports();
            extent.attachReporter(spark);
            extent.setSystemInfo("Person", "Naveenkumar S");
        }
        return extent;
    }

    private ExtentTest getTest(ITestResult result) {
        ExtentTest t = test.get();
        if (t == null) {
            String name = result.getMethod().getMethodName();
            String desc = result.getMethod().getDescription();
            t = getExtent().createTest(name, desc == null ? "" : desc);
            test.set(t);
        }
        return t;
    }

    @Override
    public void onStart(ITestContext context) {
        getExtent();
    }

    @Override
    public void onTestStart(ITestResult result) {
        test.remove();
        getTest(result);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        getTest(result).pass("Test passed");
        test.remove();
    }

    @Override
    public void onTestFailure(ITestResult result) {
        ExtentTest t = getTest(result);
        Throwable error = result.getThrowable();
        if (error != null) {
            error.printStackTrace();
            t.fail(error);
        } else {
            t.fail("Test failed");
        }

        try {
            Page page = DriverFactory.getPage();
            if (page != null) {
                String fileName = result.getMethod().getMethodName() + ".png";
                page.screenshot(new Page.ScreenshotOptions()
                        .setPath(Paths.get(REPORT_DIR, "screenshots", fileName))
                        .setFullPage(true));
                t.addScreenCaptureFromPath("screenshots/" + fileName);
            }
        } catch (Exception e) {
            t.warning("Could not capture screenshot: " + e.getMessage());
        }
        test.remove();
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        Throwable error = result.getThrowable();
        if (error != null) {
            getTest(result).skip(error);
        } else {
            getTest(result).skip("Test skipped");
        }
        test.remove();
    }

    @Override
    public void onFinish(ITestContext context) {
        getExtent().flush();
    }
}