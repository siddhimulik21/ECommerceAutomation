package Ecommerce.automation.ECommerceAutomation;

import org.testng.Assert;
import org.testng.annotations.Test;

public class LogoutTest extends BaseTest {

    @Test
    public void logoutTest() {

        LoginPage loginPage =
                new LoginPage(driver);

        loginPage.login(
                "standard_user",
                "secret_sauce"
        );

        HomePage homePage =
                new HomePage(driver);

        homePage.logout();

        Assert.assertTrue(
                driver.getCurrentUrl().contains("saucedemo.com")
        );
    }
}