package tests;

import base.BaseTest;
import pages.FrameWorkPage;
import utils.ConfigReader;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.WaitUntilState;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class FrameWorkTest extends BaseTest {

    private FrameWorkPage frameWorkPage;

    @BeforeMethod
    public void openPracticePage() {
        page.navigate(ConfigReader.get("automationPracticeUrl"));
        frameWorkPage = new FrameWorkPage(page);
    }

    @Test
    public void launchChromium()
    {
            System.out.println("Page title: " + frameWorkPage.getTitle());
    }

    @Test(description = "Verify element is visible, then hidden")
    public void visibleAndHidden() {
            assertThat(frameWorkPage.getHideShowTextbox()).isVisible();
            frameWorkPage.clickHide();
            assertThat(frameWorkPage.getHideShowTextbox()).isHidden();
    }

    @Test(description = "Handle an alert popup")
    public void popupAlert() {
            frameWorkPage.handleAlert();
        page.waitForTimeout(2000);
    }

    @Test(description = "Work inside an iframe")
    public void frames() {
            String text = frameWorkPage.getFrameText();
            System.out.println(text);
    }

    @Test
    public void screenshots() {
            frameWorkPage.takeScreenshots();
    }
}
