package listeners;

import driver.DriverFactory;
import org.testng.ITestListener;
import org.testng.ITestResult;
import utils.ScreenshotUtils;

public class TestListener implements ITestListener {
    public TestListener () {
        System.out.println(">>> TestListener constructor");
    }

    @Override
    public void onTestStart (ITestResult result) {
        System.out.println(">>> Test Start: " + result.getName());
    }
    @Override
    public void onTestFailure (ITestResult result) {
        System.out.println(">>> Test Failure");
        String testName = result.getName();
            ScreenshotUtils.capture(DriverFactory.getDriver(),testName);
            System.out.println("Screenshot saved for: " + testName);
        System.out.println(">>> Screenshot Saved");
    }
}