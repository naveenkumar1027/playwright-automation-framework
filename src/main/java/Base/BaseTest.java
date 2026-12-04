package Base;

import DriverFactory.DriverFactory;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.Page;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import DriverFactory.*;

public class BaseTest {

    protected Page page;
    protected BrowserContext context;
    protected DriverFactory  driverFactory;

    @BeforeMethod
    public void setUp() {
        driverFactory = new DriverFactory();
        page = driverFactory.initBrowser();
        context = driverFactory.getContext();
    }

    @AfterMethod(alwaysRun = false)
    public void tearDown()
    {
        driverFactory.quitBrowser();
    }
}
