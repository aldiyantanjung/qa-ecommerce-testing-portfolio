package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

public class InventoryPage extends BasePage {
    private static final By TITLE = By.cssSelector(".title");
    private static final By SORT = By.cssSelector("[data-test='product-sort-container']");
    private static final By ITEM = By.cssSelector(".inventory_item");
    private static final By FIRST_NAME = By.cssSelector(".inventory_item_name");
    private static final By ADD_TO_CART = By.cssSelector(".inventory_item .btn_inventory");
    private static final By CART_LINK = By.cssSelector(".shopping_cart_link");

    public InventoryPage(WebDriver driver) {
        super(driver);
    }

    public String pageTitle() {
        return text(TITLE);
    }

    public int itemCount() {
        return driver.findElements(ITEM).size();
    }

    public String firstProductName() {
        return text(FIRST_NAME);
    }

    public void sortBy(String option) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(ITEM));
        Select select = new Select(driver.findElement(SORT));
        select.selectByValue(option);
    }

    public void addFirstItemToCart() {
        WebElement button = wait.until(ExpectedConditions.visibilityOfElementLocated(ADD_TO_CART));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", button);
        wait.until(ExpectedConditions.textToBe(ADD_TO_CART, "Remove"));
    }

    public void goToCart() {
        WebElement cart = wait.until(ExpectedConditions.elementToBeClickable(CART_LINK));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", cart);
        wait.until(ExpectedConditions.urlContains("/cart.html"));
    }
}