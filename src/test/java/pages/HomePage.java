s
package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Locators
    private By signUpButton = By.id("signin2");
    private By loginButton = By.id("login2");
    private By cartButton = By.id("cartur");
    private By homeButton = By.id("nava");
    private By logoutButton = By.id("logout2");
    private By welcomeMessage = By.id("nameofuser");

    // Constructor
    public HomePage(WebDriver driver) {

        this.driver = driver;

        wait = new WebDriverWait(
            driver,
            Duration.ofSeconds(10)
        );
    }

    // Open Sign Up Window
    public void clickSignUp() {

        wait.until(
            ExpectedConditions.elementToBeClickable(signUpButton)
        ).click();
    }

    // Open Login Window
    public void clickLogin() {

        wait.until(
            ExpectedConditions.elementToBeClickable(loginButton)
        ).click();
    }

    // Open Cart Page
    public void clickCart() {

        wait.until(
            ExpectedConditions.elementToBeClickable(cartButton)
        ).click();
    }

    // Return to Home Page
    public void clickHome() {

        wait.until(
            ExpectedConditions.elementToBeClickable(homeButton)
        ).click();
    }

    // Logout
    public void clickLogout() {

        wait.until(
            ExpectedConditions.elementToBeClickable(logoutButton)
        ).click();
    }

    // Get Welcome Message
    public String getWelcomeMessage() {

        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(welcomeMessage)
        ).getText();
    }

    // Get Page Title
    public String getPageTitle() {

        return driver.getTitle();
    }
}
