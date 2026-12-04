package Pages;

import Utils.ConfigReader;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class LoginPage {

    private final Page page;

    private final Locator emailInput;
    private final Locator passwordInput;
    private final Locator signInButton;

    public LoginPage(Page page) {
        Page page1;
        this.page = page;
        page1 = page;
        page1.navigate(ConfigReader.get("baseUrl"));
        this.emailInput = page.getByLabel("Email");
        this.passwordInput = page.getByLabel("Password");
        this.signInButton = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Sign In"));
    }

    public void enterEmail(String email) {
        emailInput.fill(email);
    }

    public void enterPassword(String password) {
        passwordInput.fill(password);
    }

    public void clickSignIn() {
        signInButton.click();
    }

    public HomePage login(String email, String password) {
        enterEmail(email);
        enterPassword(password);
        clickSignIn();
        return new HomePage(page);
    }

    public Locator getSignInButton() {
        return signInButton;
    }
}
