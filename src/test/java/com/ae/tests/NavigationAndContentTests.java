package com.ae.tests;

import com.ae.pages.*;
import com.ae.utils.BaseTest;
import com.ae.utils.Helpers;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Test Cases 6-11, 21, 25-26: Contact Us, Test Cases page, Products,
 * Search, Subscription, Reviews, and Scroll functionality.
 */
public class NavigationAndContentTests extends BaseTest {

    // ═══════════════════════════════════════════════════════════
    //  TC6: Contact Us Form
    // ═══════════════════════════════════════════════════════════
    @Test(description = "TC6: Contact Us Form")
    public void testCase6_contactUsForm() {
        navigateToHome();
        HomePage home = new HomePage(driver);
        Assert.assertTrue(home.isHomePageVisible());

        home.clickContactUs();
        ContactUsPage contactPage = new ContactUsPage(driver);
        Assert.assertTrue(contactPage.isGetInTouchVisible(), "'GET IN TOUCH' not visible");

        contactPage.fillContactForm("Test User", "test@example.com",
            "Test Subject", "This is a test message from Selenium automation.");

        contactPage.clickSubmit();
        Helpers.acceptAlertIfPresent(driver);

        Assert.assertTrue(contactPage.isSuccessMessageVisible(),
            "Success message not visible after form submission");

        contactPage.clickHome();
        Assert.assertTrue(home.isHomePageVisible(), "Not back on home page");
    }

    // ═══════════════════════════════════════════════════════════
    //  TC7: Verify Test Cases Page
    // ═══════════════════════════════════════════════════════════
    @Test(description = "TC7: Verify Test Cases Page")
    public void testCase7_verifyTestCasesPage() {
        navigateToHome();
        HomePage home = new HomePage(driver);
        Assert.assertTrue(home.isHomePageVisible());

        home.clickTestCases();
        Assert.assertTrue(driver.getCurrentUrl().contains("test_cases"),
            "Not navigated to test cases page");
    }

    // ═══════════════════════════════════════════════════════════
    //  TC8: Verify All Products and product detail page
    // ═══════════════════════════════════════════════════════════
    @Test(description = "TC8: Verify All Products and product detail")
    public void testCase8_verifyProductsAndDetail() {
        navigateToHome();
        HomePage home = new HomePage(driver);
        Assert.assertTrue(home.isHomePageVisible());

        home.clickProducts();
        ProductsPage productsPage = new ProductsPage(driver);
        Assert.assertTrue(productsPage.isAllProductsPageVisible(),
            "'ALL PRODUCTS' page not visible");
        Assert.assertTrue(productsPage.getProductCount() > 0,
            "Products list is empty");

        productsPage.clickViewFirstProduct();
        Assert.assertTrue(productsPage.isProductDetailVisible(),
            "Product detail page not loaded");
        Assert.assertTrue(productsPage.isProductInfoComplete(),
            "Product info incomplete (missing name/category/price/availability/condition/brand)");
    }

    // ═══════════════════════════════════════════════════════════
    //  TC9: Search Product
    // ═══════════════════════════════════════════════════════════
    @Test(description = "TC9: Search Product")
    public void testCase9_searchProduct() {
        navigateToHome();
        HomePage home = new HomePage(driver);
        Assert.assertTrue(home.isHomePageVisible());

        home.clickProducts();
        ProductsPage productsPage = new ProductsPage(driver);
        Assert.assertTrue(productsPage.isAllProductsPageVisible());

        productsPage.searchProduct("Top");
        Assert.assertTrue(productsPage.isSearchedProductsVisible(),
            "'SEARCHED PRODUCTS' heading not visible");
        Assert.assertTrue(productsPage.getProductCount() > 0,
            "No products found matching search");
    }

    // ═══════════════════════════════════════════════════════════
    //  TC10: Verify Subscription in home page
    // ═══════════════════════════════════════════════════════════
    @Test(description = "TC10: Verify Subscription on home page")
    public void testCase10_subscriptionHomePage() {
        navigateToHome();
        HomePage home = new HomePage(driver);
        Assert.assertTrue(home.isHomePageVisible());

        Assert.assertTrue(home.isSubscriptionVisible(), "'SUBSCRIPTION' text not visible");

        home.enterSubscriptionEmail("sub_test" + System.currentTimeMillis() + "@test.com");
        home.clickSubscribeButton();

        String msg = home.getSubscriptionSuccessMessage();
        Assert.assertTrue(msg.contains("You have been successfully subscribed"),
            "Subscription success message not shown");
    }

    // ═══════════════════════════════════════════════════════════
    //  TC11: Verify Subscription in Cart page
    // ═══════════════════════════════════════════════════════════
    @Test(description = "TC11: Verify Subscription on cart page")
    public void testCase11_subscriptionCartPage() {
        navigateToHome();
        HomePage home = new HomePage(driver);
        Assert.assertTrue(home.isHomePageVisible());

        home.clickCart();
        Assert.assertTrue(home.isSubscriptionVisible(), "'SUBSCRIPTION' text not visible on cart page");

        home.enterSubscriptionEmail("sub_cart" + System.currentTimeMillis() + "@test.com");
        home.clickSubscribeButton();

        String msg = home.getSubscriptionSuccessMessage();
        Assert.assertTrue(msg.contains("You have been successfully subscribed"),
            "Subscription success message not shown on cart page");
    }

    // ═══════════════════════════════════════════════════════════
    //  TC21: Add review on product
    // ═══════════════════════════════════════════════════════════
    @Test(description = "TC21: Add review on product")
    public void testCase21_addReviewOnProduct() {
        navigateToHome();
        HomePage home = new HomePage(driver);
        home.clickProducts();

        ProductsPage productsPage = new ProductsPage(driver);
        Assert.assertTrue(productsPage.isAllProductsPageVisible());

        productsPage.clickViewFirstProduct();
        Assert.assertTrue(productsPage.isWriteReviewVisible(),
            "'Write Your Review' not visible");

        productsPage.submitReview("Reviewer", "reviewer@test.com",
            "Great product! Highly recommend for testing purposes.");
        Assert.assertTrue(productsPage.isReviewSuccessVisible(),
            "'Thank you for your review.' not visible");
    }

    // ═══════════════════════════════════════════════════════════
    //  TC25: Verify Scroll Up using 'Arrow' button and Scroll Down
    // ═══════════════════════════════════════════════════════════
    @Test(description = "TC25: Scroll Up with arrow button and Scroll Down")
    public void testCase25_scrollUpWithArrowButton() {
        navigateToHome();
        HomePage home = new HomePage(driver);
        Assert.assertTrue(home.isHomePageVisible());

        Helpers.scrollToBottom(driver);
        Assert.assertTrue(home.isSubscriptionVisible(), "'SUBSCRIPTION' not visible at bottom");

        home.clickScrollUpArrow();
        Assert.assertTrue(home.isSliderTextVisible("Full-Fledged practice website for Automation Engineers"),
            "Slider text not visible after scroll up");
    }

    // ═══════════════════════════════════════════════════════════
    //  TC26: Verify Scroll Up without 'Arrow' button and Scroll Down
    // ═══════════════════════════════════════════════════════════
    @Test(description = "TC26: Scroll Up without arrow button")
    public void testCase26_scrollUpWithoutArrowButton() {
        navigateToHome();
        HomePage home = new HomePage(driver);
        Assert.assertTrue(home.isHomePageVisible());

        Helpers.scrollToBottom(driver);
        Assert.assertTrue(home.isSubscriptionVisible(), "'SUBSCRIPTION' not visible at bottom");

        Helpers.scrollToTop(driver);
        Assert.assertTrue(home.isSliderTextVisible("Full-Fledged practice website for Automation Engineers"),
            "Slider text not visible after scroll up");
    }
}
