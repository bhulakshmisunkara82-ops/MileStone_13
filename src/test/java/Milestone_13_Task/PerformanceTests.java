package Milestone_13_Task;

import org.testng.Assert;
import org.testng.annotations.Test;
import Baseconfiguration.BaseTest;

public class PerformanceTests extends BaseTest {

    @Test
    public void checkPageLoadTime() {

        long start = System.currentTimeMillis();

        page.navigate("https://automationexercise.com");

        long end = System.currentTimeMillis();

        long loadTime = end - start;

        System.out.println("Page Load Time: " + loadTime + " ms");

        Assert.assertTrue(loadTime < 5000,"Performance Issue: Page load too slow!");
        
        System.out.println("PerformanceTests task pass");
    }
}