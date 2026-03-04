package Utilities;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryAnalyzer implements IRetryAnalyzer {

    int counter = 0;
    int maxRetryCount = 2;

    @Override
    public boolean retry(ITestResult result) {

        if (counter < maxRetryCount) {
            counter++;
            System.out.println("Retrying test... Attempt: " + counter);
            return true;
        }
        return false;
    }
}