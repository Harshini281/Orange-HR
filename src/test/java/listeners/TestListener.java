package listeners;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import utils.ExtentManager;

public class TestListener implements ITestListener {
    ExtentReports reports = ExtentManager.getReport();
    ExtentTest test;
    @Override
    public void onTestStart(ITestResult result) {

        test = reports.createTest(
                result.getName()
        );
    }

    @Override
    public void onTestSuccess(ITestResult result) {

        test.pass("Test Passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {

        test.fail("Test Failed");
    }

    @Override
    public void onFinish(ITestContext context) {

        reports.flush();
    }
}