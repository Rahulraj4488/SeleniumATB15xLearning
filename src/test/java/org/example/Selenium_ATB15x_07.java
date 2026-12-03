package org.example;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Selenium_ATB15x_07 {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();

        //open google by using get command

        driver.get("https://www.google.com/");
        driver.manage().window().maximize();
        System.out.println("Google is opened");

        //use navigate to command for pages
        driver.navigate().to("https://www.github.com/");
        System.out.println("Github website is opened");
        driver.navigate().back();
        System.out.println("Back is done");
        driver.navigate().refresh();
        System.out.println("Refresh is done");
        driver.navigate().forward();
        System.out.println("Forward is done");

    }
}

