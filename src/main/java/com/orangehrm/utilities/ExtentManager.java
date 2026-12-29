
package com.orangehrm.utilities;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class ExtentManager {

    private static ExtentReports extent;


public static ExtentReports getInstance() {

    if (extent == null) {

        try {
            Files.createDirectories(Paths.get("reports"));
        } catch (IOException e) {
            throw new RuntimeException("Unable to create reports folder", e);
        }

        ExtentSparkReporter spark =
                new ExtentSparkReporter("reports/OrangeHRMReport.html");

        extent = new ExtentReports();
        extent.attachReporter(spark);

        extent.setSystemInfo("Project", "OrangeHRM Automation");
        extent.setSystemInfo("Tester", "QA");
        extent.setSystemInfo("Browser", "Chrome");
    }

    return extent;
}

}
