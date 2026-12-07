package org.example;

import io.qameta.allure.Description;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Selenium_ATB15x_09 {
    @Description("This test case is to verify the link text functionality on the VWO login page")
    @Test
    public void app_vwo_linkText() throws InterruptedException {

        // Driver Managing

        WebDriver driver = new ChromeDriver();
        driver.get("https://app.wingify.com/#/login");
        driver.manage().window().maximize();

        //Click on the text in html
//        WebElement startFreeTrialFullMatch = driver.findElement(By.linkText("Start a free trial"));
//        startFreeTrialFullMatch.click();

        //click on the text in html with partial match
        WebElement startFreeTrialPartialMatch = driver.findElement(By.partialLinkText("free"));
        startFreeTrialPartialMatch.click();

        //close the browser
        driver.quit();

    }
}
