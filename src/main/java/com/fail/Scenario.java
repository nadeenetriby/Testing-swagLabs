package com.fail;

import com.BaseTest;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

/** Negative cases: logins that must be rejected. */
public class Scenario extends BaseTest {

    @Test
    public void testWrongPassword() {
        login("standard_user", "wrong_password");
        assertError("Username and password do not match");
    }

    @Test
    public void testLockedOutUser() {
        login("locked_out_user", "secret_sauce");
        assertError("this user has been locked out");
    }

    private void assertError(String expected) {
        String message = driver.findElement(By.cssSelector("[data-test='error']")).getText();
        Assert.assertTrue(message.contains(expected), "Unexpected message: " + message);
    }
}
