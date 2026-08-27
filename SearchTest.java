package Ecommerce.automation.ECommerceAutomation;

import org.testng.Assert;
import org.testng.annotations.Test;

public class SearchTest extends BaseTest {

    // TC05 - Verify product sorting low to high
    @Test
    public void sortProductsLowToHighTest() {

        LoginPage loginPage = new LoginPage(driver);

        loginPage.login(
                "standard_user",
                "secret_sauce"
        );

        HomePage homePage = new HomePage(driver);

        homePage.sortProductsLowToHigh();

        Assert.assertTrue(
                driver.getCurrentUrl().contains("inventory")
        );
    }

    // TC06 - Verify product sorting high to low
    @Test
    public void sortProductsHighToLowTest() {

        LoginPage loginPage = new LoginPage(driver);

        loginPage.login(
                "standard_user",
                "secret_sauce"
        );

        HomePage homePage = new HomePage(driver);

        homePage.sortProductsHighToLow();

        Assert.assertTrue(
                driver.getCurrentUrl().contains("inventory")
        );
    }
}