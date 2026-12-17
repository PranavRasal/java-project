package com.book.testcase;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.book.pom.homePage;

public class testcase {

    WebDriver driver;

    @BeforeEach
    public void launchChromeBrowser() {
        driver = new ChromeDriver();
        driver.get("https://www.makemytrip.com/");
        driver.manage().window().maximize();
    }

    @Test
    public void searchTicket() throws InterruptedException {

        homePage ticket = new homePage(driver);

        ticket.clickOnRoundTrip();
        ticket.enterCity("Pune, India");
        ticket.destCity("Mumbai, India");
        ticket.depDate();
        ticket.returnDate();
        ticket.search();
    }

    @AfterEach
    public void closeBrowser() {
        if (driver != null) {
            driver.quit();
        }
    }
}