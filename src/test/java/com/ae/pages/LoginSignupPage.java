package com.ae.pages;

import com.ae.utils.Helpers;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page Object for the Login / Signup page.
 */
public class LoginSignupPage {

    private final WebDriver driver;

    // ─── Signup Locators ────────────────────────────────────
    private final By newUserSignupHeading = By.xpath("//h2[contains(text(),'New User Signup!')]");
    private final By signupNameInput      = By.cssSelector("input[data-qa='signup-name']");
    private final By signupEmailInput     = By.cssSelector("input[data-qa='signup-email']");
    private final By signupButton         = By.cssSelector("button[data-qa='signup-button']");
    private final By signupErrorMsg       = By.xpath("//p[contains(text(),'Email Address already exist!')]");

    // ─── Login Locators ─────────────────────────────────────
    private final By loginHeading       = By.xpath("//h2[contains(text(),'Login to your account')]");
    private final By loginEmailInput    = By.cssSelector("input[data-qa='login-email']");
    private final By loginPasswordInput = By.cssSelector("input[data-qa='login-password']");
    private final By loginButton        = By.cssSelector("button[data-qa='login-button']");
    private final By loginErrorMsg      = By.xpath("//p[contains(text(),'Your email or password is incorrect!')]");

    public LoginSignupPage(WebDriver driver) {
        this.driver = driver;
    }

    // ─── Signup Actions ─────────────────────────────────────

    public boolean isNewUserSignupVisible() {
        return driver.findElement(newUserSignupHeading).isDisplayed();
    }

    public void enterSignupName(String name) {
        driver.findElement(signupNameInput).sendKeys(name);
    }

    public void enterSignupEmail(String email) {
        driver.findElement(signupEmailInput).sendKeys(email);
    }

    public void clickSignupButton() {
        driver.findElement(signupButton).click();
    }

    public void signup(String name, String email) {
        enterSignupName(name);
        enterSignupEmail(email);
        clickSignupButton();
    }

    public boolean isSignupEmailExistsErrorVisible() {
        return driver.findElements(signupErrorMsg).size() > 0;
    }

    // ─── Login Actions ──────────────────────────────────────

    public boolean isLoginHeadingVisible() {
        return driver.findElement(loginHeading).isDisplayed();
    }

    public void enterLoginEmail(String email) {
        driver.findElement(loginEmailInput).sendKeys(email);
    }

    public void enterLoginPassword(String password) {
        driver.findElement(loginPasswordInput).sendKeys(password);
    }

    public void clickLoginButton() {
        driver.findElement(loginButton).click();
    }

    public void login(String email, String password) {
        enterLoginEmail(email);
        enterLoginPassword(password);
        clickLoginButton();
    }

    public boolean isLoginErrorVisible() {
        return driver.findElements(loginErrorMsg).size() > 0;
    }
}
