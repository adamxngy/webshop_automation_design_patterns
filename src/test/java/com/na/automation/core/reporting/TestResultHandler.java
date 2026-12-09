package com.na.automation.core.reporting;

import com.na.automation.core.utils.ScreenshotUtils;
import jdk.jshell.spi.ExecutionControlProvider;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;

import java.nio.file.Path;

public class TestResultHandler {
    private static final Logger logger = LogManager.getLogger(TestResultHandler.class);

    public void handleResult(ITestResult result, WebDriver driver) {
        String testName = result.getMethod().getMethodName();

        if (result.getStatus() == ITestResult.FAILURE) {
            logger.error("Failed test: " + testName, result.getThrowable());

            if (driver != null) {
                try {
                    Path screenshotPath = ScreenshotUtils.takeScreenshot(driver, testName);
                    logger.info("Screenshot saved: {}", screenshotPath);
                } catch (Exception e) {
                    logger.error("Failed to capture screenshot", e);
                }
            }
        } else if (result.getStatus() == ITestResult.SUCCESS) {
            logger.info("Test passed: {}", testName);
        } else if (result.getStatus() == ITestResult.SKIP) {
            logger.warn("Test skipped: {}", testName);
        }
    }
}
