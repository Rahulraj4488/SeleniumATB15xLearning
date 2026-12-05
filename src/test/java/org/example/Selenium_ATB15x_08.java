package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Selenium_ATB15x_08 {

    @Test
    public void app_vwo() {
        // Driver Managing

        WebDriver driver = new ChromeDriver();
        driver.get("https://app.wingify.com/#/login");
        driver.manage().window().maximize();

        //Locators
        //Step1 - Find the email input field and enter the email address as admin@admin.com
        WebElement emailInput = driver.findElement(By.id("login-username"));
        emailInput.sendKeys("admin@admin.com");



    }
}
