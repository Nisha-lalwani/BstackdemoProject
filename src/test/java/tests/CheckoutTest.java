package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.ProductPage;
import pages.CartPage;
import pages.CheckoutPage;
import pages.LoginPage;
import utilis.BaseClass;

public class CheckoutTest extends BaseClass {

    @Test
    public void TC_007_placeOrderWithValidDetails() {
        ProductPage productPage = new ProductPage(driver);
        CheckoutPage checkoutPage = new CheckoutPage(driver);
        
        // Login
        LoginPage loginPage = new LoginPage(driver);
        loginPage.clickSignIn();
        loginPage.enterAndCreateUsername("demouser");   
        loginPage.enterAndCreatePassword("testingisfun99");  
        loginPage.clickLogin();
        
        // Add product
        productPage.addItemToCart("iPhone 12");

        // Checkout flow
        checkoutPage.clickCheckout();
        checkoutPage.enterDetails("Hemant","Lalwani", "Delhi", "New Delhi", "1234567890123456");
        checkoutPage.placeOrder();

        Assert.assertTrue(checkoutPage.getConfirmationMessage().contains("Your Order has been successfully placed."),
                "Order confirmation should appear for valid checkout");
    }

    @Test
    public void TC_008_checkoutWithoutItems() {
        CartPage cartPage = new CartPage(driver);
        CheckoutPage checkoutPage = new CheckoutPage(driver);

        // Open cart without adding items
        cartPage.openCart();

        // Do NOT enter details, because checkout form won't appear
        int cartCount = cartPage.getCartItemCount();
        Assert.assertEquals(cartCount, 0, "Cart count should be 0 when no items are added");

        Assert.assertFalse(checkoutPage.isCheckoutButtonVisible(),
                "Checkout button should not be visible when cart is empty");
    }

}

