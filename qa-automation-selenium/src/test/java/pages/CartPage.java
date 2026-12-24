package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class CartPage extends BasePage {
    private static final By CART_ITEMS = By.cssSelector(".cart_item");
    private static final By CHECKOUT = By.id("checkout");

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public int itemCount() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(CART_ITEMS));
        return driver.findElements(CART_ITEMS).size();
    }

    public void checkout() {
        WebElement checkout = wait.until(ExpectedConditions.elementToBeClickable(CHECKOUT));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", checkout);
        wait.until(ExpectedConditions.urlContains("checkout-step-one"));
    }
}