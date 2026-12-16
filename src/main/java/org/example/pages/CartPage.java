
package org.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class CartPage {

    WebDriver driver;
    WebDriverWait wait;

    By cartButton = By.className("shopping_cart_link");
    By cartProductName = By.cssSelector("[data-test='inventory-item-name']");
    By checkoutButton = By.id("checkout");
    By removeButton = By.cssSelector("[data-test^='remove-']");
    By cartItems = By.cssSelector("[data-test='inventory-item']");

    public CartPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void openCart() {
        wait.until(ExpectedConditions.elementToBeClickable(cartButton)).click();
    }

    public boolean verifyProduct(String productName) {
        try {
            WebElement product = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(cartProductName));
            return product.getText().equals(productName);
        } catch (Exception e) {
            return false;
        }
    }

    public void clickCheckout() {
        wait.until(ExpectedConditions.elementToBeClickable(checkoutButton)).click();
    }

    public List<String> getCartProductNames() {

        List<WebElement> products = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(cartProductName));

        List<String> productNames = new ArrayList<>();

        for (int i = 0; i < products.size(); i++) {
            productNames.add(products.get(i).getText());
        }
        return productNames;
    }
    public List<String> verifyProducts() {
        List<String> actualProducts = getCartProductNames();
        return actualProducts;
    }
//    public boolean verifyProducts(String productName) {
//
//        List<String> actualProducts = getCartProductNames();
//
//        return actualProducts.contains(productName);
//    }

    public void removeProduct() {
        wait.until(ExpectedConditions.elementToBeClickable(removeButton)).click();
    }

    public int getCartItemsCount() {
        List<WebElement> items = driver.findElements(cartItems);
        return items.size();
    }
}
