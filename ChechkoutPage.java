package Ecommerce.automation.ECommerceAutomation;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ChechkoutPage {

    WebDriver driver;
    WebDriverWait wait;

    By firstName =
            By.id("first-name");

    By lastName =
            By.id("last-name");

    By postalCode =
            By.id("postal-code");

    By continueButton =
            By.id("continue");

    By total =
            By.className("summary_total_label");

    public ChechkoutPage(WebDriver driver) {

        this.driver = driver;

        wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(10)
        );
    }

    // Enter checkout details
    public void enterCustomerDetails() {

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        firstName
                )
        ).sendKeys("Test");

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        lastName
                )
        ).sendKeys("User");

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        postalCode
                )
        ).sendKeys("400001");

        wait.until(
                ExpectedConditions.elementToBeClickable(
                        continueButton
                )
        ).click();
    }

    // TC14 - Get total
    public String getTotal() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        total
                )
        ).getText();
    }
}
