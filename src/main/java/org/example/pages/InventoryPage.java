package org.example.pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.util.ArrayList;
import java.util.List;
import java.time.Duration;
import org.openqa.selenium.support.ui.Select;
import java.util.Collections;

public class InventoryPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By lazyProductName = By.cssSelector("[data-test='lazy-load-item-4-name']");
    private By lazyProductPrice = By.cssSelector("[data-test='lazy-load-item-4-price']");

    private By homeProductName = By.xpath("//div[@data-test='inventory-item-name' and text()='Sauce Labs Backpack']");
    private By homeProductPrice = By.xpath("//div[@data-test='inventory-item-name' and text()='Sauce Labs Backpack']/ancestor::div[contains(@class,'inventory_item')]//div[@data-test='inventory-item-price']");

    private By addToCartButton = By.id("add-to-cart-sauce-labs-backpack");
    private By allProductNames = By.cssSelector("[data-test='inventory-item-name']");
    private By sortDropdown = By.cssSelector("[data-test='product-sort-container']");
    private By allProductPrices = By.cssSelector("[data-test='inventory-item-price']");
    private By cartBadge = By.className("shopping_cart_badge");
    private By itemName  = By.cssSelector("[data-test='inventory-item-name']");
    private By itemprice = By.cssSelector("[data-test='inventory-item-price']");
    public InventoryPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    public String getFirstProductName() {
        List<WebElement> products = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(itemName));
        return products.get(0).getText();
    }
    public String getFirstProductPrice() {
        List<WebElement> prices = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy((itemprice)));
        return prices.get(0).getText();
    }
    public String getLazyProductName() {
        WebElement product = wait.until(
                ExpectedConditions.visibilityOfElementLocated(lazyProductName));
        return product.getText();
    }

    public String getLazyProductPrice() {
        WebElement price = wait.until(
                ExpectedConditions.visibilityOfElementLocated(lazyProductPrice));
        return price.getText();
    }

    public String getHomeProductName() {
        WebElement product = wait.until(ExpectedConditions.visibilityOfElementLocated(homeProductName));
        return product.getText();
    }

    public String getHomeProductPrice() {
        WebElement price = wait.until(
                ExpectedConditions.visibilityOfElementLocated(homeProductPrice));
        return price.getText();
    }

    public void addToCart() {
        wait.until(ExpectedConditions.elementToBeClickable(addToCartButton)).click();
    }

    public void addProductToCart(String productName) {

        By productButton = By.xpath(
                "//div[contains(@class,'inventory_item')]" +
                        "[.//div[@data-test='inventory-item-name' and normalize-space()='" + productName + "']]" +
                        "//button"
        );

        wait.until(ExpectedConditions.elementToBeClickable(productButton)).click();
    }
    public List<String> getAllProductNames() {
        List<WebElement> products = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(allProductNames));
        List<String> names = new ArrayList<>();
        for (WebElement product : products) {
            names.add(product.getText());
        }
        return names;
    }
    public void sortByPriceLowToHigh() {
        Select sort = new Select(driver.findElement(sortDropdown));
        sort.selectByValue("lohi");
    }

    public void sortByNameAtoZ() {
        Select sort = new Select(driver.findElement(sortDropdown));
        sort.selectByValue("az");
    }

    public List<Double> getAllProductPrices() {

        List<WebElement> prices = driver.findElements(allProductPrices);
        List<Double> priceList = new ArrayList<>();

        for (WebElement price : prices) {
            String amount = price.getText().replace("$", "");
            double value = Double.parseDouble(amount);
            priceList.add(value);
        }

        return priceList;
    }
//    public int getCartCount() {
//        try {
//            WebElement badge = driver.findElement(cartBadge);
//            return Integer.parseInt(badge.getText());
//        } catch (Exception e) {
//            return 0;
//        }
//    }
//    public void printProduct(String name) {
//
//        System.out.println("Product Name: " + getHomeProductName());
//    }
//
//    public void printProduct(String name, String price) {
//
//        System.out.println("Product Name: " + getHomeProductName());
//        System.out.println("Product Price: " + getHomeProductPrice());
//    }
// First method: Only name
// First method: Only product name
public void printProduct(String name) {

    System.out.println("Product Name: " + name);
}
    public void printProduct(String name, String price) {

        System.out.println("Product Name: " + name);
        System.out.println("Product Price: " + price);
    }
}
