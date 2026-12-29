package com.demo.screens;

import com.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Cart_Remove extends BaseTest {

    @Test
    public void checkRemoveButton() {
        login("standard_user");
        addBackpack();
        openCart();
        click("remove-" + BACKPACK);
        Assert.assertEquals(countOf("cart_item"), 0);
    }
}
