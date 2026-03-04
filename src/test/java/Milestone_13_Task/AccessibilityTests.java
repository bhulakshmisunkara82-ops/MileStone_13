package Milestone_13_Task;

import org.testng.Assert;
import org.testng.annotations.Test;
import Baseconfiguration.BaseTest;

public class AccessibilityTests extends BaseTest {

    @Test
    public void checkImagesHaveAltText() {

        page.navigate("https://automationexercise.com");

        int imagesWithoutAlt = page.locator("img:not([alt])").count();

        System.out.println("Images without alt: " + imagesWithoutAlt);

        Assert.assertTrue(imagesWithoutAlt == 0,"Accessibility Issue: Images missing alt attribute");
        
        System.out.println("AccessibilityTests task pass");
    }
}