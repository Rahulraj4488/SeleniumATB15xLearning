package org.example;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Selenium_ATB15x_03 {
    @Test
    public void  test_selenium_03()
    {
        ChromeDriver driver = new ChromeDriver();
        driver.get("https://www.google.com/");
        driver.manage().window().maximize();
        Assert.assertEquals(driver.getTitle(), "Google");

            System.out.println("rahul --> Expected Title matches actual Title");



    }
}
