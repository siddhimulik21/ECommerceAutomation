package Ecommerce.automation.ECommerceAutomation;

import org.testng.Assert;
import org.testng.annotations.Test;

public class ProductTest extends BaseTest {

    // TC07 - Select product
    @Test
    public void selectProductTest() {

        LoginPage loginPage =
                new LoginPage(driver);

        loginPage.login(
                "standard_user",
                "secret_sauce"
        );

        HomePage homePage =
                new HomePage(driver);

        homePage.selectBackpack();

        ProductPage productPage =
                new ProductPage(driver);

        Assert.assertTrue(
                driver.getCurrentUrl().contains("inventory-item")
        );
    }


    // TC08 - Verify product details
    @Test
    public void verifyProductDetailsTest() {

        LoginPage loginPage =
                new LoginPage(driver);

        loginPage.login(
                "standard_user",
                "secret_sauce"
        );

        HomePage homePage =
                new HomePage(driver);

        homePage.selectBackpack();

        ProductPage productPage =
                new ProductPage(driver);

        Assert.assertEquals(
                productPage.getProductName(),
                "Sauce Labs Backpack"
        );
    }


    // TC09 - Add product to cart
    @Test
    public void addProductToCartTest() {

        LoginPage loginPage =
                new LoginPage(driver);

        loginPage.login(
                "standard_user",
                "secret_sauce"
        );

        HomePage homePage =
                new HomePage(driver);

        homePage.selectBackpack();

        ProductPage productPage =
                new ProductPage(driver);

        productPage.addToCart();

        Assert.assertTrue(
                driver.getPageSource().contains("Remove")
        );
    }
}