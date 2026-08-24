package com.automation.tests;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Shared browser / login / menu helpers used by Purchase Return flows.
 *
 * Credentials (optional env vars):
 *   SF_URL, SF_USERNAME, SF_PASSWORD
 */
public class BaseTest {

    protected WebDriver driver;
    protected WebDriverWait wait;

    protected void startBrowser() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--disable-notifications");
        options.addArguments("--disable-popup-blocking");
        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(40));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(60));
    }

    protected void login() {
        String url = envOr("SF_URL", "https://login.salesforce.com");
        String username = envOr("SF_USERNAME", "");
        String password = envOr("SF_PASSWORD", "");

        driver.get(url);

        WebElement userBox = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("username")));
        userBox.clear();
        userBox.sendKeys(username);

        WebElement passBox = driver.findElement(By.id("password"));
        passBox.clear();
        passBox.sendKeys(password);

        clickSafely(driver.findElement(By.id("Login")));

        wait.until(ExpectedConditions.or(
                ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[contains(@class,'slds-global-header')]")),
                ExpectedConditions.visibilityOfElementLocated(By.xpath("//one-app-nav-bar | //div[@role='navigation']")),
                ExpectedConditions.urlContains("lightning")
        ));
        System.out.println("Login successful.");
    }

    /**
     * Opens a Salesforce nav / app-launcher item by visible name.
     */
    protected void goToMenu(String menuName) {
        try {
            WebElement existing = driver.findElement(
                    By.xpath("//a[@title='" + menuName + "' or normalize-space(.)='" + menuName + "']"));
            clickSafely(existing);
            return;
        } catch (Exception ignored) {
            // fall through to App Launcher search
        }

        WebElement launcher = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@title='App Launcher' or contains(@class,'slds-icon-waffle')]")));
        clickSafely(launcher);

        WebElement search = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//input[@placeholder='Search apps and items...' or @placeholder='Search apps and items']")));
        search.clear();
        search.sendKeys(menuName);

        WebElement item = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[.//*[normalize-space(.)='" + menuName + "']] | //one-app-launcher-menu-item[.//*[normalize-space(.)='" + menuName + "']]")));
        clickSafely(item);
    }

    protected void clickSafely(WebElement element) {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(element));
            ((JavascriptExecutor) driver).executeScript(
                    "arguments[0].scrollIntoView({block:'center'});", element);
            element.click();
        } catch (ElementClickInterceptedException e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
        }
    }

    protected void closeBrowser(long waitMs) {
        try {
            Thread.sleep(waitMs);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        if (driver != null) {
            driver.quit();
        }
    }

    private static String envOr(String key, String fallback) {
        String value = System.getenv(key);
        return (value == null || value.isBlank()) ? fallback : value;
    }
}
