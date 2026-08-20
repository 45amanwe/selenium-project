package utils;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * ScreenshotUtil - Test fail hone par screenshot leta hai.
 */
public class ScreenshotUtil {

    /**
     * Screenshot capture karke screenshots folder mein save karta hai.
     * @param driver - WebDriver instance
     * @param testName - test ka naam (file name ke liye)
     * @return screenshot file ka path
     */
    public static String takeScreenshot(WebDriver driver, String testName) {
        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        String filePath = "screenshots/" + testName + "_" + timestamp + ".png";

        File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        File destFile = new File(filePath);

        try {
            FileUtils.copyFile(srcFile, destFile);
            System.out.println("Screenshot saved: " + filePath);
        } catch (IOException e) {
            System.out.println("Screenshot lene mein error aaya: " + e.getMessage());
        }

        return filePath;
    }
}
