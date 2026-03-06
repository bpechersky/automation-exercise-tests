package com.ae.pages;

import com.ae.utils.Helpers;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

/**
 * Page Object for the Products page and Product Detail page.
 */
public class ProductsPage {

    private final WebDriver driver;

    // ─── Products List Page ─────────────────────────────────
    private final By allProductsHeading  = By.xpath("//h2[contains(text(),'All Products')]");
    private final By searchedProductsH   = By.xpath("//h2[contains(text(),'Searched Products')]");
    private final By productsList        = By.cssSelector(".features_items .col-sm-4");
    private final By firstViewProduct    = By.xpath("(//a[contains(text(),'View Product')])[1]");
    private final By searchInput         = By.id("search_product");
    private final By searchButton        = By.id("submit_search");

    // ─── Product Detail Page ────────────────────────────────
    private final By productName         = By.cssSelector(".product-information h2");
    private final By productCategory     = By.xpath("//p[contains(text(),'Category')]");
    private final By productPrice        = By.cssSelector(".product-information span span");
    private final By productAvailability = By.xpath("//p[contains(text(),'Availability')]");
    private final By productCondition    = By.xpath("//p[contains(text(),'Condition')]");
    private final By productBrand        = By.xpath("//p[contains(text(),'Brand')]");
    private final By quantityInput       = By.id("quantity");
    private final By addToCartBtn        = By.cssSelector("button.cart");

    // ─── Add to cart overlay ────────────────────────────────
    private final By addToCartOverlay    = By.cssSelector(".productinfo .add-to-cart");
    private final By continueShoppingBtn = By.cssSelector("button.close-modal");
    private final By viewCartLink        = By.xpath("//u[contains(text(),'View Cart')]");

    // ─── Write Review ───────────────────────────────────────
    private final By writeReviewHeading  = By.xpath("//*[contains(text(),'Write Your Review')]");
    private final By reviewNameInput     = By.id("name");
    private final By reviewEmailInput    = By.id("email");
    private final By reviewTextarea      = By.id("review");
    private final By reviewSubmitBtn     = By.id("button-review");
    private final By reviewSuccessMsg    = By.xpath("//span[contains(text(),'Thank you for your review')]");

    // ─── Brands sidebar ─────────────────────────────────────
    private final By brandsPanel         = By.cssSelector(".brands_products");
    private final By brandLinks          = By.cssSelector(".brands_products .brands-name a");

    public ProductsPage(WebDriver driver) {
        this.driver = driver;
    }

    // ─── Products List Actions ──────────────────────────────

    public boolean isAllProductsPageVisible() {
        return driver.findElements(allProductsHeading).size() > 0;
    }

    public boolean isSearchedProductsVisible() {
        return driver.findElements(searchedProductsH).size() > 0;
    }

    public int getProductCount() {
        return driver.findElements(productsList).size();
    }

    public void clickViewFirstProduct() {
        Helpers.scrollToElement(driver, driver.findElement(firstViewProduct));
        driver.findElement(firstViewProduct).click();
    }

    public void searchProduct(String productName) {
        driver.findElement(searchInput).sendKeys(productName);
        driver.findElement(searchButton).click();
    }

    // ─── Product Detail Actions ─────────────────────────────

    public boolean isProductDetailVisible() {
        return driver.findElements(productName).size() > 0 &&
               driver.findElements(productPrice).size() > 0;
    }

    public String getProductName() {
        return driver.findElement(productName).getText();
    }

    public boolean isProductInfoComplete() {
        // Check that key product info elements exist on the detail page
        String pageSource = driver.getPageSource();
        boolean hasCategory     = pageSource.contains("Category");
        boolean hasPrice        = driver.findElements(productPrice).size() > 0 ||
                                  pageSource.contains("Rs.");
        boolean hasAvailability = pageSource.contains("Availability");
        boolean hasCondition    = pageSource.contains("Condition");
        boolean hasBrand        = pageSource.contains("Brand");

        return hasCategory && hasPrice && hasAvailability && hasCondition && hasBrand;
    }

    public void setQuantity(int qty) {
        WebElement input = driver.findElement(quantityInput);
        input.clear();
        input.sendKeys(String.valueOf(qty));
    }

    public void clickAddToCart() {
        driver.findElement(addToCartBtn).click();
    }

    // ─── Add to Cart (from list) ────────────────────────────

    public void hoverAndAddToCart(int productIndex) {
        List<WebElement> products = driver.findElements(productsList);
        if (productIndex < products.size()) {
            WebElement product = products.get(productIndex);
            Helpers.scrollToElement(driver, product);
            Helpers.hoverOver(driver, product);
            WebElement addBtn = product.findElement(By.cssSelector(".add-to-cart"));
            Helpers.waitForClickable(driver, By.cssSelector(".productinfo .add-to-cart"));
            addBtn.click();
        }
    }

    public void clickContinueShopping() {
        Helpers.waitForClickable(driver, By.cssSelector("button.close-modal")).click();
    }

    public void clickViewCart() {
        Helpers.waitForClickable(driver, By.xpath("//u[contains(text(),'View Cart')]")).click();
    }

    // ─── Write Review ───────────────────────────────────────

    public boolean isWriteReviewVisible() {
        Helpers.scrollToElement(driver, driver.findElement(writeReviewHeading));
        return driver.findElement(writeReviewHeading).isDisplayed();
    }

    public void submitReview(String name, String email, String review) {
        driver.findElement(reviewNameInput).sendKeys(name);
        driver.findElement(reviewEmailInput).sendKeys(email);
        driver.findElement(reviewTextarea).sendKeys(review);
        driver.findElement(reviewSubmitBtn).click();
    }

    public boolean isReviewSuccessVisible() {
        return Helpers.waitForVisible(driver, By.xpath("//span[contains(text(),'Thank you for your review')]")).isDisplayed();
    }

    // ─── Brands ─────────────────────────────────────────────

    public boolean isBrandsSidebarVisible() {
        return driver.findElements(brandsPanel).size() > 0;
    }

    public void clickBrand(int index) {
        List<WebElement> brands = driver.findElements(brandLinks);
        if (index < brands.size()) {
            Helpers.jsClick(driver, brands.get(index));
        }
    }
}
