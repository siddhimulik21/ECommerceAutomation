package Ecommerce.automation.ECommerceAutomation;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CartPage {

    WebDriver driver;
    WebDriverWait wait;

    By productName =
            By.className("inventory_item_name");

    By quantity =
            By.className("cart_quantity");

    By removeButton =
            By.id("remove-sauce-labs-backpack");

    By checkoutButton =
            By.id("checkout");

    public CartPage(WebDriver driver) {

        this.driver = driver;

        wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(10)
        );
    }

    // TC10 - Get product name
    public String getProductName() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        productName
                )
        ).getText();
    }

    // Get product quantity
    public int getQuantity() {

        return Integer.parseInt(
                wait.until(
                        ExpectedConditions.visibilityOfElementLocated(
                                quantity
                        )
                ).getText()
        );
    }

    // TC13 - Remove product
    public void removeProduct() {

        wait.until(
                ExpectedConditions.elementToBeClickable(
                        removeButton
                )
        ).click();
    }

    // TC14 - Go to checkout
    public void checkout() {

        wait.until(
                ExpectedConditions.elementToBeClickable(
                        checkoutButton
                )
        ).click();
    }
}