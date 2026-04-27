package org.ninjacrm.genericutility;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;

import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

public class ListenerUtility implements ITestListener, ISuiteListener {

    // Driver should be passed from your framework/test class
    public static WebDriver driver;

    @Override
    public void onTestSuccess(ITestResult result) {
        Reporter.log("onTestSuccess", true);
    }

    @Override
    public void onTestFailure(ITestResult result) {

        Reporter.log("onTestFailure", true);

        try {
            // Take screenshot from existing driver
            TakesScreenshot ts = (TakesScreenshot) driver;

            File temp = ts.getScreenshotAs(OutputType.FILE);

            File dest = new File("./errorShots/images.png");

            FileHandler.copy(temp, dest);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        Reporter.log("onTestSkipped", true);
    }
}