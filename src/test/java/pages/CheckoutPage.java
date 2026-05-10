package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutPage {

    private WebDriver driver;

    // Locators
    private By checkoutButton = By.xpath("//div[contains(@class,'buy-btn') and text()='Checkout']"); // adjust if different
    private By nameField = By.id("firstNameInput");
    private By lastNameField = By.id("lastNameInput");
    private By addressField = By.id("addressLine1Input");
    private By stateField = By.id("provinceInput");
    private By postalCodeField = By.id("postCodeInput");
    private By confirmationMessage = By.id("confirmation-message");
    private By errorMessage = By.cssSelector(".error");
    private By placeOrderButton = By.id("checkout-shipping-continue");


    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
    }

    public void clickCheckout() {
        driver.findElement(checkoutButton).click();
    }

    // Expanded to include all fields
    public void enterDetails(String firstName, String lastName, String address,
                             String state,String postalcode) {
        driver.findElement(nameField).sendKeys(firstName);
        driver.findElement(lastNameField).sendKeys(lastName);
        driver.findElement(addressField).sendKeys(address);
        driver.findElement(stateField).sendKeys(state);
        
        driver.findElement(postalCodeField).sendKeys(postalcode);
    }

    public void placeOrder() {
        driver.findElement(placeOrderButton).click();
    }

    public String getConfirmationMessage() {
        return driver.findElement(confirmationMessage).getText();
    }

    public String getErrorMessage() {
        return driver.findElement(errorMessage).getText();
    }
    
    public boolean isCheckoutButtonVisible() {
        return !driver.findElements(checkoutButton).isEmpty()
               && driver.findElement(checkoutButton).isDisplayed();
    }
}
