import Base.BaseTest;
import Pages.HomePage;
import Pages.LoginPage;
import Utils.ConfigReader;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class LoginTest extends BaseTest {

    @Test(description = "Login with valid credentials")
    public void validLogin() {
        try {
            LoginPage loginPage = new LoginPage(page);
            HomePage homePage = loginPage.login(ConfigReader.get("email"), ConfigReader.getPassword("password"));
            assertThat(homePage.getExploreAllEventsLink()).isVisible();
        }catch (NumberFormatException e) {
            System.out.println(" Exception Error : " + e.getMessage());
        }
    }
    @DataProvider(name = "invalidLoginData")
    public Object[][] invalidLoginData() {
        String[] users = ConfigReader.get("invalidEmail").split(",");
        String[] passwords = ConfigReader.get("invalidPassword").split(",");

        Object[][] data = new Object[users.length][2];
        for (int i = 0; i < users.length; i++) {
            data[i][0] = users[i].trim();
            data[i][1] = passwords[i].trim();
        }
        return data;
    }

    @Test(dataProvider = "invalidLoginData", description = "Login with invalid credentials")
    public void invalidLogin(String email, String password) {
        try {
            LoginPage loginPage = new LoginPage(page);
            loginPage.login(email, password);
            System.out.println("Tried: " + email + " / " + password);
            assertThat(loginPage.getSignInButton()).isVisible();
        }
        catch (NumberFormatException e) {
            System.out.println("Exception Error: " + e.getMessage());
        }
    }
}
