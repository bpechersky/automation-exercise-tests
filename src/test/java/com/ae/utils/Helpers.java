package com.ae.utils;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Reusable helper methods for common Selenium actions.
 */
public class Helpers {

    private static final int DEFAULT_WAIT = 10;

    public static WebDriverWait getWait(WebDriver driver) {
        return new WebDriverWait(driver, Duration.ofSeconds(DEFAULT_WAIT));
    }

    public static WebDriverWait getWait(WebDriver driver, int seconds) {
        return new WebDriverWait(driver, Duration.ofSeconds(seconds));
    }

    /** Wait for element to be visible and return it */
    public static WebElement waitForVisible(WebDriver driver, By locator) {
        return getWait(driver).until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    /** Wait for element to be clickable and return it */
    public static WebElement waitForClickable(WebDriver driver, By locator) {
        return getWait(driver).until(ExpectedConditions.elementToBeClickable(locator));
    }

    /** Scroll to an element */
    public static void scrollToElement(WebDriver driver, WebElement element) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", element);
    }

    /** Scroll to bottom of page */
    public static void scrollToBottom(WebDriver driver) {
        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight);");
    }

    /** Scroll to top of page */
    public static void scrollToTop(WebDriver driver) {
        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, 0);");
    }

    /** Select dropdown by visible text */
    public static void selectByText(WebElement dropdown, String text) {
        new Select(dropdown).selectByVisibleText(text);
    }

    /** Hover over an element */
    public static void hoverOver(WebDriver driver, WebElement element) {
        new Actions(driver).moveToElement(element).perform();
    }

    /** Click via JavaScript (useful when regular click is intercepted) */
    public static void jsClick(WebDriver driver, WebElement element) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
    }

    /** Check if element is present on the page */
    public static boolean isElementPresent(WebDriver driver, By locator) {
        try {
            driver.findElement(locator);
            return true;
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    /** Accept alert if present */
    public static void acceptAlertIfPresent(WebDriver driver) {
        try {
            getWait(driver, 3).until(ExpectedConditions.alertIsPresent());
            driver.switchTo().alert().accept();
        } catch (TimeoutException ignored) {
        }
    }

    /** Dismiss Google ads overlay if present */
    public static void dismissAdsIfPresent(WebDriver driver) {
        try {
            // Close any ad iframes
            var frames = driver.findElements(By.cssSelector("iframe[id^='google_ads'], iframe[id^='aswift']"));
            if (!frames.isEmpty()) {
                driver.switchTo().frame(frames.get(0));
                var closeBtn = driver.findElements(By.id("dismiss-button"));
                if (!closeBtn.isEmpty()) closeBtn.get(0).click();
                driver.switchTo().defaultContent();
            }
        } catch (Exception ignored) {
        }
    }
}
