package com.ae.tests;

import com.ae.pages.*;
import com.ae.utils.BaseTest;
import com.ae.utils.Helpers;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Test Cases 18-19: View Category Products and Brand Products.
 */
public class CategoryAndBrandTests extends BaseTest {

    // ═══════════════════════════════════════════════════════════
    //  TC18: View Category Products
    // ═══════════════════════════════════════════════════════════
    @Test(description = "TC18: View Category Products")
    public void testCase18_viewCategoryProducts() {
        navigateToHome();
        HomePage home = new HomePage(driver);

        Assert.assertTrue(home.isCategorySidebarVisible(),
            "Categories not visible on left sidebar");

        // Click Women category
        home.clickCategory("Women");
        // Click a sub-category
        home.clickSubCategory("Dress");

        // Verify category page
        Assert.assertTrue(
            driver.getPageSource().contains("WOMEN") ||
            driver.getCurrentUrl().contains("category_products"),
            "Category page not displayed");

        // Click on Men sub-category
        home.clickCategory("Men");
        home.clickSubCategory("Tshirts");

        Assert.assertTrue(
            driver.getPageSource().contains("MEN") ||
            driver.getCurrentUrl().contains("category_products"),
            "Men category page not displayed");
    }

    // ═══════════════════════════════════════════════════════════
    //  TC19: View & Cart Brand Products
    // ═══════════════════════════════════════════════════════════
    @Test(description = "TC19: View & Cart Brand Products")
    public void testCase19_viewBrandProducts() {
        navigateToHome();
        HomePage home = new HomePage(driver);
        home.clickProducts();

        ProductsPage productsPage = new ProductsPage(driver);
        Assert.assertTrue(productsPage.isBrandsSidebarVisible(),
            "Brands not visible on left sidebar");

        // Click first brand
        productsPage.clickBrand(0);

        // Verify brand page loaded with products
        Assert.assertTrue(
            driver.getPageSource().contains("BRAND") ||
            driver.getCurrentUrl().contains("brand_products"),
            "Brand products page not displayed");
        Assert.assertTrue(productsPage.getProductCount() > 0,
            "No brand products displayed");

        // Click on a different brand
        productsPage.clickBrand(1);
        Assert.assertTrue(productsPage.getProductCount() > 0,
            "Second brand products not displayed");
    }
}
