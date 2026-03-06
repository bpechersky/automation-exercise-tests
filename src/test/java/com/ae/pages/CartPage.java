package com.ae.pages;

import com.ae.utils.Helpers;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

/**
 * Page Object for the Cart page.
 */
public class CartPage {

    private final WebDriver driver;

    private final By cartItems           = By.cssSelector("#cart_info_table tbody tr");
    private final By productNames        = By.cssSelector(".cart_description h4 a");
    private final By productPrices       = By.cssSelector(".cart_price p");
    private final By productQuantities   = By.cssSelector(".cart_quantity button");
    private final By productTotals       = By.cssSelector(".cart_total .cart_total_price");
    private final By removeButtons       = By.cssSelector(".cart_quantity_delete a");
    private final By emptyCartMsg        = By.xpath("//*[contains(text(),'Cart is empty')]");
    private final By proceedToCheckout   = By.cssSelector(".check_out");
    private final By registerLoginLink   = By.xpath("//u[contains(text(),'Register / Login')]");

    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    public int getCartItemCount() {
        return driver.findElements(cartItems).size();
    }

    public List<WebElement> getProductNames() {
        return driver.findElements(productNames);
    }

    public List<WebElement> getProductPrices() {
        return driver.findElements(productPrices);
    }

    public List<WebElement> getProductQuantities() {
        return driver.findElements(productQuantities);
    }

    public String getQuantityForItem(int index) {
        List<WebElement> qtys = driver.findElements(productQuantities);
        return index < qtys.size() ? qtys.get(index).getText() : "0";
    }

    public void removeItem(int index) {
        List<WebElement> btns = driver.findElements(removeButtons);
        if (index < btns.size()) {
            btns.get(index).click();
        }
    }

    public boolean isCartEmpty() {
        return driver.findElements(emptyCartMsg).size() > 0;
    }

    public boolean isCartPageDisplayed() {
        return driver.getCurrentUrl().contains("view_cart");
    }

    public void clickProceedToCheckout() {
        Helpers.scrollToElement(driver, driver.findElement(proceedToCheckout));
        driver.findElement(proceedToCheckout).click();
    }

    public void clickRegisterLogin() {
        Helpers.waitForClickable(driver, By.xpath("//u[contains(text(),'Register / Login')]")).click();
    }
}
