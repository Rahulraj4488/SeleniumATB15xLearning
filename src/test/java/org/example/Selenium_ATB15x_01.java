package org.example;

import org.openqa.selenium.chrome.ChromeDriver;

public class Selenium_ATB15x_01 {
    public static void main(String args[]) {
        ChromeDriver driver = new ChromeDriver();
        driver.get("https://app.vwo.com");
        driver.manage().window().maximize();
        System.out.println("Browser opened");
    }
}

