package utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {

    private static ExtentReports extentReports;

    public static ExtentReports getReportObject() {
        if (extentReports == null) {
            String reportPath = System.getProperty("user.dir") + "/reports/ElementMasterReport.html";
            ExtentSparkReporter reporter = new ExtentSparkReporter(reportPath);
            reporter.config().setReportName("ElementMaster Automation Report");
            reporter.config().setDocumentTitle("ElementMaster Test Results");

            extentReports = new ExtentReports();
            extentReports.attachReporter(reporter);
            extentReports.setSystemInfo("Project", "ElementMaster Automation Framework");
            extentReports.setSystemInfo("Tester", "Hackathon Team");
        }
        return extentReports;
    }
}
