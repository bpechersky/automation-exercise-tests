package com.ae.utils;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;

/**
 * Base class for all UI tests.
 * Sets up and tears down ChromeDriver for each test method.
 */
public class BaseTest {

    protected WebDriver driver;
    public static final String BASE_URL = "https://automationexercise.com";

    // Shared test user credentials (pre-registered or registered in TC1)
    public static final String TEST_USER_NAME     = "TestUser";
    public static final String TEST_USER_EMAIL    = "testae" + System.currentTimeMillis() + "@test.com";
    public static final String TEST_USER_PASSWORD = "Test@12345";

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();

        // ─── Block ads (the #1 issue with AutomationExercise) ───
        // Use Chrome's built-in ad blocker
        options.addArguments("--disable-popup-blocking");
        options.addArguments("--disable-notifications");
        options.addArguments("--disable-infobars");
        options.addArguments("--disable-extensions-except=");
        options.addArguments("--disable-component-update");
        options.addArguments("--start-maximized");

        // Block ad-serving domains at the network level
        options.addArguments("--host-resolver-rules=" +
            "MAP googleads.g.doubleclick.net 127.0.0.1," +
            "MAP pagead2.googlesyndication.com 127.0.0.1," +
            "MAP tpc.googlesyndication.com 127.0.0.1," +
            "MAP adservice.google.com 127.0.0.1," +
            "MAP ads.google.com 127.0.0.1," +
            "MAP google-analytics.com 127.0.0.1," +
            "MAP www.googletagservices.com 127.0.0.1," +
            "MAP cdn.taboola.com 127.0.0.1," +
            "MAP static.doubleclick.net 127.0.0.1," +
            "MAP securepubads.g.doubleclick.net 127.0.0.1");

        // Uncomment for headless mode (CI/CD):
        // options.addArguments("--headless=new");

        driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    /** Navigate to home page and handle potential consent dialogs */
    protected void navigateToHome() {
        driver.get(BASE_URL);
    }
}
