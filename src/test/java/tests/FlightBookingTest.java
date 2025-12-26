package tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class FlightBookingTest extends BaseTest {

    @Test
    public void bookFlightTest() {

        driver.get("https://blazedemo.com/");

        driver.findElement(By.cssSelector("select[name='fromPort']"))
                .sendKeys("Paris");

        driver.findElement(By.cssSelector("select[name='toPort']"))
                .sendKeys("London");

        driver.findElement(By.xpath("//input[@value='Find Flights']"))
                .click();

        Assert.assertTrue(
                driver.getTitle().contains("BlazeDemo"),
                "Flight search page was not opened"
        );
    }
}
