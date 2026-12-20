package pages;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By usernameField = By.id("loginusername");
    private By passwordField = By.id("loginpassword");

    private By loginButton = By.xpath(
        "//div[@id='logInModal']//button[normalize-space()='Log in']"
    );

    private By closeButton = By.xpath(
        "//div[@id='logInModal']//button[normalize-space()='Close']"
    );

    private By loginModal = By.id("logInModal");

    private By welcomeUser = By.id("nameofuser");

    public LoginPage(WebDriver driver) {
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

    public void clickLogin() {
        wait.until(
            ExpectedConditions.elementToBeClickable(loginButton)
        ).click();
    }

    public boolean isUserLoggedIn() {
        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(welcomeUser)
        ).isDisplayed();
    }

    public String getWelcomeMessage() {
        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(welcomeUser)
        ).getText();
    }

    public String getLoginAlertMessage() {
        Alert alert = wait.until(
            ExpectedConditions.alertIsPresent()
        );

        String message = alert.getText();
        alert.accept();

        return message;
    }

    public void closeLogin() {

        if (driver.findElements(loginModal).isEmpty()) {
            return;
        }

        if (driver.findElement(loginModal).isDisplayed()) {

            wait.until(
                ExpectedConditions.elementToBeClickable(closeButton)
            ).click();
        }

        wait.until(
            ExpectedConditions.invisibilityOfElementLocated(loginModal)
        );
    }
}