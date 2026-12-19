
package com.book.pom;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class homePage {

    WebDriver driver;
    WebDriverWait wait;

    public homePage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    By username = By.id("user-name");
    By password = By.id("password");
    By loginButton = By.id("login-button");

    By productsTitle = By.cssSelector("[data-test='title']");
    By inventoryItems = By.cssSelector("[data-test='inventory-item']");
    By productNames = By.cssSelector("[data-test='inventory-item-name']");
    By productPrices = By.cssSelector("[data-test='inventory-item-price']");

    By cartIcon = By.cssSelector("[data-test='shopping-cart-link']");
    By cartItems = By.cssSelector("[data-test='inventory-item-name']");

    By checkoutButton = By.cssSelector("[data-test='checkout']");
    By firstName = By.cssSelector("[data-test='firstName']");
    By lastName = By.cssSelector("[data-test='lastName']");
    By postalCode = By.cssSelector("[data-test='postalCode']");
    By continueButton = By.cssSelector("[data-test='continue']");
    By finishButton = By.cssSelector("[data-test='finish']");
    By completeMessage = By.cssSelector("[data-test='complete-header']");

    private WebElement findProductCard(String nameToFind) {
        List<WebElement> cards = wait.until(
            ExpectedConditions.visibilityOfAllElementsLocatedBy(inventoryItems)
        );
        for (WebElement card : cards) {
            String name = card.findElement(productNames).getText().trim();
            if (name.equalsIgnoreCase(nameToFind)) {
                return card;
            }
        }
        throw new IllegalArgumentException("Product not found: " + nameToFind);
    }

    // Login
    public void login(String user, String pass) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(username))
                .sendKeys(user);

        driver.findElement(password).sendKeys(pass);
        driver.findElement(loginButton).click();
    }

    // Get page title
    public String getProductsTitle() {
        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(productsTitle)
        ).getText();
    }

    // Get product name
    public String getProductName() {
        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(productNames)
        ).getText();
    }

    // Get product price
    public String getProductPrice() {
        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(productPrices)
        ).getText();
    }

    // Add product
    public void addProduct() {
        WebElement card = findProductCard("Sauce Labs Backpack");
        wait.until(ExpectedConditions.elementToBeClickable(
            card.findElement(By.tagName("button"))
        )).click();
    }

    // Remove product
    public void removeProduct() {
        wait.until(ExpectedConditions.urlContains("cart.html"));
        wait.until(ExpectedConditions.textToBe(productsTitle, "Your Cart"));
        WebElement card = findProductCard("Sauce Labs Backpack");
        wait.until(ExpectedConditions.elementToBeClickable(
            card.findElement(By.tagName("button"))
        )).click();
        wait.until(d -> d.findElements(cartItems).stream()
            .noneMatch(e -> e.getText().trim().equalsIgnoreCase("Sauce Labs Backpack")));
    }

    // Open cart
    public void openCart() {
        wait.until(ExpectedConditions.elementToBeClickable(cartIcon)).click();
    }

    // Get cart product
    public String getCartProduct() {
        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(cartItems)
        ).getText();
    }

    // Checkout
    public void checkout(String first, String last, String zip) {

        wait.until(ExpectedConditions.elementToBeClickable(checkoutButton)).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(firstName)).sendKeys(first);
        driver.findElement(lastName).sendKeys(last);
        driver.findElement(postalCode).sendKeys(zip);

        wait.until(ExpectedConditions.elementToBeClickable(continueButton)).click();
        wait.until(ExpectedConditions.elementToBeClickable(finishButton)).click();
    }

    // Get checkout completion message
    public String getCompleteMessage() {
        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(completeMessage)
        ).getText();
    }
}
