package com.demo.screens;

import com.BaseTest;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

/** Checks with the shop's special test accounts. */
public class Login_Fail extends BaseTest {

    @Test
    public void testErrorUserAddToCart() {
        login("error_user");
        addBackpack();
        Assert.assertTrue(driver.findElement(By.id("remove-" + BACKPACK)).isDisplayed());
    }

    @Test
    public void testProblemUserLogoDoesNotNavigate() {
        login("problem_user");
        driver.findElement(By.className("app_logo")).click();
        assertOnPage("inventory.html");
    }

    @Test
    public void testAddToCartAndViewCart() {
        login("standard_user");
        addBackpack();
        openCart();
        Assert.assertEquals(countOf("cart_item"), 1);
    }
}
