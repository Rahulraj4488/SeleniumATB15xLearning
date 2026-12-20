package org.example;

import io.qameta.allure.Description;
import io.qameta.allure.Owner;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

//TTA BankApplication
public class Selenium_ATB15x_13 {
    @Owner("Rahul Kumar Thakur")
    @Description("This test case is to verify The TTA Bank application login page")
    @Test

    public void TTA_BankApplication() throws InterruptedException{

        //Managing the driver
        WebDriver driver = new ChromeDriver();
        driver.get("https://app.thetestingacademy.com/playwright/tta-bank/");
        driver.manage().window().maximize();

        //Login page
    WebElement userName = driver.findElement(By.id("loginEmail"));
    userName.sendKeys("priya.tester@ttabank.in");
    WebElement password = driver.findElement(By.id("loginPassword"));
    password.sendKeys("Test@1234");
    WebElement loginButton = driver.findElement(By.id("loginSubmit"));
    loginButton.click();
    Thread.sleep(5000);

//Mooney transfer page
        WebElement sendMoneyButton = driver.findElement(By.xpath("//a[contains(text(),\"Send money\")]"));
        sendMoneyButton.click();

    }
}
