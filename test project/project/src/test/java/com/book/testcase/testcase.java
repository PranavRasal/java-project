
package com.book.testcase;

import org.testng.Assert;
import org.testng.annotations.*;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.book.pom.homePage;

public class testcase {

    WebDriver driver;
    homePage page;

    @BeforeMethod
    public void launchBrowser() {

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://www.saucedemo.com/");

        page = new homePage(driver);
    }
    public WebDriver getDriver() {
        return driver;
    }
    // TC01: Valid login
    @Test
    public void TC01_validLogin() {

        page.login("standard_user", "secret_sauce");

        Assert.assertEquals(page.getProductsTitle(), "Products");
    }

    // TC02: Invalid login
    @Test
    public void TC02_invalidLogin() {

        page.login("wrong_user", "wrong_password");

        Assert.assertTrue(
            driver.getCurrentUrl().contains("saucedemo.com")
            && driver.getPageSource().contains("Username and password")
        );
    }

    // TC03: Verify products page
    @Test
    public void TC03_verifyProductsPage() {

        page.login("standard_user", "secret_sauce");

        Assert.assertEquals(page.getProductsTitle(), "Products");
    }

    // TC04: Verify product name
    @Test
    public void TC04_verifyProductName() {

        page.login("standard_user", "secret_sauce");

        Assert.assertEquals(
            page.getProductName(),
            "Sauce Labs Backpack"
        );
    }

    // TC05: Add product to cart
    @Test
    public void TC05_addProductToCart() {

        page.login("standard_user", "secret_sauce");

        page.addProduct();
        page.openCart();

        Assert.assertEquals(
            page.getCartProduct(),
            "Sauce Labs Backpack"
        );
    }

    // TC06: Remove product from cart
    @Test
    public void TC06_removeProductFromCart() {

        page.login("standard_user", "secret_sauce");

        page.addProduct();
        page.openCart();
        page.removeProduct();

        Assert.assertTrue(
            driver.findElements(
                org.openqa.selenium.By.className("cart_item")
            ).isEmpty()
        );
    }

    // TC07: Successful checkout
    @Test
    public void TC07_successfulCheckout() {

        page.login("standard_user", "secret_sauce");

        page.addProduct();
        page.openCart();

        page.checkout("Pranav", "Rasal", "401303");

        Assert.assertEquals(
            page.getCompleteMessage(),
            "Thank you for your order!"
        );
    }

    // TC08: Intentional failure - wrong product name
    @Test
    public void TC08_wrongProductName() {

        page.login("standard_user", "secret_sauce");

        String actual = page.getProductName();

        Assert.assertEquals(
            actual,
            "Wrong Product Name",
            "Intentional failure: incorrect expected product name"
        );
    }

    // TC09: Intentional failure - wrong product price
    @Test
    public void TC09_wrongProductPrice() {

        page.login("standard_user", "secret_sauce");

        String actual = page.getProductPrice();

        Assert.assertEquals(
            actual,
            "$99.99",
            "Intentional failure: incorrect expected product price"
        );
    }

    // TC10: Intentional failure - wrong checkout message
    @Test
    public void TC10_wrongCheckoutMessage() {

        page.login("standard_user", "secret_sauce");

        page.addProduct();
        page.openCart();

        page.checkout("Pranav", "Rasal", "401303");

        String actual = page.getCompleteMessage();

        Assert.assertEquals(
            actual,
            "Order Failed",
            "Intentional failure: incorrect expected checkout message"
        );
    }

    @AfterMethod(alwaysRun = true)
    public void closeBrowser() {

        if(driver != null) {
            driver.quit();
        }
    }
}
