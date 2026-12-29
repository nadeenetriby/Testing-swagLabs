package com.demo.screens;

import com.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Overview_Checkout extends BaseTest {

    @Test
    public void checkFinishButtonIsClickable() {
        assertClickable("finish");
    }

    @Test
    public void checkCancelButtonIsClickable() {
        assertClickable("cancel");
    }

    private void assertClickable(String id) {
        login("standard_user");
        addBackpack();
        openCart();
        goToOverview();
        WebElement button = driver.findElement(By.id(id));
        Assert.assertTrue(button.isDisplayed() && button.isEnabled(), id + " is not clickable");
    }
}
