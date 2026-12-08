package tests;
import base.BaseTest;
import pages.ChildWindowPage;
import utilites.ConfigReader;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Tracing;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.nio.file.Paths;

public class ChildWindowTest extends BaseTest
{
    private ChildWindowPage childWindowPage;

    @BeforeMethod
    public void openPracticePage() {
        page.navigate(ConfigReader.get("practiceLoginUrl"));
        childWindowPage = new ChildWindowPage(page);
    }

    @Test
    public void browserContextAndPage()
    {
            System.out.println("Pages open in this context: " + context.pages().size());
    }

    @Test(description = "Open child window, read email, switch back to parent")
    public void childWindowHandle()
    {
            Page newPage = childWindowPage.openChildWindow(context);
            String email = childWindowPage.getEmailFromChildWindow(newPage);
            childWindowPage.getUsername().fill(email);
            System.out.println(childWindowPage.getUsername().inputValue());
            page.waitForTimeout(5000);
    }

    @Test(description = "Select a dropdown option with selectOption()")
    public void dropdown()
    {
            childWindowPage.selectDropdown("Teacher");
            page.waitForTimeout(5000);
    }

    @Test
    public void radioAndCheckbox()
    {
            Locator radioBtn = childWindowPage.getUserRadio();
            radioBtn.click();
            childWindowPage.getOkayButton().click();
            Assert.assertTrue(radioBtn.isChecked());

            Locator checkBox = childWindowPage.getTermsCheckbox();
            checkBox.check();
            Assert.assertTrue(checkBox.isChecked());
            page.waitForTimeout(5000);
    }

    @Test
    public void traceDemo()
    {
            context.tracing().start(new Tracing.StartOptions()
                    .setScreenshots(true)
                    .setSnapshots(true)
                    .setSources(true));
            childWindowPage.getUsername().fill("practiceUser");
            childWindowPage.getUserRadio().click();
            childWindowPage.getOkayButton().click();
            context.tracing().stop(new Tracing.StopOptions().setPath(Paths.get("C:\\Users\\ICANIO-10096\\IdeaProjects\\Fixing-FrameWork\\Suite-Reports/trace.zip")));
    }
}