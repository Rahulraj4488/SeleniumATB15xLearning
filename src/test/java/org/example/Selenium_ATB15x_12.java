package org.example;

import io.qameta.allure.Description;
import io.qameta.allure.Owner;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Selenium_ATB15x_12 {
    @Owner("Rahul Kumar Thakur")
    @Description("This test case is to verify the link text functionality on the OrangeHRM login page")
    @Test

    public void cura_HealthCare_Service() throws  InterruptedException
    {
        //Driver Managing
        WebDriver driver = new ChromeDriver();
        driver.get("https://katalon-demo-cura.herokuapp.com/");
        driver.manage().window().maximize();




    }
}
