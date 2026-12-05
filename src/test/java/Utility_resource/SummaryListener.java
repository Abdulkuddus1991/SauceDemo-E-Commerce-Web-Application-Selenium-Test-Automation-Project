package Utility_resource;


import org.testng.ISuite;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;



    public class SummaryListener implements ITestListener {

        public static int pass = 0;
        public static int fail = 0;
        public static int skip = 0;

        @Override
        public void onTestSuccess(ITestResult result) { pass++; }

        @Override
        public void onTestFailure(ITestResult result) { fail++; }

        @Override
        public void onTestSkipped(ITestResult result) { skip++; }

        @Override
        public void onFinish(ITestContext context) {
            System.out.println("Total: " + (pass+fail+skip));
            System.out.println("Passed: " + pass);
            System.out.println("Failed: " + fail);
            System.out.println("Skipped: " + skip);
        }
    }


