package com.ae.pages;

import com.ae.utils.Helpers;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

/**
 * Page Object for the account information / signup form
 * (the page after clicking Signup).
 */
public class SignupFormPage {

    private final WebDriver driver;

    // ─── Locators ───────────────────────────────────────────
    private final By enterAccountInfoHeading = By.xpath("//*[contains(text(),'Enter Account Information')]");
    private final By titleMr       = By.id("id_gender1");
    private final By titleMrs      = By.id("id_gender2");
    private final By nameInput     = By.id("name");
    private final By passwordInput = By.id("password");
    private final By daySelect     = By.id("days");
    private final By monthSelect   = By.id("months");
    private final By yearSelect    = By.id("years");
    private final By newsletterCb  = By.id("newsletter");
    private final By specialOfferCb= By.id("optin");
    private final By firstNameInput   = By.id("first_name");
    private final By lastNameInput    = By.id("last_name");
    private final By companyInput     = By.id("company");
    private final By address1Input    = By.id("address1");
    private final By address2Input    = By.id("address2");
    private final By countrySelect    = By.id("country");
    private final By stateInput       = By.id("state");
    private final By cityInput        = By.id("city");
    private final By zipcodeInput     = By.id("zipcode");
    private final By mobileInput      = By.id("mobile_number");
    private final By createAccountBtn = By.cssSelector("button[data-qa='create-account']");

    // Account created page
    private final By accountCreatedMsg = By.cssSelector("h2[data-qa='account-created']");
    private final By continueBtn       = By.cssSelector("a[data-qa='continue-button']");

    // Account deleted page
    private final By accountDeletedMsg = By.cssSelector("h2[data-qa='account-deleted']");

    public SignupFormPage(WebDriver driver) {
        this.driver = driver;
    }

    // ─── Verifications ──────────────────────────────────────

    public boolean isEnterAccountInfoVisible() {
        return driver.findElements(enterAccountInfoHeading).size() > 0;
    }

    public boolean isAccountCreatedVisible() {
        return driver.findElements(accountCreatedMsg).size() > 0;
    }

    public boolean isAccountDeletedVisible() {
        return driver.findElements(accountDeletedMsg).size() > 0;
    }

    // ─── Fill Form ──────────────────────────────────────────

    public void selectTitle(String title) {
        if ("Mr".equalsIgnoreCase(title)) driver.findElement(titleMr).click();
        else driver.findElement(titleMrs).click();
    }

    public void fillAccountInfo(String password, String day, String month, String year) {
        driver.findElement(passwordInput).clear();
        driver.findElement(passwordInput).sendKeys(password);
        Helpers.selectByText(driver.findElement(daySelect), day);
        Helpers.selectByText(driver.findElement(monthSelect), month);
        Helpers.selectByText(driver.findElement(yearSelect), year);
    }

    public void checkNewsletter() {
        WebElement cb = driver.findElement(newsletterCb);
        if (!cb.isSelected()) cb.click();
    }

    public void checkSpecialOffers() {
        WebElement cb = driver.findElement(specialOfferCb);
        if (!cb.isSelected()) cb.click();
    }

    public void fillAddressInfo(String firstName, String lastName, String company,
                                String address1, String address2, String country,
                                String state, String city, String zipcode, String mobile) {
        driver.findElement(firstNameInput).sendKeys(firstName);
        driver.findElement(lastNameInput).sendKeys(lastName);
        driver.findElement(companyInput).sendKeys(company);
        driver.findElement(address1Input).sendKeys(address1);
        driver.findElement(address2Input).sendKeys(address2);
        Helpers.selectByText(driver.findElement(countrySelect), country);
        driver.findElement(stateInput).sendKeys(state);
        driver.findElement(cityInput).sendKeys(city);
        driver.findElement(zipcodeInput).sendKeys(zipcode);
        driver.findElement(mobileInput).sendKeys(mobile);
    }

    public void clickCreateAccount() {
        Helpers.scrollToElement(driver, driver.findElement(createAccountBtn));
        driver.findElement(createAccountBtn).click();
    }

    public void clickContinue() {
        driver.findElement(continueBtn).click();
    }

    /** Convenience method: fill entire signup form with defaults */
    public void fillCompleteForm(String password) {
        selectTitle("Mr");
        fillAccountInfo(password, "15", "June", "1990");
        checkNewsletter();
        checkSpecialOffers();
        fillAddressInfo(
            "John", "Doe", "TestCorp",
            "123 Test Street", "Apt 4B", "United States",
            "California", "Los Angeles", "90001", "5551234567"
        );
        clickCreateAccount();
    }
}
