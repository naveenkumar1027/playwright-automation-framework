package DriverFactory;

import Utils.ConfigReader;
import com.microsoft.playwright.*;
import lombok.Getter;

public class DriverFactory {

    private static Playwright playwright;
    private static Browser browser;
    private static BrowserContext context;
    private static Page page;

    public  Page initBrowser() {
        boolean headless = Boolean.parseBoolean(ConfigReader.get("headless"));
        playwright = Playwright.create();
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setChannel("chrome").setHeadless(headless));
        context = browser.newContext();
        page = context.newPage();
        page.setDefaultTimeout(Double.parseDouble(ConfigReader.get("timeout")));
        return page;
    }

    public Page getPage() {
        return page;
    }

    public BrowserContext getContext() {
        return context;
    }
    public  void quitBrowser() {
        context.close();
        browser.close();
        playwright.close();
    }
}
