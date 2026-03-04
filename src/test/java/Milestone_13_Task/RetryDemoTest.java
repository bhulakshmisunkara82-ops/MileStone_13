package Milestone_13_Task;

import org.testng.Assert;
import org.testng.annotations.Test;

import Baseconfiguration.BaseTest;
import Utilities.RetryAnalyzer; 

public class RetryDemoTest extends BaseTest {

    @Test(retryAnalyzer = RetryAnalyzer.class)
    public void flakyTestExample() {

        page.navigate("https://automationexercise.com");

        String title = page.title();

        Assert.assertEquals(title, "Wrong Title");
        
        System.out.println(" RetryDemoTest task pass");
    }
}