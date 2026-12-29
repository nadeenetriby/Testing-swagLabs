package com;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;

/** Shared setup and helpers. Every test gets its own fresh browser. */
public class BaseTest {

    protected static final String BASE_URL = System.getProperty("baseUrl", "https://www.saucedemo.com");
    protected static final String BACKPACK = "sauce-labs-backpack";

    protected WebDriver driver;

    @BeforeMethod
    public void openBrowser() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--incognito", "--start-maximized");
        driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get(BASE_URL);
    }

    @AfterMethod(alwaysRun = true)
    public void closeBrowser() {
        if (driver != null) {
            driver.quit();
        }
    }

    protected void click(String id) {
        driver.findElement(By.id(id)).click();
    }

    protected void type(String id, String text) {
        driver.findElement(By.id(id)).sendKeys(text);
    }

    protected void login(String username, String password) {
        type("user-name", username);
        type("password", password);
        click("login-button");
    }

    protected void login(String username) {
        login(username, "secret_sauce");
        assertOnPage("inventory.html");
    }

    protected void addBackpack() {
        click("add-to-cart-" + BACKPACK);
    }

    protected void openCart() {
        driver.findElement(By.className("shopping_cart_link")).click();
        assertOnPage("cart.html");
    }

    protected void goToOverview() {
        click("checkout");
        type("first-name", "Test");
        type("last-name", "User");
        type("postal-code", "11311");
        click("continue");
        assertOnPage("checkout-step-two.html");
    }

    protected int countOf(String className) {
        return driver.findElements(By.className(className)).size();
    }

    protected void assertOnPage(String page) {
        String url = driver.getCurrentUrl();
        Assert.assertTrue(url.contains(page), "Expected " + page + " but was " + url);
    }
}
