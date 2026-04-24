package listeners;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import reports.ExtentLogger;
import reports.ExtentManager;
import utilities.ScreenShortUtil;

public class TestListener implements ITestListener
{
    private static ExtentReports extent= ExtentManager.get();
    static ThreadLocal<ExtentTest> test=new ThreadLocal<>();

    @Override
    public void onTestStart(ITestResult result)
    {
      ExtentTest extentTest=extent.createTest(result.getMethod().getMethodName());
      test.set(extentTest);
        ExtentLogger.setTest(extentTest);
    }
    @Override
     public void onTestSuccess(ITestResult result)
    {
        test.get().pass("Test Pass");
        ExtentLogger.pass("Text Execution Completed");
    }
    @Override
    public void onTestFailure(ITestResult result)
    {
        test.get().fail(result.getThrowable());
        ExtentLogger.fail("Text Execution Fail:"+result.getThrowable());
        String screenshotPath= ScreenShortUtil.captureScreenshot(result.getMethod().getMethodName());
       test.get().addScreenCaptureFromPath(screenshotPath);
    }
    @Override
     public void onFinish(ITestContext context)
    {
        extent.flush();
    }

}
