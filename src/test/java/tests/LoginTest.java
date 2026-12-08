package tests;
import base.BaseTest;
import dataprovider.LoginDataProvider;
import org.testng.annotations.BeforeMethod;
import pages.HomePage;
import pages.LoginPage;
import pages.LoginPage.*;
import utilites.ConfigReader;
import org.testng.annotations.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

    public class LoginTest extends BaseTest {
        LoginPage loginPage;

        @BeforeMethod
        public void initPage() {
            loginPage = new LoginPage(page);
        }

        @Test(description = "Login with valid credentials")
        public void validLogin() {
            HomePage homePage = loginPage.login(ConfigReader.get("email"), ConfigReader.get("password"));
            assertThat(homePage.getExploreAllEventsLink()).isVisible();
        }

        @Test(dataProvider = "invalidLoginData", dataProviderClass = LoginDataProvider.class)
        public void invalidLogin(String email, String password) {
            loginPage.login(email, password);
            assertThat(loginPage.get()).isVisible();
        }

    }
