package Utils;
import org.testng.ITestListener;
import org.testng.ITestResult;


public class Listeners implements ITestListener {

    @Override
    public void onTestStart(ITestResult result) {
        System.out.println("test started");
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        System.out.println("test has passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        System.out.println("test has failed");
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        System.out.println("test was skipped");
    }

}
