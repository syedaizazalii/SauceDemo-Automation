import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.testng.annotations.*;
import org.example.pages.LoginPage;
import org.example.pages.MenuPage;
import org.example.pages.InventoryPage;
import org.example.pages.CartPage;
import org.example.pages.CheckoutPage;

import java.util.Map;
import java.util.Properties;
import java.io.InputStream;

public class BaseTest {

    Properties config = new Properties();
    String username;
    String password;

    protected WebDriver driver;

    protected LoginPage loginPage;
    protected MenuPage menuPage;
    protected InventoryPage inventoryPage;
    protected CartPage cartPage;
    protected CheckoutPage checkoutPage;

    public void loadConfig() {

        try {
            InputStream input = getClass().getClassLoader().getResourceAsStream("config.properties");

            if (input == null) {
                throw new RuntimeException("Config file not found");
            }
            config.load(input);
            input.close();

            username = config.getProperty("username");
            password = config.getProperty("password");

            if (username == null || password == null) {
                throw new RuntimeException("Username or Password missing in config.properties");
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @BeforeClass
    @Parameters("browser")
    public void setUp(String browser) {
        loadConfig();


        if (browser.equalsIgnoreCase("chrome")) {
            ChromeOptions options = new ChromeOptions();
            options.setExperimentalOption("prefs", Map.of(
                            "credentials_enable_service", false,
                            "profile.password_manager_enabled", false,
                            "profile.password_manager_leak_detection", false
                    )
            );
            driver = new ChromeDriver(options);
        } else if (browser.equalsIgnoreCase("edge")) {

            EdgeOptions options = new EdgeOptions();

            System.setProperty("webdriver.edge.driver", "C:\\Users\\AizazAli\\Downloads\\edgedriver_win64\\msedgedriver.exe");
            driver = new EdgeDriver(options);
        } else {


            System.out.println("Invalid browser: " + browser);

        }

        driver.manage().window().maximize();

        driver.get("https://www.saucedemo.com/");

        loginPage = new LoginPage(driver);
        menuPage = new MenuPage(driver);
        inventoryPage = new InventoryPage(driver);
        cartPage = new CartPage(driver);
        checkoutPage = new CheckoutPage(driver);
    }

    @AfterClass
    public void tearDown() {

        if (driver != null) {
            driver.quit();
        }
    }
}