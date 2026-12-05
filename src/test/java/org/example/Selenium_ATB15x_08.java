package org.example;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Selenium_ATB15x_08 {

    @Test
    public void app_vwo() {
        // Driver Managing

        WebDriver driver = new ChromeDriver();
        driver.get("https://vwo.com/");
        driver.manage().window().maximize();

        //Locators


    }
}
