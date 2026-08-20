package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * SuccessPage - Login success hone ke baad ka page.
 */
public class SuccessPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // ========== Web Elements ==========

    @FindBy(tagName = "h1")
    private WebElement successHeader;

    @FindBy(xpath = "//a[contains(text(),'Log out')]")
    private WebElement logoutButton;

    // ========== Constructor ==========

    public SuccessPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    // ========== Actions ==========

    /**
     * Success page ka header text return karta hai.
     */
    public String getSuccessMessage() {
        wait.until(ExpectedConditions.visibilityOf(successHeader));
        return successHeader.getText();
    }

    /**
     * Check karta hai ki successfully logged in page display ho raha hai.
     */
    public boolean isSuccessPageDisplayed() {
        try {
            wait.until(ExpectedConditions.visibilityOf(successHeader));
            return successHeader.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Logout button click karta hai.
     */
    public void clickLogout() {
        wait.until(ExpectedConditions.elementToBeClickable(logoutButton));
        logoutButton.click();
    }

    /**
     * Current URL return karta hai.
     */
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}
