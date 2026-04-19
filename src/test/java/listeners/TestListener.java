package listeners;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import extent_report.ExtentFactory;
import extent_report.ExtentManager;
import org.testng.*;

import java.util.Arrays;

public class TestListener implements ITestListener {

    static ExtentReports report;

    @Override
    public void onStart(ITestContext context) {
        if(report == null){
            try {
                report = ExtentManager.setupExtentReport();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override
    public void onTestStart(ITestResult result) {

        ExtentTest extentTest = report.createTest(result.getMethod().getMethodName());
        ExtentFactory.getInstance().setExtent(extentTest);

        // Log dataset
        Object[] params = result.getParameters();
        if (params != null && params.length > 0) {
            ExtentFactory.getInstance().getExtent().info("Test Data: " + Arrays.toString(params));
        }
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        ExtentFactory.getInstance().getExtent().log(Status.PASS, "Test case: "+ result.getMethod().getMethodName()+" is passed");
        ExtentFactory.getInstance().removeExtentObject();
    }

    @Override
    public void onTestFailure(ITestResult result) {
        ExtentFactory.getInstance().getExtent().log(Status.FAIL, "Test case: "+ result.getMethod().getMethodName()+" is failed");
        ExtentFactory.getInstance().getExtent().log(Status.FAIL, result.getThrowable());
    }

    public void onTestSkipped(ITestResult result) {
        ExtentFactory.getInstance().getExtent().log(Status.SKIP, "Test case: "+ result.getMethod().getMethodName()+" is skipped");
        ExtentFactory.getInstance().removeExtentObject();
    }

    public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
    }

    public void onFinish(ITestContext context) {
        //only flush once, at end of suite
        if(report != null){
            report.flush();
        }
    }
}
