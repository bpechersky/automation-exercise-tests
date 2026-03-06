package com.ae.pages;

import com.ae.utils.Helpers;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

/**
 * Page Object for the AutomationExercise Home page.
 */
public class HomePage {

    private final WebDriver driver;

    // ─── Locators ───────────────────────────────────────────
    private final By signupLoginLink  = By.cssSelector("a[href='/login']");
    private final By logoutLink       = By.cssSelector("a[href='/logout']");
    private final By deleteAccountLink= By.cssSelector("a[href='/delete_account']");
    private final By contactUsLink    = By.cssSelector("a[href='/contact_us']");
    private final By productsLink     = By.cssSelector("a[href='/products']");
    private final By cartLink         = By.cssSelector("a[href='/view_cart']");
    private final By testCasesLink    = By.cssSelector("a[href='/test_cases']");
    private final By loggedInAs       = By.cssSelector("a:has(i.fa-user)");
    private final By slider           = By.id("slider");

    // Subscription (footer)
    private final By subscriptionHeading = By.xpath("//h2[contains(text(),'Subscription')]");
    private final By subscriptionEmail   = By.id("susbscribe_email");
    private final By subscriptionBtn     = By.id("subscribe");
    private final By subscriptionSuccess = By.id("success-subscribe");

    // Recommended items
    private final By recommendedHeading  = By.xpath("//h2[contains(text(),'recommended items')]");
    private final By recommendedAddToCart= By.cssSelector("#recommended-item-carousel .add-to-cart");

    // Scroll up arrow
    private final By scrollUpArrow = By.id("scrollUp");

    // Category sidebar
    private final By categoryPanel = By.id("accordian");

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    // ─── Actions ────────────────────────────────────────────

    public boolean isHomePageVisible() {
        return driver.findElements(slider).size() > 0 ||
               driver.getTitle().contains("Automation Exercise");
    }

    public void clickSignupLogin() {
        driver.findElement(signupLoginLink).click();
    }

    public void clickLogout() {
        driver.findElement(logoutLink).click();
    }

    public void clickDeleteAccount() {
        driver.findElement(deleteAccountLink).click();
    }

    public void clickContactUs() {
        driver.findElement(contactUsLink).click();
    }

    public void clickProducts() {
        driver.findElement(productsLink).click();
    }

    public void clickCart() {
        driver.findElement(cartLink).click();
    }

    public void clickTestCases() {
        driver.findElement(testCasesLink).click();
    }

    public String getLoggedInUsername() {
        return driver.findElement(loggedInAs).getText();
    }

    public boolean isLoggedIn() {
        return driver.findElements(loggedInAs).size() > 0 &&
               driver.findElement(loggedInAs).getText().contains("Logged in as");
    }

    // ─── Subscription ───────────────────────────────────────

    public boolean isSubscriptionVisible() {
        Helpers.scrollToBottom(driver);
        return Helpers.waitForVisible(driver, subscriptionHeading).isDisplayed();
    }

    public void enterSubscriptionEmail(String email) {
        WebElement input = driver.findElement(subscriptionEmail);
        input.clear();
        input.sendKeys(email);
    }

    public void clickSubscribeButton() {
        driver.findElement(subscriptionBtn).click();
    }

    public String getSubscriptionSuccessMessage() {
        return Helpers.waitForVisible(driver, subscriptionSuccess).getText();
    }

    // ─── Recommended Items ──────────────────────────────────

    public boolean isRecommendedItemsVisible() {
        Helpers.scrollToBottom(driver);
        return driver.findElements(recommendedHeading).size() > 0;
    }

    public void clickAddToCartOnRecommended() {
        var items = driver.findElements(recommendedAddToCart);
        if (!items.isEmpty()) {
            Helpers.jsClick(driver, items.get(0));
        }
    }

    // ─── Scroll ─────────────────────────────────────────────

    public void clickScrollUpArrow() {
        Helpers.waitForClickable(driver, scrollUpArrow).click();
    }

    public boolean isSliderTextVisible(String text) {
        try {
            Thread.sleep(1000); // Wait for scroll animation
        } catch (InterruptedException ignored) {}
        String pageSource = driver.getPageSource();
        return pageSource.contains(text);
    }

    // ─── Categories ─────────────────────────────────────────

    public boolean isCategorySidebarVisible() {
        return driver.findElements(categoryPanel).size() > 0;
    }

    public void clickCategory(String category) {
        driver.findElement(By.cssSelector("a[href='#" + category + "']")).click();
    }

    public void clickSubCategory(String subCategory) {
        Helpers.waitForClickable(driver,
            By.xpath("//div[@id='accordian']//a[contains(text(),'" + subCategory + "')]")).click();
    }
}
