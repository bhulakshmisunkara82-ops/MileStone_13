package Milestone_13_Task;

import org.testng.Assert;
import org.testng.annotations.Test;
import Baseconfiguration.BaseTest;

public class CITests extends BaseTest {

    @Test
    public void verifyHomePageTitle() {

        page.navigate("https://automationexercise.com");

        String title = page.title();

        System.out.println("Title: " + title);

        Assert.assertTrue(title.contains("Automation"),"CI Test Failed: Title mismatch");
        
        System.out.println("CITests task pass");
    }
}