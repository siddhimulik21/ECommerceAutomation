package Ecommerce.automation.ECommerceAutomation;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProductPage {

    WebDriver driver;
    WebDriverWait wait;

    By productName =
            By.id("item_4_title_link");

    By productDetails =
            By.className("inventory_details_name");

    By addToCart =
            By.id("add-to-cart");

    public ProductPage(WebDriver driver) {

        this.driver = driver;

        wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(10)
        );
    }

    // TC07 - Select product
    public void selectProduct() {

        wait.until(
                ExpectedConditions.elementToBeClickable(
                        productName
                )
        ).click();
    }

    // TC08 - Get product details
    public String getProductName() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        productDetails
                )
        ).getText();
    }

    // TC09 - Add product to cart
    public void addToCart() {

        wait.until(
                ExpectedConditions.elementToBeClickable(
                        addToCart
                )
        ).click();
    }
}