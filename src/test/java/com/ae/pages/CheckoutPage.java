package com.ae.pages;

import com.ae.utils.Helpers;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page Object for the Checkout and Payment pages.
 */
public class CheckoutPage {

    private final WebDriver driver;

    // ─── Checkout Page ──────────────────────────────────────
    private final By addressDetails    = By.id("address_delivery");
    private final By reviewOrderArea   = By.id("cart_info");
    private final By commentTextArea   = By.cssSelector("textarea.form-control");
    private final By placeOrderBtn     = By.cssSelector("a.check_out");

    // ─── Payment Page ───────────────────────────────────────
    private final By nameOnCardInput   = By.cssSelector("input[data-qa='name-on-card']");
    private final By cardNumberInput   = By.cssSelector("input[data-qa='card-number']");
    private final By cvcInput          = By.cssSelector("input[data-qa='cvc']");
    private final By expiryMonthInput  = By.cssSelector("input[data-qa='expiry-month']");
    private final By expiryYearInput   = By.cssSelector("input[data-qa='expiry-year']");
    private final By payConfirmBtn     = By.cssSelector("button[data-qa='pay-button']");

    // ─── Order Confirmation ─────────────────────────────────
    private final By orderPlacedMsg    = By.cssSelector("h2[data-qa='order-placed']"); // possibly
    private final By orderSuccessText  = By.xpath("//*[contains(text(),'Your order has been placed successfully')]");
    private final By downloadInvoice   = By.cssSelector(".btn-default.check_out");
    private final By continueBtn       = By.cssSelector("a[data-qa='continue-button']");

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
    }

    // ─── Checkout Verification ──────────────────────────────

    public boolean isAddressDetailsVisible() {
        return driver.findElements(addressDetails).size() > 0;
    }

    public boolean isReviewOrderVisible() {
        return driver.findElements(reviewOrderArea).size() > 0;
    }

    public String getDeliveryAddressText() {
        return driver.findElement(addressDetails).getText();
    }

    public void enterComment(String comment) {
        driver.findElement(commentTextArea).sendKeys(comment);
    }

    public void clickPlaceOrder() {
        Helpers.scrollToElement(driver, driver.findElement(placeOrderBtn));
        driver.findElement(placeOrderBtn).click();
    }

    // ─── Payment ────────────────────────────────────────────

    public void fillPaymentDetails(String nameOnCard, String cardNumber,
                                   String cvc, String expiryMonth, String expiryYear) {
        driver.findElement(nameOnCardInput).sendKeys(nameOnCard);
        driver.findElement(cardNumberInput).sendKeys(cardNumber);
        driver.findElement(cvcInput).sendKeys(cvc);
        driver.findElement(expiryMonthInput).sendKeys(expiryMonth);
        driver.findElement(expiryYearInput).sendKeys(expiryYear);
    }

    public void clickPayAndConfirm() {
        driver.findElement(payConfirmBtn).click();
    }

    // ─── Order Confirmation ─────────────────────────────────

    public boolean isOrderPlacedSuccessfully() {
        return driver.findElements(orderSuccessText).size() > 0 ||
               driver.getPageSource().contains("placed successfully") ||
               driver.getPageSource().contains("Congratulations");
    }

    public void clickDownloadInvoice() {
        driver.findElement(downloadInvoice).click();
    }

    public void clickContinue() {
        driver.findElement(continueBtn).click();
    }
}
