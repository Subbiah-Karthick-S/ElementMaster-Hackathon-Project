package listeners;

import base.BaseTest;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import utils.ExtentManager;
import utils.ScreenshotUtil;

public class TestListener implements ITestListener {

    private ExtentReports extentReports = ExtentManager.getReportObject();
    private ExtentTest extentTest;

    public void onTestStart(ITestResult result) {
        extentTest = extentReports.createTest(result.getMethod().getMethodName());
    }

    public void onTestSuccess(ITestResult result) {
        extentTest.pass("Test Passed");
    }

    public void onTestFailure(ITestResult result) {
        extentTest.fail(result.getThrowable());

        if (BaseTest.driver != null) {
            String screenshotPath = ScreenshotUtil.captureScreenshot(BaseTest.driver, result.getMethod().getMethodName());
            extentTest.addScreenCaptureFromPath(screenshotPath);
        }
    }

    public void onTestSkipped(ITestResult result) {
        extentTest.skip("Test Skipped");
    }

    public void onFinish(ITestContext context) {
        extentReports.flush();
    }
}
