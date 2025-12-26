package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class SearchTest extends BaseTest {

    @Test
    public void searchOnWikipedia() {

        driver.get("https://www.wikipedia.org");

        driver.findElement(By.cssSelector("#searchInput"))
                .sendKeys("Selenium");

        driver.findElement(By.xpath("//button[@type='submit']")).click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

        wait.until(ExpectedConditions.titleContains("Selenium"));

        Assert.assertTrue(
                driver.getTitle().contains("Selenium"),
                "Search result page was not opened"
        );
    }
}
