package com.book.pom;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class homePage {

	WebDriver driver;
	
	public homePage(WebDriver driver) {
		this.driver=driver ;
	}
	By roundTrip = By.cssSelector("li[data-cy='roundTrip']");
	By sourceCity = By.id("fromCity") ;
	By sourceSearch = By.xpath("//input[@aria-controls='react-autowhatever-1']");
	By toCity = By.id("toCity") ;
	By toSearch = By.xpath("//input[@aria-controls='react-autowhatever-1']");
	By searchbutton = By.xpath("//button[@class='primaryBtn font24 latoBold widgetSearchBtn ']");
	
	// action method 
	
	public void clickOnRoundTrip() {

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

	    WebElement element = wait.until(
	        ExpectedConditions.elementToBeClickable(roundTrip)
	    );

	    element.click();
	}
	
	public void enterCity(String fromCity) throws InterruptedException {
		driver.findElement(sourceCity).click(); ;
		Thread.sleep(2000);
		driver.findElement(sourceSearch).sendKeys(fromCity);
		Thread.sleep(2000);
		driver.findElement(By.xpath("//span[text()='"+fromCity+"']")).click();
	}
	
	public void destCity(String togoCity) throws InterruptedException {
		    driver.findElement(toCity).click();

		    Thread.sleep(2000);

		    driver.findElement(toSearch).sendKeys(togoCity);

		    Thread.sleep(2000);

		    driver.findElement(By.xpath("//span[text()='"+togoCity+"']")).click();
	}
	
	public void depDate() {
		JavascriptExecutor js = (JavascriptExecutor) driver ;
		js.executeScript("window.scrollBy(500 , 600)","") ;
		driver.findElement(By.xpath("//div[@aria-label='Sun Jan 17 2027']")).click();
	}
	
	public void returnDate() {
		
		driver.findElement(By.xpath("//div[@aria-label='Sat Jan 30 2027']")).click();
	}
	
	public void search() {
		driver.findElement(searchbutton).click() ;
	}
	
	
	
	
	
}
