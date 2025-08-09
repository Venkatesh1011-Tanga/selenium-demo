package com.example.tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GoogleTest {
    @Test
    public void verifyGoogleTitle() {
        System.setProperty("webdriver.chrome.driver", "chromedriver"); // Adjust path if needed
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.google.com");
        Assert.assertEquals(driver.getTitle(), "Google");
        driver.quit();
    }
}
