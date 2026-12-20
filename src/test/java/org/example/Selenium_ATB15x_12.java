package org.example;

import io.qameta.allure.Description;
import io.qameta.allure.Owner;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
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


        //Verification of the title of the page
        String expectedTitle = "CURA Healthcare Service";
        String actualTitle = driver.getTitle();
        if (actualTitle.equals(expectedTitle)) {
            System.out.println("Title verification passed. The title is: " + actualTitle);
        } else {
            System.out.println("Title verification failed. Expected: " + expectedTitle + ", but got: " + actualTitle);
        }

        //Click on make appointment button
        WebElement makeAppointmentButton = driver.findElement(By.id("btn-make-appointment"));
        makeAppointmentButton.click();
        Thread.sleep(5000);

        //Login with valid credentials
        WebElement userNameInput = driver.findElement(By.id("txt-username"));
        userNameInput.sendKeys("John Doe");
        WebElement passwordInput = driver.findElement(By.id("txt-password"));
        passwordInput.sendKeys("ThisIsNotAPassword");
        WebElement loginButton = driver.findElement(By.id("btn-login"));
        loginButton.click();
        Thread.sleep(5000);


        //Facility - Tokyo CURA Healthcare Center
        WebElement medicAid = driver.findElement(By.id("radio_program_medicaid"));
        medicAid.click();
        Thread.sleep(5000);
        WebElement visitDateInput = driver.findElement(By.id("txt_visit_date"));
        visitDateInput.sendKeys("12/25/2026");
        Thread.sleep(5000);
        WebElement commentInput = driver.findElement(By.id("txt_comment"));
        commentInput.sendKeys("This is a test comment.");
        Thread.sleep(5000);
        WebElement bookAppointmentButton = driver.findElement(By.id("btn-book-appointment"));
        bookAppointmentButton.click();
        Thread.sleep(5000);

        // Verify title Page of resulted screen
       String expectedTitle1 = "Appointment Confirmation";
       String actualTitle1 = driver.getTitle();
       if(actualTitle1.equals(expectedTitle1))
        {
            System.out.println("Title verification of appointment booked screen is passed. The title is: " + actualTitle);
        } else {
        System.out.println("Title verification of appointment booked screen is failed. Expected: " + expectedTitle1 + ", but got: " + actualTitle1);
    }


        //quit
//        driver .quit();

    }
}
