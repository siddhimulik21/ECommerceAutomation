package Ecommerce.automation.ECommerceAutomation;

import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    // TC01
    @Test
    public void validLoginTest() {

        LoginPage loginPage =
                new LoginPage(driver);

        loginPage.login(
                "standard_user",
                "secret_sauce"
        );

        Assert.assertTrue(
                driver.getCurrentUrl().contains("inventory")
        );
    }

    // TC02
    @Test
    public void invalidLoginTest() {

        LoginPage loginPage =
                new LoginPage(driver);

        loginPage.login(
                "wrong_user",
                "wrong_password"
        );

        String error =
                loginPage.getErrorMessage();

        Assert.assertTrue(
                error.contains("Username and password do not match")
        );
    }

    // TC03
    @Test
    public void blankUsernameTest() {

        LoginPage loginPage =
                new LoginPage(driver);

        loginPage.enterPassword("secret_sauce");
        loginPage.clickLogin();

        String error =
                loginPage.getErrorMessage();

        Assert.assertTrue(
                error.contains("Username is required")
        );
    }

    // TC04
    @Test
    public void blankPasswordTest() {

        LoginPage loginPage =
                new LoginPage(driver);

        loginPage.enterUsername("standard_user");
        loginPage.clickLogin();

        String error =
                loginPage.getErrorMessage();

        Assert.assertTrue(
                error.contains("Password is required")
        );
    }
}