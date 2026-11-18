package org.example;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;

//We can change driver in between as well.
public class Selenium_ATB15x_06 {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver = new FirefoxDriver();

        driver.get("https://www.google.com/");
        driver.manage().window().maximize();
        Assert.assertEquals(driver.getTitle(), "Google");
    }
}
