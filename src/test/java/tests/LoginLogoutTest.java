package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class LoginLogoutTest extends BaseTest {

    @Test
    public void loginAndLogoutTest() {

        driver.get("https://www.saucedemo.com/");

        driver.findElement(By.id("user-name"))
                .sendKeys("standard_user");

        driver.findElement(By.id("password"))
                .sendKeys("secret_sauce");

        driver.findElement(By.id("login-button"))
                .click();

        Assert.assertTrue(
                driver.getCurrentUrl().contains("inventory"),
                "Login failed!"
        );

        driver.findElement(By.id("react-burger-menu-btn")).click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[text()='Logout']")
        )).click();

        wait.until(ExpectedConditions.urlContains("saucedemo.com"));

        Assert.assertTrue(
                driver.getCurrentUrl().contains("saucedemo.com"),
                "Logout failed!"
        );
    }
}
