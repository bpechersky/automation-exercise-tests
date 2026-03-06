package com.ae.pages;

import com.ae.utils.Helpers;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page Object for the Contact Us page.
 */
public class ContactUsPage {

    private final WebDriver driver;

    private final By getInTouchHeading = By.xpath("//h2[contains(text(),'Get In Touch')]");
    private final By nameInput         = By.cssSelector("input[data-qa='name']");
    private final By emailInput        = By.cssSelector("input[data-qa='email']");
    private final By subjectInput      = By.cssSelector("input[data-qa='subject']");
    private final By messageInput      = By.cssSelector("textarea[data-qa='message']");
    private final By uploadFileInput   = By.name("upload_file");
    private final By submitButton      = By.cssSelector("input[data-qa='submit-button']");
    private final By successMessage    = By.cssSelector(".contact-form .alert-success");
    private final By homeButton        = By.cssSelector(".btn-success");

    public ContactUsPage(WebDriver driver) {
        this.driver = driver;
    }

    public boolean isGetInTouchVisible() {
        return driver.findElement(getInTouchHeading).isDisplayed();
    }

    public void fillContactForm(String name, String email, String subject, String message) {
        driver.findElement(nameInput).sendKeys(name);
        driver.findElement(emailInput).sendKeys(email);
        driver.findElement(subjectInput).sendKeys(subject);
        driver.findElement(messageInput).sendKeys(message);
    }

    public void uploadFile(String filePath) {
        driver.findElement(uploadFileInput).sendKeys(filePath);
    }

    public void clickSubmit() {
        driver.findElement(submitButton).click();
    }

    public boolean isSuccessMessageVisible() {
        return Helpers.waitForVisible(driver, By.cssSelector(".contact-form .alert-success")).isDisplayed();
    }

    public String getSuccessMessage() {
        return driver.findElement(successMessage).getText();
    }

    public void clickHome() {
        driver.findElement(homeButton).click();
    }
}
