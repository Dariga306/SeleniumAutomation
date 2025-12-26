package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

public class OpenSiteTest extends BaseTest {

    @Test
    public void openGoogle() {
        driver.get("https://www.google.com");

        Assert.assertTrue(
                driver.getTitle().contains("Google"),
                "Google page was not opened"
        );
    }
}
