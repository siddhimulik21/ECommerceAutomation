package Ecommerce.automation.ECommerceAutomation;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {

    WebDriver driver;
    WebDriverWait wait;

    By backpack =
            By.id("add-to-cart-sauce-labs-backpack");

    By backpackName =
            By.id("item_4_title_link");

    By cartIcon =
            By.className("shopping_cart_link");

    By sortDropdown =
            By.className("product_sort_container");

    By menuButton =
            By.id("react-burger-menu-btn");

    By logoutButton =
            By.id("logout_sidebar_link");

    public HomePage(WebDriver driver) {

        this.driver = driver;

        wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(10)
        );
    }

    // TC05
    public void sortProductsLowToHigh() {

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(sortDropdown)
        );

        Select select = new Select(
                driver.findElement(sortDropdown)
        );

        select.selectByValue("lohi");
    }

    // TC06
    public void sortProductsHighToLow() {

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(sortDropdown)
        );

        Select select = new Select(
                driver.findElement(sortDropdown)
        );

        select.selectByValue("hilo");
    }

    // TC07
    public void selectBackpack() {

        wait.until(
                ExpectedConditions.elementToBeClickable(backpackName)
        ).click();
    }

    // TC09
    public void addBackpackToCart() {

        wait.until(
                ExpectedConditions.elementToBeClickable(backpack)
        ).click();
    }

    public void openCart() {

        wait.until(
                ExpectedConditions.elementToBeClickable(cartIcon)
        ).click();
    }

    // TC15
    public void logout() {

        wait.until(
                ExpectedConditions.elementToBeClickable(menuButton)
        ).click();

        wait.until(
                ExpectedConditions.elementToBeClickable(logoutButton)
        ).click();
    }
}