package org.example;

import io.qameta.allure.Description;
import io.qameta.allure.Owner;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Selenium_ATB15x_11 {
    @Owner("Rahul Kumar Thakur")
    @Description("This test case is to verify the link text functionality on the OrangeHRM login page")
    @Test
    public void OrangeHRM() throws InterruptedException {

        // Driver Managing
        WebDriver driver = new ChromeDriver();
        driver.get("https://awesomeqa.com/hr/web/index.php/auth/login ");
        driver.manage().window().maximize();
        Thread.sleep(5000);
        

        //username enter in the text box using xpath locator
        WebElement username_textbox = driver.findElement(By.xpath("//input[@name = \"username\"]"));
        username_textbox .sendKeys("admin");

        //password enter in the text box using xpath locator
        WebElement password_textbox = driver.findElement(By.xpath("//input[@name = \"password\"]"));
        password_textbox.sendKeys("Hacker@4321");

        //button click on the login button using xpath locator
        WebElement login_button = driver.findElement(By.xpath("//button[@type=\"submit\"]"));
        //button[@class="oxd-button oxd-button--medium oxd-button--main orangehrm-login-button"]
        login_button.click();

        //Wait for some time to allow the page to load
        Thread.sleep(5000);

        // Close the browser
        driver.quit();
    }
}
