package com.ae.tests;

import com.ae.pages.*;
import com.ae.utils.BaseTest;
import com.ae.utils.Helpers;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Test Cases 12-17, 22: Cart operations, product quantity,
 * Place Order flows, remove from cart, recommended items.
 */
public class CartAndCheckoutTests extends BaseTest {

    // ═══════════════════════════════════════════════════════════
    //  TC12: Add Products in Cart
    // ═══════════════════════════════════════════════════════════
    @Test(description = "TC12: Add Products in Cart")
    public void testCase12_addProductsToCart() {
        navigateToHome();
        HomePage home = new HomePage(driver);
        Assert.assertTrue(home.isHomePageVisible());

        home.clickProducts();
        ProductsPage productsPage = new ProductsPage(driver);

        // Add first product
        productsPage.hoverAndAddToCart(0);
        productsPage.clickContinueShopping();

        // Add second product
        productsPage.hoverAndAddToCart(1);
        productsPage.clickViewCart();

        CartPage cartPage = new CartPage(driver);
        Assert.assertEquals(cartPage.getCartItemCount(), 2,
            "Expected 2 products in cart");
    }

    // ═══════════════════════════════════════════════════════════
    //  TC13: Verify Product quantity in Cart
    // ═══════════════════════════════════════════════════════════
    @Test(description = "TC13: Verify Product quantity in Cart")
    public void testCase13_verifyProductQuantity() {
        navigateToHome();
        HomePage home = new HomePage(driver);
        Assert.assertTrue(home.isHomePageVisible());

        // Click View Product for first product
        home.clickProducts();
        ProductsPage productsPage = new ProductsPage(driver);
        productsPage.clickViewFirstProduct();

        Assert.assertTrue(productsPage.isProductDetailVisible(),
            "Product detail page not visible");

        // Set quantity to 4
        productsPage.setQuantity(4);
        productsPage.clickAddToCart();

        // Go to cart
        productsPage.clickViewCart();
        CartPage cartPage = new CartPage(driver);
        Assert.assertEquals(cartPage.getQuantityForItem(0), "4",
            "Product quantity should be 4");
    }

    // ═══════════════════════════════════════════════════════════
    //  TC14: Place Order - Register while Checkout
    // ═══════════════════════════════════════════════════════════
    @Test(description = "TC14: Place Order - Register while Checkout")
    public void testCase14_placeOrder_registerWhileCheckout() {
        navigateToHome();
        HomePage home = new HomePage(driver);
        Assert.assertTrue(home.isHomePageVisible());

        // Add product to cart
        home.clickProducts();
        ProductsPage productsPage = new ProductsPage(driver);
        productsPage.hoverAndAddToCart(0);
        productsPage.clickViewCart();

        CartPage cartPage = new CartPage(driver);
        Assert.assertTrue(cartPage.isCartPageDisplayed());

        cartPage.clickProceedToCheckout();
        cartPage.clickRegisterLogin();

        // Register
        String email = "tc14user" + System.currentTimeMillis() + "@test.com";
        LoginSignupPage loginPage = new LoginSignupPage(driver);
        loginPage.signup("TC14 User", email);
        SignupFormPage formPage = new SignupFormPage(driver);
        formPage.fillCompleteForm("Pass123!");
        Assert.assertTrue(formPage.isAccountCreatedVisible());
        formPage.clickContinue();

        Assert.assertTrue(home.isLoggedIn());

        // Go back to cart and checkout
        home.clickCart();
        cartPage.clickProceedToCheckout();

        CheckoutPage checkoutPage = new CheckoutPage(driver);
        Assert.assertTrue(checkoutPage.isAddressDetailsVisible());

        checkoutPage.enterComment("Please deliver between 9-5");
        checkoutPage.clickPlaceOrder();

        checkoutPage.fillPaymentDetails("TC14 User", "4111111111111111", "123", "12", "2026");
        checkoutPage.clickPayAndConfirm();

        Assert.assertTrue(checkoutPage.isOrderPlacedSuccessfully(),
            "Order success message not visible");

        // Cleanup
        home.clickDeleteAccount();
        Assert.assertTrue(formPage.isAccountDeletedVisible());
    }

    // ═══════════════════════════════════════════════════════════
    //  TC15: Place Order - Register before Checkout
    // ═══════════════════════════════════════════════════════════
    @Test(description = "TC15: Place Order - Register before Checkout")
    public void testCase15_placeOrder_registerBeforeCheckout() {
        navigateToHome();
        HomePage home = new HomePage(driver);

        // Register first
        String email = "tc15user" + System.currentTimeMillis() + "@test.com";
        home.clickSignupLogin();
        LoginSignupPage loginPage = new LoginSignupPage(driver);
        loginPage.signup("TC15 User", email);
        SignupFormPage formPage = new SignupFormPage(driver);
        formPage.fillCompleteForm("Pass123!");
        Assert.assertTrue(formPage.isAccountCreatedVisible());
        formPage.clickContinue();
        Assert.assertTrue(home.isLoggedIn());

        // Add product and checkout
        home.clickProducts();
        ProductsPage productsPage = new ProductsPage(driver);
        productsPage.hoverAndAddToCart(0);
        productsPage.clickViewCart();

        CartPage cartPage = new CartPage(driver);
        cartPage.clickProceedToCheckout();

        CheckoutPage checkoutPage = new CheckoutPage(driver);
        Assert.assertTrue(checkoutPage.isAddressDetailsVisible());
        checkoutPage.enterComment("Test order TC15");
        checkoutPage.clickPlaceOrder();

        checkoutPage.fillPaymentDetails("TC15 User", "4242424242424242", "456", "06", "2027");
        checkoutPage.clickPayAndConfirm();

        Assert.assertTrue(checkoutPage.isOrderPlacedSuccessfully());

        // Cleanup
        home.clickDeleteAccount();
        Assert.assertTrue(formPage.isAccountDeletedVisible());
    }

    // ═══════════════════════════════════════════════════════════
    //  TC17: Remove Products From Cart
    // ═══════════════════════════════════════════════════════════
    @Test(description = "TC17: Remove Products From Cart")
    public void testCase17_removeProductsFromCart() {
        navigateToHome();
        HomePage home = new HomePage(driver);
        Assert.assertTrue(home.isHomePageVisible());

        // Add a product
        home.clickProducts();
        ProductsPage productsPage = new ProductsPage(driver);
        productsPage.hoverAndAddToCart(0);
        productsPage.clickViewCart();

        CartPage cartPage = new CartPage(driver);
        Assert.assertTrue(cartPage.isCartPageDisplayed());
        int countBefore = cartPage.getCartItemCount();
        Assert.assertTrue(countBefore > 0, "Cart should have items");

        // Remove the product
        cartPage.removeItem(0);

        // Wait for removal animation
        try { Thread.sleep(2000); } catch (InterruptedException ignored) {}

        // Verify cart is empty or item count decreased
        Assert.assertTrue(cartPage.isCartEmpty() || cartPage.getCartItemCount() < countBefore,
            "Product was not removed from cart");
    }

    // ═══════════════════════════════════════════════════════════
    //  TC22: Add to cart from Recommended items
    // ═══════════════════════════════════════════════════════════
    @Test(description = "TC22: Add to cart from Recommended items")
    public void testCase22_addFromRecommendedItems() {
        navigateToHome();
        HomePage home = new HomePage(driver);

        Helpers.scrollToBottom(driver);
        Assert.assertTrue(home.isRecommendedItemsVisible(),
            "'RECOMMENDED ITEMS' not visible");

        home.clickAddToCartOnRecommended();

        // Click View Cart from modal
        try {
            Helpers.waitForClickable(driver,
                org.openqa.selenium.By.xpath("//u[contains(text(),'View Cart')]")).click();
        } catch (Exception e) {
            home.clickCart();
        }

        CartPage cartPage = new CartPage(driver);
        Assert.assertTrue(cartPage.getCartItemCount() > 0,
            "Recommended product not added to cart");
    }
}
