package com.happy;

import com.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Scenario_2 extends BaseTest {

    @Test
    public void loginAndGoToCart() {
        login("standard_user");
        addBackpack();
        openCart();
        Assert.assertEquals(countOf("cart_item"), 1);
    }

    @Test
    public void checkContinueShoppingButton() {
        login("standard_user");
        openCart();
        click("continue-shopping");
        assertOnPage("inventory.html");
    }
}
