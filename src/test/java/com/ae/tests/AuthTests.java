package com.ae.tests;

import com.ae.pages.*;
import com.ae.utils.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Test Cases 1-5: User Registration, Login, Logout, and error scenarios.
 * Maps to AutomationExercise.com official test cases.
 */
public class AuthTests extends BaseTest {

    // ═══════════════════════════════════════════════════════════
    //  TC1: Register User
    // ═══════════════════════════════════════════════════════════
    @Test(description = "TC1: Register User - full signup flow")
    public void testCase1_registerUser() {
        navigateToHome();
        HomePage home = new HomePage(driver);
        Assert.assertTrue(home.isHomePageVisible(), "Home page not visible");

        home.clickSignupLogin();
        LoginSignupPage loginPage = new LoginSignupPage(driver);
        Assert.assertTrue(loginPage.isNewUserSignupVisible(), "'New User Signup!' not visible");

        String email = "tc1user" + System.currentTimeMillis() + "@test.com";
        loginPage.signup("TC1 User", email);

        SignupFormPage formPage = new SignupFormPage(driver);
        Assert.assertTrue(formPage.isEnterAccountInfoVisible(), "'ENTER ACCOUNT INFORMATION' not visible");

        formPage.fillCompleteForm("Pass123!");

        Assert.assertTrue(formPage.isAccountCreatedVisible(), "'ACCOUNT CREATED!' not visible");
        formPage.clickContinue();

        Assert.assertTrue(home.isLoggedIn(), "'Logged in as' not visible");

        home.clickDeleteAccount();
        Assert.assertTrue(formPage.isAccountDeletedVisible(), "'ACCOUNT DELETED!' not visible");
    }

    // ═══════════════════════════════════════════════════════════
    //  TC2: Login User with correct email and password
    // ═══════════════════════════════════════════════════════════
    @Test(description = "TC2: Login with correct credentials")
    public void testCase2_loginCorrectCredentials() {
        // First register a user
        String email = "tc2user" + System.currentTimeMillis() + "@test.com";
        registerTestUser("TC2 User", email, "Pass123!");

        // Now login
        navigateToHome();
        HomePage home = new HomePage(driver);
        Assert.assertTrue(home.isHomePageVisible());

        home.clickSignupLogin();
        LoginSignupPage loginPage = new LoginSignupPage(driver);
        Assert.assertTrue(loginPage.isLoginHeadingVisible(), "'Login to your account' not visible");

        loginPage.login(email, "Pass123!");
        Assert.assertTrue(home.isLoggedIn(), "'Logged in as' not visible");

        // Cleanup
        home.clickDeleteAccount();
        SignupFormPage formPage = new SignupFormPage(driver);
        Assert.assertTrue(formPage.isAccountDeletedVisible(), "'ACCOUNT DELETED!' not visible");
    }

    // ═══════════════════════════════════════════════════════════
    //  TC3: Login User with incorrect email and password
    // ═══════════════════════════════════════════════════════════
    @Test(description = "TC3: Login with incorrect credentials")
    public void testCase3_loginIncorrectCredentials() {
        navigateToHome();
        HomePage home = new HomePage(driver);
        Assert.assertTrue(home.isHomePageVisible());

        home.clickSignupLogin();
        LoginSignupPage loginPage = new LoginSignupPage(driver);
        Assert.assertTrue(loginPage.isLoginHeadingVisible());

        loginPage.login("invalid@fake.com", "wrongpassword");
        Assert.assertTrue(loginPage.isLoginErrorVisible(),
            "'Your email or password is incorrect!' not visible");
    }

    // ═══════════════════════════════════════════════════════════
    //  TC4: Logout User
    // ═══════════════════════════════════════════════════════════
    @Test(description = "TC4: Logout User")
    public void testCase4_logoutUser() {
        String email = "tc4user" + System.currentTimeMillis() + "@test.com";
        registerTestUser("TC4 User", email, "Pass123!");

        navigateToHome();
        HomePage home = new HomePage(driver);
        home.clickSignupLogin();

        LoginSignupPage loginPage = new LoginSignupPage(driver);
        loginPage.login(email, "Pass123!");
        Assert.assertTrue(home.isLoggedIn());

        home.clickLogout();
        Assert.assertTrue(driver.getCurrentUrl().contains("/login"),
            "User not navigated to login page after logout");

        // Cleanup: login and delete
        loginPage.login(email, "Pass123!");
        home.clickDeleteAccount();
    }

    // ═══════════════════════════════════════════════════════════
    //  TC5: Register User with existing email
    // ═══════════════════════════════════════════════════════════
    @Test(description = "TC5: Register with existing email")
    public void testCase5_registerExistingEmail() {
        String email = "tc5user" + System.currentTimeMillis() + "@test.com";
        registerTestUser("TC5 User", email, "Pass123!");

        navigateToHome();
        HomePage home = new HomePage(driver);
        Assert.assertTrue(home.isHomePageVisible());

        home.clickSignupLogin();
        LoginSignupPage loginPage = new LoginSignupPage(driver);
        Assert.assertTrue(loginPage.isNewUserSignupVisible());

        loginPage.signup("TC5 User", email);
        Assert.assertTrue(loginPage.isSignupEmailExistsErrorVisible(),
            "'Email Address already exist!' not visible");

        // Cleanup
        navigateToHome();
        home.clickSignupLogin();
        loginPage.login(email, "Pass123!");
        home.clickDeleteAccount();
    }

    // ─── Helper: Register a user via the UI ─────────────────

    private void registerTestUser(String name, String email, String password) {
        navigateToHome();
        HomePage home = new HomePage(driver);
        home.clickSignupLogin();
        LoginSignupPage loginPage = new LoginSignupPage(driver);
        loginPage.signup(name, email);
        SignupFormPage formPage = new SignupFormPage(driver);
        formPage.fillCompleteForm(password);
        formPage.clickContinue();
        // Logout to get back to neutral state
        home.clickLogout();
    }
}
