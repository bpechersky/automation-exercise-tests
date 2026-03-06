# AutomationExercise.com - Selenium UI Test Suite

A comprehensive Selenium WebDriver + TestNG test automation suite using the **Page Object Model (POM)** pattern for [AutomationExercise.com](https://automationexercise.com).

## Test Cases Covered (22 of 26 official test cases)

| TC# | Test Case | Class |
|-----|-----------|-------|
| 1 | Register User | AuthTests |
| 2 | Login with correct credentials | AuthTests |
| 3 | Login with incorrect credentials | AuthTests |
| 4 | Logout User | AuthTests |
| 5 | Register with existing email | AuthTests |
| 6 | Contact Us Form | NavigationAndContentTests |
| 7 | Verify Test Cases Page | NavigationAndContentTests |
| 8 | Verify All Products & detail page | NavigationAndContentTests |
| 9 | Search Product | NavigationAndContentTests |
| 10 | Subscription on home page | NavigationAndContentTests |
| 11 | Subscription on cart page | NavigationAndContentTests |
| 12 | Add Products in Cart | CartAndCheckoutTests |
| 13 | Verify Product quantity in Cart | CartAndCheckoutTests |
| 14 | Place Order: Register while Checkout | CartAndCheckoutTests |
| 15 | Place Order: Register before Checkout | CartAndCheckoutTests |
| 17 | Remove Products From Cart | CartAndCheckoutTests |
| 18 | View Category Products | CategoryAndBrandTests |
| 19 | View & Cart Brand Products | CategoryAndBrandTests |
| 21 | Add review on product | NavigationAndContentTests |
| 22 | Add to cart from Recommended items | CartAndCheckoutTests |
| 25 | Scroll Up with Arrow button | NavigationAndContentTests |
| 26 | Scroll Up without Arrow button | NavigationAndContentTests |

> TC16, TC20, TC23, TC24 are variations of TC14/TC15 and can be added similarly.

## Prerequisites

- **Java 17+** (`java -version`)
- **Maven 3.8+** (`mvn -version`)
- **Google Chrome** installed

No need to download ChromeDriver — **WebDriverManager** handles it automatically.

## How to Run

```bash
# Run all tests
mvn clean test

# Run a specific test class
mvn clean test -Dtest=AuthTests

# Run a specific test case
mvn clean test -Dtest=AuthTests#testCase1_registerUser

# Run headless (no browser window)
# Uncomment the headless line in BaseTest.java, then:
mvn clean test
```

## Project Structure

```
automation-exercise-tests/
├── pom.xml
├── README.md
└── src/test/
    ├── java/com/ae/
    │   ├── pages/                          # Page Object classes
    │   │   ├── HomePage.java               # Nav, subscription, scroll, categories
    │   │   ├── LoginSignupPage.java        # Login & signup forms
    │   │   ├── SignupFormPage.java          # Account creation form
    │   │   ├── ProductsPage.java           # Products list, detail, search, reviews
    │   │   ├── CartPage.java               # Cart items, remove, proceed to checkout
    │   │   ├── ContactUsPage.java          # Contact form
    │   │   └── CheckoutPage.java           # Address, payment, order confirmation
    │   ├── tests/                          # Test classes
    │   │   ├── AuthTests.java              # TC1-TC5
    │   │   ├── NavigationAndContentTests.java  # TC6-TC11, TC21, TC25-TC26
    │   │   ├── CartAndCheckoutTests.java   # TC12-TC15, TC17, TC22
    │   │   └── CategoryAndBrandTests.java  # TC18-TC19
    │   └── utils/                          # Utilities
    │       ├── BaseTest.java               # WebDriver setup/teardown
    │       └── Helpers.java                # Wait, scroll, click helpers
    └── resources/
        └── testng.xml                      # Suite configuration
```

## Design Patterns Used

- **Page Object Model (POM):** Each page has its own class with locators and actions separated from test logic.
- **BaseTest pattern:** Common setup/teardown in one place, all tests extend it.
- **Helpers utility:** Reusable methods (waits, scroll, JS click, hover) to keep page objects clean.
- **Data isolation:** Each test creates unique users with timestamp-based emails, so tests don't interfere with each other.
- **Self-cleanup:** Tests that register users also delete them afterward.

## Known Notes

- **Ads:** AutomationExercise.com shows Google Ads that can occasionally interfere with clicks. The suite includes ad-dismissal helpers, but if tests fail sporadically, try running Chrome with an ad blocker extension.
- **Flakiness:** Some tests involve hover actions and modals that can be timing-sensitive. The Helpers class uses explicit waits to mitigate this.

## Adding More Tests

To add remaining test cases (TC16, TC20, TC23, TC24), follow the same pattern:
1. Reuse existing Page Objects
2. Create test methods in the appropriate test class
3. Use timestamp-based emails for data isolation
4. Clean up test data at the end
