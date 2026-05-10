package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.ProductPage;
import utilis.BaseClass;

public class AddToCartTest extends BaseClass {

    @Test
    public void TC_004_addSingleItemToCart() throws InterruptedException {
        ProductPage productPage = new ProductPage(driver);
        CartPage cartPage = new CartPage(driver);

        productPage.addItemToCart("iPhone 12"); // example product
        Thread.sleep(1000);

        Assert.assertEquals(cartPage.getCartItemCount(), 1,
                "Cart should contain 1 item after adding a single product");
    }

    @Test
    public void TC_005_addMultipleItemsToCart() throws InterruptedException {
        ProductPage productPage = new ProductPage(driver);
        CartPage cartPage = new CartPage(driver);

        productPage.addItemToCart("iPhone 12");
        productPage.addItemToCart("iPhone 12 Mini");
        Thread.sleep(1000);
        
        Assert.assertEquals(cartPage.getCartItemCount(), 2,
                "Cart should contain 2 items after adding multiple products");
    }

    @Test
    public void TC_006_removeItemFromCart() throws InterruptedException {
        ProductPage productPage = new ProductPage(driver);
        CartPage cartPage = new CartPage(driver);

        productPage.addItemToCart("iPhone 12");
        Thread.sleep(1000);
        cartPage.removeFirstItem();

        Assert.assertEquals(cartPage.getCartItemCount(), 0,
                "Cart should be empty after removing the item");
    }
}
