package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.CheckoutPage;
import pages.InventoryPage;
import pages.LoginPage;

public class SauceDemoTest {
    private static final String BASE_URL = "https://www.saucedemo.com/";
    private WebDriver driver;

    @BeforeMethod
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new", "--no-sandbox", "--disable-dev-shm-usage");
        driver = new ChromeDriver(options);
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test(priority = 1)
    public void validLoginReachesProductsPage() {
        LoginPage login = new LoginPage(driver);
        login.open(BASE_URL);
        login.login("standard_user", "secret_sauce");

        InventoryPage inventory = new InventoryPage(driver);
        Assert.assertEquals(inventory.pageTitle(), "Products");
        Assert.assertTrue(inventory.itemCount() > 0);
    }

    @Test(priority = 2)
    public void invalidLoginShowsErrorMessage() {
        LoginPage login = new LoginPage(driver);
        login.open(BASE_URL);
        login.login("standard_user", "wrong_password");
        Assert.assertTrue(login.errorMessage().contains("Username and password do not match"));
    }

    @Test(priority = 3)
    public void sortInventoryByName() {
        LoginPage login = new LoginPage(driver);
        login.open(BASE_URL);
        login.login("standard_user", "secret_sauce");

        InventoryPage inventory = new InventoryPage(driver);
        inventory.sortBy("az");
        Assert.assertEquals(inventory.firstProductName(), "Sauce Labs Backpack");
    }

    @Test(priority = 4)
    public void addToCartAndCheckout() {
        LoginPage login = new LoginPage(driver);
        login.open(BASE_URL);
        login.login("standard_user", "secret_sauce");

        InventoryPage inventory = new InventoryPage(driver);
        inventory.addFirstItemToCart();
        inventory.goToCart();

        CartPage cart = new CartPage(driver);
        Assert.assertEquals(cart.itemCount(), 1);
        cart.checkout();

        CheckoutPage checkout = new CheckoutPage(driver);
        checkout.fillDetails("Aldiyan", "Tanjung", "12345");
        checkout.finishCheckout();
        Assert.assertEquals(checkout.overviewTitle(), "Checkout: Complete!");
    }
}