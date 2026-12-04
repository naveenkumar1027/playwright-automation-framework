import Base.BaseTest;
import Utils.ConfigReader;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.WaitUntilState;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class FrameWorkTest extends BaseTest {

    private Pages.FrameWorkPage frameWorkPage;

    @BeforeMethod
    public void openPracticePage() {
        page.navigate(ConfigReader.get("automationPracticeUrl"));
        frameWorkPage = new Pages.FrameWorkPage(page);
    }

    @Test
    public void launchChromium()
    {
        try {
            System.out.println("Page title: " + frameWorkPage.getTitle());
        }catch (Exception e) {
            System.out.println("Exception Error: " + e.getMessage());
        }
    }

    @Test(description = "Verify element is visible, then hidden")
    public void visibleAndHidden() {
        try {
            assertThat(frameWorkPage.getHideShowTextbox()).isVisible();
            frameWorkPage.clickHide();
            assertThat(frameWorkPage.getHideShowTextbox()).isHidden();
        }catch (Exception e) {
            System.out.println("Exception Error: " + e.getMessage());
        }
    }

    @Test(description = "Handle an alert popup")
    public void popupAlert() {
        try {
            frameWorkPage.handleAlert();
        }catch (Exception e) {
            System.out.println("Exception Error: " + e.getMessage());
        }
        page.waitForTimeout(2000);
    }

    @Test(description = "Work inside an iframe")
    public void frames() {
        try {
            String text = frameWorkPage.getFrameText();
            System.out.println(text);
        }catch (Exception e) {
            System.out.println("Exception Error: " + e.getMessage());
        }
    }

    @Test
    public void screenshots() {
        try {
            frameWorkPage.takeScreenshots();
        }
        catch (Exception e) {
            System.out.println("Exception Error: " + e.getMessage());
        }
    }
}
