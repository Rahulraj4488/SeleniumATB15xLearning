package org.example;

import io.qameta.allure.Description;
import io.qameta.allure.Owner;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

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

        // Verify the comment on the appointment confirmation page
        WebElement comment = driver.findElement(By.id("comment"));
        String actualComment = comment.getText();
        String expectedComment = "This is a test comment.";
        if (actualComment.equals(expectedComment)) {
            System.out.println("Booking page validation passed: " + actualComment);
        } else {
            System.out.println("Booking page verification failed. Expected: " + expectedComment + ", but got: " + actualComment);
        }
        assertEquals(actualComment, expectedComment);

        //quit
//        driver .quit();

    }
}
