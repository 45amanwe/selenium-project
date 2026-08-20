package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.SuccessPage;
import utils.ConfigReader;

/**
 * LoginTest - Login functionality ke test cases.
 * Demo site: https://practicetestautomation.com/practice-test-login/
 */
public class LoginTest extends BaseTest {

    private LoginPage loginPage;
    private SuccessPage successPage;
    private String baseUrl;

    @BeforeMethod
    public void navigateToLoginPage() {
        baseUrl = ConfigReader.getBaseUrl();
        driver.get(baseUrl);
        loginPage = new LoginPage(driver);
    }

    // ========== Positive Test Cases ==========

    @Test(priority = 1, description = "Valid credentials se login hona chahiye")
    public void testSuccessfulLogin() {
        loginPage.login("student", "Password123");

        successPage = new SuccessPage(driver);
        Assert.assertTrue(successPage.isSuccessPageDisplayed(),
                "Login success page display nahi ho raha!");

        String currentUrl = successPage.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("practicetestautomation.com/logged-in-successfully"),
                "Login ke baad URL sahi nahi hai!");
    }

    @Test(priority = 2, description = "Login ke baad success message dikhna chahiye")
    public void testSuccessMessage() {
        loginPage.login("student", "Password123");

        successPage = new SuccessPage(driver);
        String message = successPage.getSuccessMessage();
        Assert.assertTrue(message.contains("Logged In Successfully") || message.contains("Congratulations"),
                "Success message sahi nahi hai! Actual: " + message);
    }

    // ========== Negative Test Cases ==========

    @Test(priority = 3, description = "Galat username se login nahi hona chahiye")
    public void testInvalidUsername() {
        loginPage.login("wronguser", "Password123");

        Assert.assertTrue(loginPage.isErrorDisplayed(),
                "Error message display nahi ho raha galat username pe!");

        String error = loginPage.getErrorMessage();
        Assert.assertTrue(error.contains("Your username is invalid"),
                "Error message sahi nahi hai! Actual: " + error);
    }

    @Test(priority = 4, description = "Galat password se login nahi hona chahiye")
    public void testInvalidPassword() {
        loginPage.login("student", "wrongpass");

        Assert.assertTrue(loginPage.isErrorDisplayed(),
                "Error message display nahi ho raha galat password pe!");

        String error = loginPage.getErrorMessage();
        Assert.assertTrue(error.contains("Your password is invalid"),
                "Error message sahi nahi hai! Actual: " + error);
    }

    @Test(priority = 5, description = "Empty fields se login nahi hona chahiye")
    public void testEmptyCredentials() {
        loginPage.clickLogin();

        Assert.assertTrue(loginPage.isErrorDisplayed(),
                "Error message display nahi ho raha empty credentials pe!");
    }

    // ========== Logout Test ==========

    @Test(priority = 6, description = "Login ke baad logout hona chahiye")
    public void testLogout() {
        loginPage.login("student", "Password123");

        successPage = new SuccessPage(driver);
        Assert.assertTrue(successPage.isSuccessPageDisplayed(),
                "Pehle login toh hona chahiye!");

        successPage.clickLogout();

        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("practicetestautomation.com"),
                "Logout ke baad redirect sahi nahi hua!");
    }
}
