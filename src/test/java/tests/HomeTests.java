package tests;

import java.time.Duration;
import java.util.List;
import java.util.UUID;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.MethodOrderer.OrderAnnotation;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.AfterAll;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import pages.HomePage;
import pages.LoginPage;
import pages.SignUpPage;

import static org.junit.jupiter.api.Assertions.*;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@TestMethodOrder(OrderAnnotation.class)

public class HomeTests {

    protected WebDriver driver;
    protected WebDriverWait wait;

    private String baseUrl = "https://www.demoblaze.com/";

    private static String username =
        "user_" + UUID.randomUUID().toString().substring(0, 8);

    private static String password = "Test@12345";

    // Setup

    @BeforeAll
    public void setUp() {

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.manage().timeouts()
              .pageLoadTimeout(Duration.ofSeconds(30));

        wait = new WebDriverWait(
            driver,
            Duration.ofSeconds(15)
        );

        driver.get(baseUrl);
    }

    // Delay After Each Test

    private void waitForResult() {

        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    // Print Products

    private void printProducts(List<String> products) {

        System.out.println("------------------------------");

        for (String product : products) {
            System.out.println("Product: " + product);
        }

        System.out.println("------------------------------");
    }

    // Test 1: Sign Up

    @Test
    @Order(1)
    public void testSignUp() {

        HomePage homePage = new HomePage(driver);
        SignUpPage signUpPage = new SignUpPage(driver);

        homePage.clickSignUp();

        signUpPage.enterUsername(username);
        signUpPage.enterPassword(password);

        signUpPage.clickSignUp();

        String alertMessage =
            signUpPage.getSignUpAlertMessage();

        assertTrue(
            alertMessage.toLowerCase().contains("successful"),
            "Sign Up Failed: " + alertMessage
        );

        signUpPage.closeSignUp();

        waitForResult();
    }

    // Test 2: Login

    @Test
    @Order(2)
    public void testLogin() {

        HomePage homePage = new HomePage(driver);
        LoginPage loginPage = new LoginPage(driver);

        homePage.clickLogin();

        loginPage.enterUsername(username);
        loginPage.enterPassword(password);

        loginPage.clickLogin();

        assertTrue(
            loginPage.isUserLoggedIn(),
            "Login Failed"
        );

        assertTrue(
            loginPage.getWelcomeMessage().contains(username),
            "Welcome message does not contain username"
        );

        waitForResult();
    }

    // Test 3: Return To Home

    @Test
    @Order(3)
    public void testReturnToHome() {

        HomePage homePage = new HomePage(driver);

        homePage.clickHome();

        assertEquals(
            "STORE",
            homePage.getPageTitle()
        );

        waitForResult();
    }

    // Test 4: Contact

    @Test
    @Order(4)
    public void testContact() {

        HomePage homePage = new HomePage(driver);

        homePage.clickContact();

        assertTrue(
            homePage.isContactModalDisplayed()
        );

        homePage.enterContactEmail("test@example.com");

        homePage.enterContactName("Test User");

        homePage.enterContactMessage(
            "This is an automated test message."
        );

        homePage.sendContactMessage();

        String alertMessage =
            homePage.getContactAlertMessage();

        assertTrue(
            alertMessage.contains("Thanks for the message"),
            "Contact Failed: " + alertMessage
        );

        homePage.closeContact();

        waitForResult();
    }

    // Test 5: About Us

    @Test
    @Order(5)
    public void testAboutUs() {

        HomePage homePage = new HomePage(driver);

        homePage.clickAbout();

        assertTrue(
            homePage.isAboutModalDisplayed()
        );

        waitForResult();

        homePage.closeAbout();

        waitForResult();
    }

    // Test 6: Next Banner

    @Test
    @Order(6)
    public void testNextBanner() {

        HomePage homePage = new HomePage(driver);

        assertTrue(
            homePage.isCarouselDisplayed()
        );

        String firstBanner =
            homePage.getActiveBannerImage();

        homePage.clickNext();

        wait.until(
            d -> !homePage.getActiveBannerImage()
                          .equals(firstBanner)
        );

        String secondBanner =
            homePage.getActiveBannerImage();

        assertNotEquals(
            firstBanner,
            secondBanner
        );

        waitForResult();
    }

    // Test 7: Previous Banner

    @Test
    @Order(7)
    public void testPreviousBanner() {

        HomePage homePage = new HomePage(driver);

        assertTrue(
            homePage.isCarouselDisplayed()
        );

        String firstBanner =
            homePage.getActiveBannerImage();

        homePage.clickPrevious();

        wait.until(
            d -> !homePage.getActiveBannerImage()
                          .equals(firstBanner)
        );

        String previousBanner =
            homePage.getActiveBannerImage();

        assertNotEquals(
            firstBanner,
            previousBanner
        );

        waitForResult();
    }

    // Test 8: Laptops Category

    @Test
    @Order(8)
    public void testLaptopsCategory() {

        HomePage homePage = new HomePage(driver);

        homePage.clickLaptopsCategory();

        assertTrue(
            homePage.isProductsContainerDisplayed()
        );

        List<String> products =
            homePage.getProductNames();

        assertFalse(
            products.isEmpty(),
            "No Laptops Products Found"
        );

        System.out.println("LAPTOPS CATEGORY");

        printProducts(products);

        waitForResult();
    }

    // Test 9: Monitors Category

    @Test
    @Order(9)
    public void testMonitorsCategory() {

        HomePage homePage = new HomePage(driver);

        homePage.clickMonitorsCategory();

        assertTrue(
            homePage.isProductsContainerDisplayed()
        );

        List<String> products =
            homePage.getProductNames();

        assertFalse(
            products.isEmpty(),
            "No Monitors Products Found"
        );

        System.out.println("MONITORS CATEGORY");

        printProducts(products);

        waitForResult();
    }

    // Test 10: Phones Category

    @Test
    @Order(10)
    public void testPhonesCategory() {

        HomePage homePage = new HomePage(driver);

        homePage.clickPhonesCategory();

        assertTrue(
            homePage.isProductsContainerDisplayed()
        );

        List<String> products =
            homePage.getProductNames();

        assertFalse(
            products.isEmpty(),
            "No Phones Products Found"
        );

        System.out.println("PHONES CATEGORY");

        printProducts(products);

        waitForResult();
    }

    // Test 11: Open Cart

    @Test
    @Order(11)
    public void testOpenCart() {

        HomePage homePage = new HomePage(driver);

        homePage.clickCart();

        assertTrue(
            homePage.getCurrentUrl().contains("cart.html"),
            "Cart Page Was Not Opened"
        );

        System.out.println("Cart Page Opened Successfully");

        waitForResult();
    }

    // Test 12: Return Home From Cart

    @Test
    @Order(12)
    public void testReturnHomeFromCart() {

        HomePage homePage = new HomePage(driver);

        homePage.clickHome();

        assertTrue(
            homePage.getCurrentUrl().contains("index.html")
                || homePage.getCurrentUrl().equals(
                    "https://www.demoblaze.com/"
                ),
            "Could Not Return To Home Page"
        );

        System.out.println("Returned To Home From Cart");

        waitForResult();
    }

    // Test 13: Open One Product

    @Test
    @Order(13)
    public void testOpenProduct() {

        HomePage homePage = new HomePage(driver);

        assertTrue(
            homePage.isProductsContainerDisplayed()
        );

        List<String> products =
            homePage.getProductNames();

        assertFalse(
            products.isEmpty(),
            "No Product Available To Open"
        );

        System.out.println(
            "Opening Product: " + products.get(0)
        );

        homePage.clickFirstProduct();

        assertTrue(
            homePage.getCurrentUrl().contains("prod.html"),
            "Product Details Page Was Not Opened"
        );

        waitForResult();
    }

    // Test 14: Return Home From Product

    @Test
    @Order(14)
    public void testReturnHomeFromProduct() {

        HomePage homePage = new HomePage(driver);

        homePage.clickHome();

        assertTrue(
            homePage.getCurrentUrl().contains("index.html")
                || homePage.getCurrentUrl().equals(
                    "https://www.demoblaze.com/"
                ),
            "Could Not Return To Home From Product"
        );

        System.out.println("Returned To Home From Product");

        waitForResult();
    }

    // Test 15: Logout - Last Test

    @Test
    @Order(15)
    public void testLogout() {

        HomePage homePage = new HomePage(driver);

        homePage.clickLogout();

        assertTrue(
            homePage.isUserLoggedOut(),
            "Logout Failed"
        );

        System.out.println("Logout Successful");

        waitForResult();
    }

    // Tear Down

    @AfterAll
    public void tearDown() {

        try {
            Thread.sleep(10000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        if (driver != null) {
            driver.quit();
        }
    }
}