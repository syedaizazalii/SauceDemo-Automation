package org.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class LoginPage {

    WebDriver driver;
    WebDriverWait wait;

    By usernameField = By.id("user-name");
    By passwordField = By.id("password");
    By loginButton = By.id("login-button");
    By errorMessage = By.cssSelector("[data-test='error']");
    By inventoryPage = By.id("inventory_container");
    By menuButton = By.id("react-burger-menu-btn");
    By logoutButton = By.id("logout_sidebar_link");
    By heading = By.className("login_logo");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    public void login(String username, String password) {

        wait.until(ExpectedConditions.visibilityOfElementLocated(usernameField)).clear();
        driver.findElement(usernameField).sendKeys(username);

        driver.findElement(passwordField).clear();
        driver.findElement(passwordField).sendKeys(password);

        driver.findElement(loginButton).click();
    }

//    public void login(String first, String second, String password) {
//
//        String username = first + "_" + second;
//
//        login(username, password);
//    }

    public boolean verifyLogin() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(inventoryPage));
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    public boolean verifyHeading() {
        String text = wait.until(ExpectedConditions.visibilityOfElementLocated(heading)).getText();
        return text.contains("ali");
    }

    public boolean verifyLoginError() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(errorMessage)).isDisplayed();
    }

    public String getLoginErrorMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(errorMessage)).getText();
    }
    public void openLoginPage() {
        driver.get("https://www.saucedemo.com/");
    }

    public void logout() {
        wait.until(ExpectedConditions.elementToBeClickable(menuButton)).click();
        wait.until(ExpectedConditions.elementToBeClickable(logoutButton)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(usernameField));
    }
}
