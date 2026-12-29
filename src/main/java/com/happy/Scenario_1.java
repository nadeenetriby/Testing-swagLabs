package com.happy;

import com.BaseTest;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Scenario_1 extends BaseTest {

    @Test
    public void testFullCheckoutFlow() {
        login("standard_user");
        addBackpack();
        openCart();
        goToOverview();
        click("finish");

        String header = driver.findElement(By.className("complete-header")).getText();
        Assert.assertEquals(header, "Thank you for your order!");
    }
}
