package hooks;

import com.microsoft.playwright.Page;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import utill.ConfigReader;
import utill.WebDriver;

import java.awt.*;
import java.nio.file.Paths;

public class Hooks {

    protected Page page;

    @BeforeMethod
    public void setUp() {

        page = WebDriver.getDriver();

        if (Boolean.parseBoolean(
                ConfigReader.properties.getProperty("fullscreen"))
                && !GraphicsEnvironment.isHeadless()) {

            Dimension dimension =
                    Toolkit.getDefaultToolkit().getScreenSize();

            page.setViewportSize(
                    (int) dimension.getWidth(),
                    (int) dimension.getHeight());
        }

        page.navigate(
                ConfigReader.properties.getProperty("baseUrl"));
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {

        try {
            if (page != null) {

                page.screenshot(new Page.ScreenshotOptions()
                        .setPath(Paths.get(
                                ConfigReader.properties.getProperty("screenshotPath")))
                        .setFullPage(Boolean.parseBoolean(
                                ConfigReader.properties.getProperty("fullPageScreenshot"))));
            }
        } finally {
            WebDriver.quitDriver();
            page = null;
        }
    }
}