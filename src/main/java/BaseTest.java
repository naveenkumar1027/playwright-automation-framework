import Utils.ConfigReader;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.Page;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {

    protected Page page;
    protected BrowserContext context;

    @BeforeMethod
    public void setUp() {
        page = DriverFactory.initBrowser();
        context = DriverFactory.getContext();
    }

    @AfterMethod(alwaysRun = false)
    public void tearDown()
    {
        DriverFactory.quitBrowser();
    }
}
