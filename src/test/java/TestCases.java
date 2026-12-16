
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.*;

public class TestCases extends BaseTest {

    @Test(priority = 1)
    public void loginTest() {
        loginPage.openLoginPage();
        loginPage.login(username,password);
        Assert.assertTrue(loginPage.verifyLogin(), "Valid Login Failed");

          System.out.println("Valid Login Successful");
    }

    @Test(priority = 2)
    public void productTest() {
        loginPage.openLoginPage();
        loginPage.login(username, password);

        Assert.assertTrue(loginPage.verifyLogin(), "Login Failed");

        menuPage.openMenu();
        menuPage.openDynamicCatalog();
        menuPage.openLazyLoad();

        String lazyName = inventoryPage.getLazyProductName();
        String lazyPrice = inventoryPage.getLazyProductPrice();

        System.out.println("Lazy Load Product: " + lazyName);
        System.out.println("Lazy Load Price: " + lazyPrice);

        menuPage.openHomePage();

        String homeName = inventoryPage.getHomeProductName();
        String homePrice = inventoryPage.getHomeProductPrice();

        System.out.println("Home Product: " + homeName);
        System.out.println("Home Price: " + homePrice);

        Assert.assertEquals(homeName, lazyName, "Product Name Mismatch");
        Assert.assertEquals(homePrice, lazyPrice, "Product Price Mismatch");

        System.out.println("Product Name and Price Matched");

        inventoryPage.addToCart();

        cartPage.openCart();

        Assert.assertTrue(cartPage.verifyProduct(homeName), "Product not found in Cart");

        System.out.println("Product Successfully Added to Cart");

        cartPage.clickCheckout();

        checkoutPage.enterDetails("Aizaz", "Ali", "77885");

        checkoutPage.clickContinue();
        checkoutPage.clickFinish();

        Assert.assertTrue(checkoutPage.verifyOrder(), "Order Confirmation Failed");

        System.out.println("Order Successfully Completed");

        menuPage.logout();

        System.out.println("Logout Successful");
    }

    @Test(priority = 3)
    public void allUsersLoginTest() {

        String[] users = config.getProperty("usernames").split(",");
        String userPassword = config.getProperty("password");

        loginPage.openLoginPage();

        for (int i = 0; i < users.length; i++) {

            String user = users[i];

            System.out.println("Testing User: " + user);

            loginPage.login(user, userPassword);

            Assert.assertTrue(loginPage.verifyLogin(), "Login Failed for: " + user);

            System.out.println("Login Successful: " + user);

            menuPage.logout();

            System.out.println("Logout Successful: " + user);
        }
    }



    @Test(priority = 4)
    public void allUsersProductOrderTest() {

        String[] users = config.getProperty("usernames").split(",");
        String userPassword = config.getProperty("password");
        for (int i = 0; i < users.length; i++) {
            String user = users[i];
            List<String> assignedProducts;


            //code by using if else,if condition for executions.....

//            assignedProducts = new ArrayList<>();
//            if (user.equals("performance_glitch_user")) {
//                assignedProducts.add("Sauce Labs Backpack");
//                assignedProducts.add("Sauce Labs Bike Light");
//            } else if (user.equals("visual_user")) {
//                assignedProducts.add("Sauce Labs Bolt T-Shirt");
//                assignedProducts.add("Sauce Labs Fleece Jacket");
//            } else {
//                assignedProducts.add("Sauce Labs Onesie");
//            }




            //code by using switch case for execution....

            switch (user) {
                case "performance_glitch_user":
                    assignedProducts = Arrays.asList("Sauce Labs Backpack", "Sauce Labs Bike Light");
                    break;
                case "visual_user":
                    assignedProducts = Arrays.asList("Sauce Labs Bolt T-Shirt", "Sauce Labs Fleece Jacket");
                    break;
                default:
                    assignedProducts = Arrays.asList("Sauce Labs Onesie");
                    break;
            }

            //Code by using Array for execution....

//            String[] products = {
//                    "Sauce Labs Onesie",
//                    "Sauce Labs Backpack",
//                    "Sauce Labs Bike Light",
//                    "Sauce Labs Bolt T-Shirt",
//                    "Sauce Labs Fleece Jacket"
//            };
//
//            assignedProducts = new ArrayList<>();
//
//            if (i == 0) {
//                assignedProducts.add(products[0]);
//            } else if (i == 1) {
//                assignedProducts.add(products[1]);
//                assignedProducts.add(products[2]);
//            } else if (i == 2) {
//                assignedProducts.add(products[3]);
//                assignedProducts.add(products[4]);
//            }

            System.out.println("Testing User: " + user);

            loginPage.openLoginPage();
            loginPage.login(user, userPassword);

            Assert.assertTrue(loginPage.verifyLogin(), "Login Failed for: " + user);
            System.out.println("Login Successful: " + user);


            for (int j = 0; j < assignedProducts.size(); j++) {
                String product = assignedProducts.get(j);
                inventoryPage.addProductToCart(product);
                System.out.println("Added Product: " + product);
            }

            cartPage.openCart();
            Assert.assertEquals(cartPage.verifyProducts(),assignedProducts,
                    "Assigned Products Verification Failed for: " + user);
            System.out.println("Cart Verified for: " + user);

            cartPage.clickCheckout();
           // checkoutPage.enterDetails("Aizaz", "Ali");
            checkoutPage.enterDetails("Aizaz", "Ali", "12345");
            checkoutPage.clickContinue();
            checkoutPage.clickFinish();

            Assert.assertTrue(checkoutPage.verifyOrder(), "Order Confirmation Failed for: " + user);
            System.out.println("Order Completed for: " + user);

            menuPage.logout();
            System.out.println("Logout Successful: " + user);
        }
    }
    @Test(priority = 5)
    public void invalidLoginTest() {

        String[] users = config.getProperty("usernames").split(",");
        String userPassword = config.getProperty("password");

        for (int i = 0; i < users.length; i++) {

            String user = users[i];
            loginPage.openLoginPage();
            loginPage.login(user, userPassword);

            if (loginPage.verifyLogin()) {
                System.out.println(user + "  Valid User  ");
                menuPage.logout();
            } else {
                Assert.assertTrue(loginPage.verifyLoginError(), "No error message displayed for: " + user);

                System.out.println(user + "  Invalid User ");
            }
        }
    }
    @Test(priority = 6)
    public void emptyPasswordTest() {

        loginPage.openLoginPage();
//        Thread.sleep(10000);
        loginPage.login(username, "");

        Assert.assertTrue(loginPage.verifyLoginError(), "Error message not displayed for empty password");

        Assert.assertEquals(loginPage.getLoginErrorMessage(), "Epic sadface: Password is required");

        System.out.println("Empty Password Test Passed");
    }
    @Test(priority = 7)
    public void emptyUsernameTest() {

        loginPage.openLoginPage();

        loginPage.login("",password);

        Assert.assertTrue(loginPage.verifyLoginError(), "Error message not displayed for empty Username");

        Assert.assertEquals(loginPage.getLoginErrorMessage(), "Epic sadface: Username is required");

        System.out.println("Empty Username Test Passed");
    }

    @Test(priority = 8)
    public void printAllProductsTest() {
        loginPage.openLoginPage();
        loginPage.login(username, password);
        List<String> products = inventoryPage.getAllProductNames();
        for (String product : products) {
            System.out.println(product);
        }
        System.out.println("Total Products: " + products.size());

        Assert.assertTrue(products.size() > 0, "No products found");
    }
    @Test(priority = 9)
    public void sortPriceTest() throws InterruptedException {

        loginPage.openLoginPage();
        loginPage.login(username, password);
        inventoryPage.sortByPriceLowToHigh();
        List<Double> prices = inventoryPage.getAllProductPrices();
        Thread.sleep(1000);
        List<Double> sortedPrices = new ArrayList<>(prices);

        Collections.sort(sortedPrices);

        Assert.assertEquals(prices, sortedPrices);

        System.out.println("Price Low to High Sorting Passed");
    }
    @Test(priority = 10)
    public void sortNameTest() {

        loginPage.openLoginPage();
        loginPage.login(username, password);

        inventoryPage.sortByNameAtoZ();

        List<String> names = inventoryPage.getAllProductNames();

        List<String> sortedNames = new ArrayList<>(names);
        Collections.sort(sortedNames);

        Assert.assertEquals(names, sortedNames);

        System.out.println("Name A-Z Sorting Passed");
    }


    @Test(priority = 11)
    public void cartAddRemoveTest() throws InterruptedException {

        loginPage.openLoginPage();
        loginPage.login(username, password);


        inventoryPage.addProductToCart("Sauce Labs Backpack");
        inventoryPage.addProductToCart("Sauce Labs Bike Light");
        inventoryPage.addProductToCart("Sauce Labs Bolt T-Shirt");


        cartPage.openCart();


        Assert.assertEquals(cartPage.getCartProductNames(),
                Arrays.asList("Sauce Labs Backpack", "Sauce Labs Bike Light" ,"Sauce Labs Bolt T-Shirt"));

        System.out.println("Products Added Successfully");


//Thread.sleep(1000);
        Assert.assertEquals(cartPage.getCartProductNames(),
                Arrays.asList("Sauce Labs Backpack","Sauce Labs Bike Light" ,"Sauce Labs Bolt T-Shirt"));

        System.out.println("Products Removed Successfully");

        cartPage.removeProduct();
        cartPage.removeProduct();
        cartPage.removeProduct();

        Assert.assertEquals(cartPage.getCartItemsCount(), 0);

//        System.out.println("Bike Light Removed Successfully");
//        System.out.println("Sauce Labs Bolt T-Shirt");
//        System.out.println("Sauce Labs Bike Light");
        System.out.println("Cart Add/Remove Test Passed");
    }

//    public void goToCheckout() {
//
//        loginPage.openLoginPage();
//        loginPage.login(username, password);
//        inventoryPage.addProductToCart("Sauce Labs Backpack");
//        cartPage.openCart();
//        cartPage.clickCheckout();
//    }
//    @Test(priority = 12)
//    public void checkoutWithTwoParametersTest() {
//
//        goToCheckout();
//
//        checkoutPage.enterDetails("Aizaz", "Ali");
//
//        checkoutPage.clickContinue();
//        checkoutPage.clickFinish();
//
//        Assert.assertTrue(checkoutPage.verifyOrder());
//
//        System.out.println("Two Parameters Test Passed");
//
//        menuPage.logout();
//    }
//    @Test(priority = 13)
//    public void checkoutWithThreeParametersTest() {
//
//        goToCheckout();
//
//        checkoutPage.enterDetails("Aizaz", "Ali", "85285");
//
//        checkoutPage.clickContinue();
//        checkoutPage.clickFinish();
//
//        Assert.assertTrue(checkoutPage.verifyOrder());
//
//        System.out.println("Three Parameters Test Passed");
//
//        menuPage.logout();
//    }
//@Test(priority = 14)
//public void loginWithSplitUsernameTest() throws InterruptedException {
//
//    loginPage.openLoginPage();
////    Thread.sleep(1000);
//    loginPage.login("standard", "user", password);
//
//    Assert.assertTrue(loginPage.verifyLogin(), "Split username login failed");
//
//    System.out.println("Split Username Login Test Passed");
//
//    menuPage.logout();
//}
@Test(priority = 15)
public void productOverloadingTest() {
    loginPage.openLoginPage();
    loginPage.login("standard_user", password);
    String name = inventoryPage.getFirstProductName();
    inventoryPage.printProduct(name);
    menuPage.logout();

    loginPage.openLoginPage();
    loginPage.login("standard_user", password);
    String productName = inventoryPage.getFirstProductName();
    String productPrice = inventoryPage.getFirstProductPrice();
    inventoryPage.printProduct(productName, productPrice);
    menuPage.logout();
}
}
