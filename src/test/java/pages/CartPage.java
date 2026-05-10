package pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage {

    private WebDriver driver;

    // Locators
    private By cartItems = By.className("bag__quantity"); // adjust if different
    private By removeButton = By.cssSelector(".shelf-item__del"); // adjust locator
    private By crossCartButton = By.className("float-cart__close-btn"); // adjust locator

    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    public void openCart() {
        driver.findElement(cartItems).click();
    }

    public int getCartItemCount() {
        String size = driver.findElement(cartItems).getText().trim();
        if (size.isEmpty()) {
            return 0; // default to 0 if no text
        }
        try {
            return Integer.parseInt(size);
        } catch (NumberFormatException e) {
            return 0; // fallback if text is not a number
        }
    }

    public void removeFirstItem() {
        driver.findElement(removeButton).click();
    }
    
    public void removeAllItems() {
        List<org.openqa.selenium.WebElement> buttons = driver.findElements(removeButton);
        while (!buttons.isEmpty()) {
            buttons.get(0).click(); // remove first item
            // refresh the list after each removal
            buttons = driver.findElements(removeButton);
        }
    }
    
    public void closeCart() {
        driver.findElement(crossCartButton).click();
    }
}
