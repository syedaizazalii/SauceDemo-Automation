package org.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class MenuPage {

    WebDriver driver;
    WebDriverWait wait;

    By menuButton = By.id("react-burger-menu-btn");
    By dynamicCatalog = By.id("dynamic_catalog_sidebar_link");
    By lazyLoad = By.id("dynamic_catalog_lazy_load_link");
    By homePage = By.id("inventory_sidebar_link");
    By logoutButton = By.id("logout_sidebar_link");

    public MenuPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void openMenu() {

        boolean menuIsOpen = driver.findElements(logoutButton).stream()
                .anyMatch(element -> element.isDisplayed());

        if (!menuIsOpen) {
            wait.until(ExpectedConditions.elementToBeClickable(menuButton)).click();

            wait.until(ExpectedConditions.visibilityOfElementLocated(logoutButton));
        }
    }

    public void openDynamicCatalog() {
        wait.until(ExpectedConditions.elementToBeClickable(dynamicCatalog)).click();
    }

    public void openLazyLoad() {
        wait.until(ExpectedConditions.elementToBeClickable(lazyLoad)).click();
    }

    public void openHomePage() {
        openMenu();
        wait.until(ExpectedConditions.elementToBeClickable(homePage)).click();
    }

    public void logout() {
        openMenu();
        wait.until(ExpectedConditions.elementToBeClickable(logoutButton)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("user-name")
        ));
    }
}
