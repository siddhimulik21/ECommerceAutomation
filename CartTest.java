package Ecommerce.automation.ECommerceAutomation;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CartTest extends BaseTest {

    // TC10 - Verify cart product
    @Test
    public void verifyCartProductTest() {

        LoginPage loginPage =
                new LoginPage(driver);

        loginPage.login(
                "standard_user",
                "secret_sauce"
        );

        HomePage homePage =
                new HomePage(driver);

        homePage.addBackpackToCart();

        homePage.openCart();

        CartPage cartPage =
                new CartPage(driver);

        Assert.assertEquals(
                cartPage.getProductName(),
                "Sauce Labs Backpack"
        );
    }


    // TC13 - Remove product
    @Test
    public void removeProductTest() {

        LoginPage loginPage =
                new LoginPage(driver);

        loginPage.login(
                "standard_user",
                "secret_sauce"
        );

        HomePage homePage =
                new HomePage(driver);

        homePage.addBackpackToCart();

        homePage.openCart();

        CartPage cartPage =
                new CartPage(driver);

        cartPage.removeProduct();

        Assert.assertTrue(
                driver.findElements(
                        By.className("inventory_item_name")
                ).isEmpty()
        );
    }


    // TC14 - Verify cart total
    @Test
    public void verifyCartTotalTest() {

        LoginPage loginPage =
                new LoginPage(driver);

        loginPage.login(
                "standard_user",
                "secret_sauce"
        );

        HomePage homePage =
                new HomePage(driver);

        homePage.addBackpackToCart();

        homePage.openCart();

        CartPage cartPage =
                new CartPage(driver);

        cartPage.checkout();

        // IMPORTANT:
        // Your class is ChechkoutPage, not CheckoutPage
        ChechkoutPage checkoutPage =
                new ChechkoutPage(driver);

        checkoutPage.enterCustomerDetails();

        String total =
                checkoutPage.getTotal();

        Assert.assertTrue(
                total.contains("Total:")
        );
    }
}