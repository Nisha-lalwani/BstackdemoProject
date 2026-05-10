package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductPage {

    private WebDriver driver;

    public ProductPage(WebDriver driver) {
        this.driver = driver;
    }

    // Anchor to product card by title, then find its Add to cart button
    private By addToCartButton(String productName) {
        return By.xpath("//div[@class='shelf-item' and .//p[@class='shelf-item__title' and text()='" 
                        + productName + "']]//div[@class='shelf-item__buy-btn']");
    }

    public void addItemToCart(String productName) {
        driver.findElement(addToCartButton(productName)).click();
    }
}
