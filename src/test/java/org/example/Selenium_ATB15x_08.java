package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.Assert.*;
import org.testng.annotations.Test;

import java.time.Duration;

import static org.testng.Assert.assertEquals;

public class Selenium_ATB15x_08 {

    @Test
    public void app_vwo() throws InterruptedException {
        // Driver Managing

        WebDriver driver = new ChromeDriver();
        driver.get("https://app.wingify.com/#/login");
        driver.manage().window().maximize();

        //Locators
        //Step1 - Find the email input field and enter the email address as admin@admin.com
        WebElement emailInput = driver.findElement(By.id("login-username"));
        emailInput.sendKeys("admin@admin.com");

        //Step2 - Find the password input field and enter the password as admin
        WebElement passwordInput = driver.findElement(By.id("login-password"));
        passwordInput.sendKeys("admin");

        //Step3 - Find the login button and click on it
        WebElement loginButton = driver.findElement(By.id("js-login-btn"));
        loginButton.click();

        //Wait for some time to allow the error message to appear
        Thread.sleep(10000);

        //Step 4 - Verification of wrong password entered message

        WebElement errorMessage = driver.findElement((By.className("notification-box-description")));
        System.out.println("Error message displayed: " + errorMessage.getText());

//        By errorMessageLocator = By.className("notification-box-description");
//        String expectedErrorMessage = "Your email, password, IP address or location did not match";
//        new WebDriverWait(driver, Duration.ofSeconds(10))
//                .until(ExpectedConditions.textToBePresentInElementLocated(
//                        errorMessageLocator, expectedErrorMessage));

        //String actualErrorMessage = errorMessage.getText();
        assertEquals(errorMessage.getText(), "Your email, password, IP address or location did not match");


        //Step5 -- Quit the browser
        driver.quit();
            }
}
