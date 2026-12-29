# Swag Labs UI Tests

Automated UI tests for the practice shop [saucedemo.com](https://www.saucedemo.com), covering login, cart and checkout.

**Tools:** Java 21, Selenium, TestNG, Maven

## What is tested

- Full checkout from login to order confirmation
- Adding and removing cart items, and cart navigation
- Rejected logins (wrong password, locked out user)
- Basic checks with `error_user` and `problem_user`

## How to run

1. Install JDK 21 and Google Chrome.
2. Open the project in IntelliJ IDEA and let Maven download the libraries.
3. Right-click a test class (or the `com` package to run all) and choose **Run**.

Selenium finds the Chrome driver automatically.

## Note

This is a practice project.
