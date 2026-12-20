package utill;

import com.microsoft.playwright.*;

public class WebDriver {

    private static Playwright playwright;
    private static Browser browser;
    private static BrowserContext context;
    private static Page page;

    public static Page getDriver() {

        if (page == null) {

            playwright = Playwright.create();

            String browserName =
                    ConfigReader.properties.getProperty("browser");

            BrowserType.LaunchOptions options =
                    new BrowserType.LaunchOptions()
                            .setHeadless(Boolean.parseBoolean(
                                    ConfigReader.properties.getProperty("headless")))
                            .setSlowMo(Integer.parseInt(
                                    ConfigReader.properties.getProperty("slowMo")));

            switch (browserName) {
                case "firefox":
                    browser = playwright.firefox().launch(options);
                    break;

                case "webkit":
                    browser = playwright.webkit().launch(options);
                    break;

                default:
                    browser = playwright.chromium().launch(options);
                    break;
            }

            context = browser.newContext();
            page = context.newPage();

            page.setDefaultTimeout(Integer.parseInt(
                    ConfigReader.properties.getProperty("timeout")));
        }

        return page;
    }
    public static void quitDriver() {

        if (context != null) {
            context.close();
        }

        if (browser != null) {
            browser.close();
        }

        if (playwright != null) {
            playwright.close();
        }

        page = null;
        context = null;
        browser = null;
        playwright = null;
    }
}