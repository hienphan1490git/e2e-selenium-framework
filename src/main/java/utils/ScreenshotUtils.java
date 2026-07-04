package utils;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;

public class ScreenshotUtils {
    public static String capture (WebDriver driver, String testName) {
        File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
        File directory = new File("reports/screenshots");
        if (!directory.exists()) {
            boolean created = directory.mkdirs();
            if (!created) {
                System.out.println("Cannot create screenshot directory.");
            }
        }
        String path = "reports/screenshots/" + testName + ".png";

        try {
            FileUtils.copyFile(src, new File(path));
        }
        catch (IOException e) {
            System.err.println("Failed to save screenshot: " + e.getMessage());
        }
        return path;
    }
}
