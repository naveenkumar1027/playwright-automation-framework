package pages;

import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class ChildWindowPage
{

    private final Page page;

    public ChildWindowPage(Page page)
    {
        this.page = page;
    }

    public Locator getBlinkingLink()
    {
        return page.locator(".blinkingText").first();
    }

    public Locator getUsername()
    {
        return page.getByLabel("Username");
    }

    public void selectDropdown(String option)
    {
        page.getByRole(AriaRole.COMBOBOX).selectOption(option);
    }

    public Locator getUserRadio()
    {
        return page.getByRole(AriaRole.RADIO, new Page.GetByRoleOptions().setName("User"));
    }

    public Locator getOkayButton()
    {
        return page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Okay"));
    }

    public Locator getTermsCheckbox()
    {
        return page.getByRole(AriaRole.CHECKBOX, new Page.GetByRoleOptions().setName(" I Agree to the terms and conditions"));
    }

    public Page openChildWindow(BrowserContext context)
    {
        Locator locator = getBlinkingLink();
        Page newPage = context.waitForPage(() -> locator.first().click());
        newPage.waitForLoadState();
        return newPage;
    }

    public String getEmailFromChildWindow(Page newPage)
    {
        String text = newPage.locator(".red").textContent();
        return text.split("at ")[1].split(" ")[0];
    }
}
