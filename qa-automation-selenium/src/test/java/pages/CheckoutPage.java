package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class CheckoutPage extends BasePage {
    private static final By FIRST_NAME = By.id("first-name");
    private static final By LAST_NAME = By.id("last-name");
    private static final By POSTAL_CODE = By.id("postal-code");
    private static final By CONTINUE = By.id("continue");
    private static final By FINISH = By.id("finish");
    private static final By OVERVIEW_TITLE = By.cssSelector(".title");

    public CheckoutPage(WebDriver driver) {
        super(driver);
    }

    public void fillDetails(String firstName, String lastName, String postalCode) {
        sendKeys(FIRST_NAME, firstName);
        sendKeys(LAST_NAME, lastName);
        sendKeys(POSTAL_CODE, postalCode);
        click(CONTINUE);
    }

    public String overviewTitle() {
        return text(OVERVIEW_TITLE);
    }

    public void finishCheckout() {
        click(FINISH);
        wait.until(ExpectedConditions.textToBe(OVERVIEW_TITLE, "Checkout: Complete!"));
    }
}