package org.example;

import io.qameta.allure.Description;
import io.qameta.allure.Owner;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Selenium_ATB15x_11 {
    @Owner("Rahul Kumar Thakur")
    @Description("This test case is to verify the link text functionality on the VWO login page")
    @Test
    public void OrangeHRM() {

        // Driver Managing
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.orangehrm.com/");
        driver.manage().window().maximize();
    }
}
