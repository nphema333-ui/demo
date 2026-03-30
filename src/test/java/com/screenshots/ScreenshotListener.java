package com.screenshots;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.demoblaze.util.ExtentReportNG;

import java.io.File;
import java.io.IOException;

public class ScreenshotListener implements ITestListener {

    private WebDriver driver;
    private ExtentReports extentReports = ExtentReportNG.getReportObject(); 
    private ExtentTest test;

    @Override
    public void onTestFailure(ITestResult result) {
        captureScreenshot(result);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        captureScreenshot(result);
    }

    @Override
    public void onTestStart(ITestResult result) {
       
        test = extentReports.createTest(result.getMethod().getMethodName());
    }

    @Override
    public void onTestSkipped(ITestResult result) { }

    @Override
    public void onTestFailedButWithinSuccessPercentage(ITestResult result) { }

    @Override
    public void onStart(org.testng.ITestContext context) { }

    @Override
    public void onFinish(org.testng.ITestContext context) {
        extentReports.flush(); 
    }

    private void takeScreenshot(String testName) {
        TakesScreenshot ts = (TakesScreenshot) driver;
        File source = ts.getScreenshotAs(OutputType.FILE);
        File destination = new File("./screenshots/" + testName + ".png");

        try {
            FileUtils.copyFile(source, destination);
        } catch (IOException e) {
            e.printStackTrace();
        }

       
        String screenshotPath = destination.getAbsolutePath();
        test.addScreenCaptureFromPath(screenshotPath);
    }

    
    private void captureScreenshot(ITestResult result) {
        
        Object currentTestClass = result.getInstance();

     
        if (currentTestClass instanceof com.testCases.TC002_LoginTest) {
            driver = ((com.testCases.TC002_LoginTest) currentTestClass).driver;
        } else if (currentTestClass instanceof com.testCases.TC003_ContactTest) {
            driver = ((com.testCases.TC003_ContactTest) currentTestClass).driver;
        } else if (currentTestClass instanceof com.testCases.TC004_CartTest) {
            driver = ((com.testCases.TC004_CartTest) currentTestClass).driver;
        } else {
            
            System.out.println("Test class not handled by ScreenshotListener: " + currentTestClass.getClass().getName());
            return;
        }

        
        if (driver != null) {
            takeScreenshot(result.getName());
        }

       
        if (result.getStatus() == ITestResult.SUCCESS) {
            test.log(Status.PASS, "Test Passed");
        } else if (result.getStatus() == ITestResult.FAILURE) {
            test.log(Status.FAIL, "Test Failed");
        } else if (result.getStatus() == ITestResult.SKIP) {
            test.log(Status.SKIP, "Test Skipped");
        }
    }
}
