package pages;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SignUpPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By usernameField = By.id("sign-username");
    private By passwordField = By.id("sign-password");

    private By signUpButton = By.xpath(
        "//div[@id='signInModal']//button[normalize-space()='Sign up']"
    );

    private By signUpModal = By.id("signInModal");

    private By closeButton = By.xpath(
        "//div[@id='signInModal']//button[normalize-space()='Close']"
    );

    public SignUpPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void enterUsername(String username) {
        wait.until(
            ExpectedConditions.visibilityOfElementLocated(usernameField)
        ).clear();

        driver.findElement(usernameField).sendKeys(username);
    }

    public void enterPassword(String password) {
        wait.until(
            ExpectedConditions.visibilityOfElementLocated(passwordField)
        ).clear();

        driver.findElement(passwordField).sendKeys(password);
    }

    public void clickSignUp() {
        wait.until(
            ExpectedConditions.elementToBeClickable(signUpButton)
        ).click();
    }

    public String getSignUpAlertMessage() {
        Alert alert = wait.until(
            ExpectedConditions.alertIsPresent()
        );

        String message = alert.getText();
        alert.accept();

        return message;
    }

    public void closeSignUp() {

        // If the modal is already closed, do not click Close again.
        if (driver.findElements(signUpModal).isEmpty()) {
            return;
        }

        boolean modalVisible =
            driver.findElement(signUpModal).isDisplayed();

        if (modalVisible) {

            wait.until(
                ExpectedConditions.elementToBeClickable(closeButton)
            ).click();
        }

        wait.until(
            ExpectedConditions.invisibilityOfElementLocated(signUpModal)
        );
    }
}