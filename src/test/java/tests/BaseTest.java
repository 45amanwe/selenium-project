package tests;

import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import utils.ConfigReader;
import utils.DriverManager;
import utils.ScreenshotUtil;

/**
 * BaseTest - Sabhi test classes isko extend karengi.
 * Browser setup aur teardown yahan hota hai.
 */
public class BaseTest {

    protected WebDriver driver;

    @BeforeMethod
    @Parameters({"browser"})
    public void setUp(@Optional String browser) {
        // Agar testng.xml se browser nahi aaya toh config se le lo
        if (browser == null || browser.isEmpty()) {
            browser = ConfigReader.getBrowser();
        }
        DriverManager.initDriver(browser);
        driver = DriverManager.getDriver();
    }

    @AfterMethod
    public void tearDown(ITestResult result) {
        // Agar test FAIL hua toh screenshot lo
        if (result.getStatus() == ITestResult.FAILURE) {
            ScreenshotUtil.takeScreenshot(driver, result.getName());
        }
        DriverManager.quitDriver();
    }
}
