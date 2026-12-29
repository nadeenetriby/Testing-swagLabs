package com.demo.screens;

import com.BaseTest;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Login_Scenario extends BaseTest {

    @Test
    public void testLogin() {
        login("standard_user");
        Assert.assertEquals(countOf("inventory_item"), 6);
    }

    @Test
    public void testAddAndRemoveItem() {
        login("standard_user");
        addBackpack();
        Assert.assertEquals(countOf("shopping_cart_badge"), 1);
        click("remove-" + BACKPACK);
        Assert.assertEquals(countOf("shopping_cart_badge"), 0);
    }

    @Test
    public void testClickProductImage() {
        login("standard_user");
        driver.findElement(By.cssSelector("img.inventory_item_img")).click();
        assertOnPage("inventory-item.html");
    }
}
