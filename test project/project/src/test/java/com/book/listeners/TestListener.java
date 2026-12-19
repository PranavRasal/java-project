
package com.book.listeners;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.ISuite;
import org.testng.ISuiteListener;

import com.book.testcase.testcase;

public class TestListener implements ITestListener, ISuiteListener {

    FileWriter bugReport;

    @Override
    public void onStart(ISuite suite) {

        try {
            new File("screenshots").mkdirs();
            new File("bug-reports").mkdirs();

            bugReport = new FileWriter(
                "bug-reports/BugReport.csv"
            );

            bugReport.write(
                "Test Name,Status,Reason\n"
            );

        } catch(IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void onTestSuccess(ITestResult result) {

        System.out.println(
            "PASS: " + result.getName()
        );

        writeReport(result, "PASS", "");
    }

    @Override
    public void onTestFailure(ITestResult result) {

        System.out.println(
            "FAIL: " + result.getName()
        );

        System.out.println(
            "Reason: " + result.getThrowable().getMessage()
        );

        Object testObject = result.getInstance();

        if(testObject instanceof testcase) {

            WebDriver driver =
                ((testcase)testObject).getDriver();

            if(driver != null) {

                try {
                    File source = ((TakesScreenshot)driver)
                        .getScreenshotAs(OutputType.FILE);

                    File destination = new File(
                        "screenshots/" + result.getName() + ".png"
                    );

                    Files.copy(
                        source.toPath(),
                        destination.toPath(),
                        StandardCopyOption.REPLACE_EXISTING
                    );

                } catch(Exception e) {
                    e.printStackTrace();
                }
            }
        }

        writeReport(
            result,
            "FAIL",
            result.getThrowable().getMessage()
        );
    }

    @Override
    public void onTestSkipped(ITestResult result) {

        System.out.println(
            "SKIPPED: " + result.getName()
        );

        writeReport(result, "SKIPPED", "");
    }

    private void writeReport(
        ITestResult result,
        String status,
        String reason
    ) {

        if(bugReport != null) {
            try {
                String safeReason = reason == null
                    ? ""
                    : reason.replace(",", " ")
                            .replace("\n", " ");

                bugReport.write(
                    result.getName() + "," +
                    status + "," +
                    safeReason + "\n"
                );

                bugReport.flush();

            } catch(IOException e) {
                e.printStackTrace();
            }
        }
    }

    @Override
    public void onFinish(ISuite suite) {

        try {
            if(bugReport != null) {
                bugReport.close();
            }

        } catch(IOException e) {
            e.printStackTrace();
        }

        System.out.println("\n========== TEST SUMMARY ==========");
        System.out.println("Total tests: " +
            (suite.getAllInvokedMethods().size()));
        System.out.println("Check bug-reports/BugReport.csv");
        System.out.println("Check screenshots/ folder");
        System.out.println("==================================");
    }
}
