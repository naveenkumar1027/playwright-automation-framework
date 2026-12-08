package pages;

import com.microsoft.playwright.FrameLocator;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

import java.nio.file.Paths;

public class FrameWorkPage {

    private final Page page;

    public FrameWorkPage(Page page) {
        this.page = page;
    }

    public String getTitle() {
        return page.title();
    }

    public Locator getHideShowTextbox() {
        return page.getByPlaceholder("Hide/Show Example");
    }

    public void clickHide() {
        page.locator("#hide-textbox").click();
    }

    public void handleAlert()
    {
        page.onDialog(dialog -> {
            System.out.println("Alert says: " + dialog.message());
            dialog.accept();
        });
        page.locator("#alertbtn").click();
    }

    public String getFrameText()
    {
        FrameLocator frameLocator = page.frameLocator("#courses-iframe");
        frameLocator.getByRole(AriaRole.LINK, new FrameLocator.GetByRoleOptions().setName("Learning paths")).click();
        return frameLocator.locator(".inner-box h1").textContent();
    }

    public void takeScreenshots()
    {
        page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get("Suite-Reports/screenshots/screenshot.png")));
        Locator textBox = page.getByPlaceholder("Hide/Show Example");
        textBox.screenshot(new Locator.ScreenshotOptions().setPath(Paths.get(
                "Suite-Reports/screenshots/screenshot2.png")));
        page.locator("#hide-textbox").click();
        page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get("Suite-Reports/screenshot3.png")));
    }
}
