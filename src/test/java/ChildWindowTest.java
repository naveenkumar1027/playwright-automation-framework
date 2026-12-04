import Utils.ConfigReader;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Tracing;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.nio.file.Paths;

public class ChildWindowTest extends BaseTest
{
    private Pages.ChildWindowPage childWindowPage;

    @BeforeMethod
    public void openPracticePage() {
        page.navigate(ConfigReader.get("practiceLoginUrl"));
        childWindowPage = new Pages.ChildWindowPage(page);
    }

    @Test
    public void browserContextAndPage()
    {
        try {
            System.out.println("Pages open in this context: " + context.pages().size());
        }
        catch (Exception e) {
            System.out.println("Exception Error: " + e.getMessage());
        }
    }

    @Test(description = "Ways to extract text: textContent, innerText, inputValue")
    public void textExtraction()
    {
        try {
            Locator link = childWindowPage.getBlinkingLink();
            System.out.println("textContent: " + link.textContent());
            System.out.println("innerText:   " + link.innerText());

            childWindowPage.getUsername().fill("practice");
            System.out.println("inputValue:  " + childWindowPage.getUsername().inputValue());
        }
        catch (Exception e) {
            System.out.println("Exception Error: " + e.getMessage());
        }
    }

    @Test(description = "Open child window, read email, switch back to parent")
    public void childWindowHandle()
    {
        try {
            Page newPage = childWindowPage.openChildWindow(context);
            String email = childWindowPage.getEmailFromChildWindow(newPage);
            childWindowPage.getUsername().fill(email);
            System.out.println(childWindowPage.getUsername().inputValue());
            page.waitForTimeout(5000);
        }catch (Exception e) {
            System.out.println("Exception Error: " + e.getMessage());
        }
    }

    @Test(description = "Select a dropdown option with selectOption()")
    public void dropdown()
    {
        try {
            childWindowPage.selectDropdown("Teacher");
            page.waitForTimeout(5000);
        }
        catch (Exception e) {
            System.out.println("Exception Error: " + e.getMessage());
        }
    }

    @Test
    public void radioAndCheckbox()
    {
        try {
            Locator radioBtn = childWindowPage.getUserRadio();
            radioBtn.click();
            childWindowPage.getOkayButton().click();
            Assert.assertTrue(radioBtn.isChecked());

            Locator checkBox = childWindowPage.getTermsCheckbox();
            checkBox.check();
            Assert.assertTrue(checkBox.isChecked());
            page.waitForTimeout(5000);
        }
        catch (Exception e) {
            System.out.println("Exception Error: " + e.getMessage());
        }
    }

    @Test
    public void traceDemo()
    {
        try {
            context.tracing().start(new Tracing.StartOptions()
                    .setScreenshots(true)
                    .setSnapshots(true)
                    .setSources(true));
            childWindowPage.getUsername().fill("practiceuser");
            childWindowPage.getUserRadio().click();
            childWindowPage.getOkayButton().click();
            context.tracing().stop(new Tracing.StopOptions().setPath(Paths.get("trace.zip")));
        }
        catch (Exception e) {
            System.out.println("Exception Error: " + e.getMessage());
        }
    }
}