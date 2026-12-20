package tests;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.Duration;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import pages.CartPage;

public class CartPageTest {

    WebDriver driver;
    CartPage cartPage;

    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.demoblaze.com/cart.html");
        cartPage = new CartPage(driver);
    }

    // Helper method to add a product and open cart.html
    private void addProductToCart(String productName) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.get("https://demoblaze.com");
        wait.until(ExpectedConditions.elementToBeClickable(By.linkText(productName))).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Add to cart"))).click();
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        alert.accept();
        driver.get("https://www.demoblaze.com/cart.html");
    }

    // --- ORIGINAL 5 TEST CASES ---

    @Test
    void testCartTableAndTotalElements() {
        assertTrue(cartPage.areCartTableElementsDisplayed());
        assertTrue(cartPage.isPlaceOrderButtonReady());
    }

    @Test
    void testAddAndDeleteProductFromCart() {
        addProductToCart("Samsung galaxy s6");

        assertTrue(cartPage.isProductInCart("Samsung galaxy s6"));
        int totalBeforeDelete = Integer.parseInt(cartPage.getTotalPrice());
        assertTrue(totalBeforeDelete >= 360);

        assertTrue(cartPage.deleteProductFromCart("Samsung galaxy s6"));
    }

    @Test
    void testPlaceOrderModalFieldsAndCloseButton() {
        cartPage.openPlaceOrderModal();
        assertEquals("Place order", cartPage.getOrderModalTitle());
        assertTrue(cartPage.areOrderModalFieldsDisplayed());
        cartPage.closePlaceOrderModal();
    }

    @Test
    void testPlaceOrderValidationWithEmptyFields() {
        cartPage.openPlaceOrderModal();
        cartPage.clickPurchase();
        assertEquals("Please fill out Name and Creditcard.", cartPage.acceptValidationAlert());
    }

    @Test
    void testCompletePurchaseFlow() {
        cartPage.openPlaceOrderModal();
        cartPage.fillOrderForm("Ahmed Ali", "Egypt", "Asyut", "4111222233334444", "12", "2028");
        cartPage.clickPurchase();
        assertTrue(cartPage.getConfirmationAndAccept().contains("Thank you for your purchase!"));
    }

    // --- 5 NEW TEST CASES ---

    @Test
    void testProductImageAndPriceColumnsInCart() {
        addProductToCart("Nokia lumia 1520");

        assertTrue(cartPage.isProductImageDisplayed("Nokia lumia 1520"));
        assertEquals("820", cartPage.getProductPriceInTable("Nokia lumia 1520"));

        // Clean up item
        cartPage.deleteProductFromCart("Nokia lumia 1520");
    }

    @Test
    void testPlaceOrderModalDisplaysMatchingTotal() {
        addProductToCart("Samsung galaxy s6");

        String cartTotal = cartPage.getTotalPrice();
        cartPage.openPlaceOrderModal();
        assertTrue(cartPage.getOrderModalTotalText().contains(cartTotal));
        cartPage.closePlaceOrderModal();

        // Clean up item
        cartPage.deleteProductFromCart("Samsung galaxy s6");
    }

    @Test
    void testClosePlaceOrderModalWithTopXIcon() {
        cartPage.openPlaceOrderModal();
        assertEquals("Place order", cartPage.getOrderModalTitle());
        cartPage.closePlaceOrderModalWithTopX();
    }

    @Test
    void testPlaceOrderValidationWithOnlyNameFilled() {
        cartPage.openPlaceOrderModal();
        cartPage.fillOrderForm("Ahmed Ali", "", "", "", "", "");
        cartPage.clickPurchase();
        assertEquals("Please fill out Name and Creditcard.", cartPage.acceptValidationAlert());
    }

    @Test
    void testPlaceOrderValidationWithOnlyCreditCardFilled() {
        cartPage.openPlaceOrderModal();
        cartPage.fillOrderForm("", "", "", "4111222233334444", "", "");
        cartPage.clickPurchase();
        assertEquals("Please fill out Name and Creditcard.", cartPage.acceptValidationAlert());
    }

    @AfterEach
    void tearDown() throws InterruptedException {
        Thread.sleep(10000); // 10-second delay before closing the browser
        if (driver != null) {
            driver.quit();
        }
    }
}
