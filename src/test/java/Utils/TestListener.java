package Utils;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.ISuite;
import org.testng.ISuiteListener;

import java.util.ArrayList;
import java.util.List;

public class TestListener implements ITestListener, ISuiteListener {

    private static List<String> passedTests = new ArrayList<>();
    private static List<String> failedTests = new ArrayList<>();
    private static List<String> skippedTests = new ArrayList<>();

    @Override
    public void onTestSuccess(ITestResult result) {
        String fullTestName = result.getMethod().getTestClass().getName() + "." + result.getMethod().getMethodName();
        passedTests.add(" " + fullTestName);
    }

    @Override
    public void onTestFailure(ITestResult result) {
        String fullTestName = result.getMethod().getTestClass().getName() + "." + result.getMethod().getMethodName();
        failedTests.add(" " + fullTestName);
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        String fullTestName = result.getMethod().getTestClass().getName() + "." + result.getMethod().getMethodName();
        skippedTests.add(" " + fullTestName);
    }

   
    @Override
    public void onStart(ISuite suite) {
        passedTests.clear();
        failedTests.clear();
        skippedTests.clear();
    }

    
    @Override
    public void onFinish(ISuite suite) {
        int passed = passedTests.size();
        int failed = failedTests.size();
        int skipped = skippedTests.size();
        int total = passed + failed + skipped;

        SendEmailReport.sendDetailedSummary(total, passed, failed, skipped,
                passedTests, failedTests, skippedTests);
    }

    // ITestListener ke unused methods
    @Override public void onFinish(ITestContext context) {}
    @Override public void onStart(ITestContext context) {}
    @Override public void onTestStart(ITestResult result) {}
}
