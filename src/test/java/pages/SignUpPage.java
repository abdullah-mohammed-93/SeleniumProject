
package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SignUpPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Locators
    private By usernameField = By.id("sign-username");
    private By passwordField = By.id("sign-password");
    private By signUpButton = By.xpath("//button[text()='Sign up']");
    private By closeButton = By.xpath(
        "//div[@id='signInModal']//button[text()='Close']"
    );

    // Constructor
    public SignUpPage(WebDriver driver) {

        this.driver = driver;

        wait = new WebDriverWait(
            driver,
            Duration.ofSeconds(10)
        );
    }

    // Enter Username
    public void enterUsername(String username) {

        wait.until(
            ExpectedConditions.visibilityOfElementLocated(usernameField)
        ).sendKeys(username);
    }

    // Enter Password
    public void enterPassword(String password) {

        wait.until(
            ExpectedConditions.visibilityOfElementLocated(passwordField)
        ).sendKeys(password);
    }

    // Click Sign Up
    public void clickSignUp() {

        wait.until(
            ExpectedConditions.elementToBeClickable(signUpButton)
        ).click();
    }

    // Close Sign Up Window
    public void closeSignUp() {

        wait.until(
            ExpectedConditions.elementToBeClickable(closeButton)
        ).click();
    }
}
