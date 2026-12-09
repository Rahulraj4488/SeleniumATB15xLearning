package org.example;

import io.qameta.allure.Description;
import io.qameta.allure.Owner;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public class Selenium_ATB15x_10 {

    @Owner("Rahul Kumar Thakur")
    @Description("This test case is to verify the link text functionality on the VWO login page")
    @Test
    public void trial_account() throws InterruptedException {

        // Driver Managing

        WebDriver driver = new ChromeDriver();
//        driver.get("https://app.wingify.com/#/login");
        driver.get("https://wingify.com/free-trial/?utm_medium=website&utm_source=login-page&utm_campaign=mof_eg_loginpage");
        driver.manage().window().maximize();

        //click on the text in html with partial match
//        WebElement startFreeTrialPartialMatch = driver.findElement(By.partialLinkText("free"));
//        startFreeTrialPartialMatch.click();
//        Thread.sleep(10000);

        //1st validation - verify the url contains free-trial
//       Assert. assertEquals(driver.getCurrentUrl().contains("free-trial"), true);
        Assert.assertTrue(driver.getCurrentUrl().contains("free-trial"));
        Thread.sleep(10000);

        //enter email in testBox
        WebElement textBox = driver.findElement(By.id("free-trial-step1-email"));
        textBox.sendKeys("admin@admin.com");
        Thread.sleep(10000);
//1st checkBox
        WebElement checkBox1 = driver.findElement(By.id("free-trial-step1-gdpr-consent-checkboxcu-marketing-consent-checkbox"));
        checkBox1.click();
        Thread.sleep(10000);

        //2nd checkBox
        WebElement checkBox2 = driver.findElement(By.id("free-trial-step1-gdpr-consent-checkboxcu-gdpr-consent-checkbox"));
        checkBox2.click();
        Thread.sleep(10000);

        //click on the create a free trial  button
        WebElement createFreeTrialButton = driver.findElement(By.tagName("button"));
        createFreeTrialButton.click();
        Thread.sleep(10000);

        //error message validation
        WebElement error_message = driver.findElement(By.className("invalid-reason"));
        assertEquals(error_message.getText(), "admin.com doesn't look like a business domain. Please use your business email.");

        driver.quit();

    }
}
