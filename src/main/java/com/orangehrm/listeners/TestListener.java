
package com.orangehrm.listeners;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.orangehrm.base.BaseTest;
import com.orangehrm.utilities.ExtentManager;

public class TestListener implements ITestListener {

	ExtentReports extent = ExtentManager.getInstance();
    ExtentTest test;

    @Override
    public void onTestStart(ITestResult result) {
        test = extent.createTest(result.getName());
        test.info("Test execution started");
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        test.pass("Test passed successfully");
    }

    @Override
    public void onTestFailure(ITestResult result) {

        test.fail(result.getThrowable());

        BaseTest baseTest = (BaseTest) result.getInstance();
        WebDriver driver = baseTest.getDriver();

        System.out.println("Test Failed: " + result.getName());
        System.out.println("Current URL: " + driver.getCurrentUrl());

        try {
            File source = ((TakesScreenshot) driver)
                    .getScreenshotAs(OutputType.FILE);

            String path = System.getProperty("user.dir")
                    + "/screenshots/" + result.getName() + ".png";

            Files.createDirectories(
                    Paths.get(System.getProperty("user.dir"), "screenshots"));

            Files.copy(source.toPath(), Paths.get(path),
                    StandardCopyOption.REPLACE_EXISTING);

            test.addScreenCaptureFromPath(path);

            System.out.println("Screenshot saved at: " + path);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        test.skip("Test skipped");
    }

    @Override
    public void onFinish(org.testng.ITestContext context) {
        extent.flush();
    }
}
