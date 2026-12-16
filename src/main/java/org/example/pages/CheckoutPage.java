
package org.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class CheckoutPage {

    WebDriver driver;
    WebDriverWait wait;

    By firstName = By.id("first-name");
    By lastName = By.id("last-name");
    By postalCode = By.id("postal-code");
    By continueButton = By.id("continue");
    By finishButton = By.id("finish");

    By orderConfirmation = By.cssSelector("[data-test='complete-header']");

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Method 1: Three Parameters
    public void enterDetails(String first, String last, String postal) {

        WebElement firstField = wait.until(
                ExpectedConditions.visibilityOfElementLocated(firstName));

        firstField.clear();
        firstField.sendKeys(first);

        WebElement lastField = wait.until(
                ExpectedConditions.visibilityOfElementLocated(lastName));

        lastField.clear();
        lastField.sendKeys(last);

        WebElement postalField = wait.until(
                ExpectedConditions.visibilityOfElementLocated(postalCode));

        postalField.clear();
        postalField.sendKeys(postal);

        String actualFirst = firstField.getAttribute("value");
        String actualLast = lastField.getAttribute("value");
        String actualPostal = postalField.getAttribute("value");

        System.out.println("Expected First Name: " + first);
        // System.out.println("Actual First Name: " + actualFirst);

        System.out.println("Expected Last Name: " + last);
        // System.out.println("Actual Last Name: " + actualLast);

        System.out.println("Expected Postal Code: " + postal);
        // System.out.println("Actual Postal Code: " + actualPostal);

        if (!first.equals(actualFirst) ||
                !last.equals(actualLast) ||
                !postal.equals(actualPostal)) {

            throw new RuntimeException(
                    "Checkout information mismatch for current user!"
            );
        }

        System.out.println("Checkout Information Entered Successfully");
    }

    // Method 2: Two Parameters (Overloaded Method)
    public void enterDetails(String first, String last) {

        enterDetails(first, last, "77885");

    }

    public void clickContinue() {
        wait.until(ExpectedConditions.elementToBeClickable(continueButton)).click();
    }

    public void clickFinish() {
        wait.until(ExpectedConditions.elementToBeClickable(finishButton)).click();
    }

    public boolean verifyOrder() {
        try {
            String message = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(orderConfirmation)
            ).getText();

            return message.contains("Thank you");

        } catch (Exception e) {
            return false;
        }
    }
}
