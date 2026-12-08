package driverfactory;

import utilites.ConfigReader;
import com.microsoft.playwright.*;
import lombok.Getter;

public class DriverFactory {

    private static Playwright playwright;
    private static Browser browser;
    private static BrowserContext context;
    private static Page page;

    public  static Page initBrowser() {
        boolean headless = Boolean.parseBoolean(ConfigReader.get("headless"));
        playwright = Playwright.create();
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setChannel("chrome").setHeadless(headless).setSlowMo(3000));
        context = browser.newContext();
        page = context.newPage();
        return page;
    }

    public static Page getPage() {
        return page;
    }

    public static BrowserContext getContext() {
        return context;
    }
    public static void  quitBrowser() {
        context.close();
        browser.close();
        playwright.close();
    }
}
