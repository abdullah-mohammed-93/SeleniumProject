package pages;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Navigation Bar

    private By homeButton = By.id("nava");
    private By contactButton = By.xpath(
        "//a[contains(@class,'nav-link') and normalize-space()='Contact']"
    );
    private By aboutButton = By.xpath(
        "//a[contains(@class,'nav-link') and normalize-space()='About us']"
    );

    private By cartButton = By.id("cartur");
    private By loginButton = By.id("login2");
    private By signUpButton = By.id("signin2");
    private By logoutButton = By.id("logout2");

    // Modals

    private By activeModal = By.cssSelector(".modal.show");

    // Contact Modal

    private By contactModal = By.id("exampleModal");
    private By contactEmail = By.id("recipient-email");
    private By contactName = By.id("recipient-name");
    private By contactMessage = By.id("message-text");

    private By sendMessageButton = By.xpath(
        "//div[@id='exampleModal']//button[normalize-space()='Send message']"
    );

    private By contactCloseButton = By.xpath(
        "//div[@id='exampleModal']//button[normalize-space()='Close']"
    );

    // About Modal

    private By aboutModal = By.id("videoModal");

    private By aboutCloseButton = By.xpath(
        "//div[@id='videoModal']//button[normalize-space()='Close']"
    );

    // Carousel

    private By carousel = By.id("carouselExampleIndicators");

    private By previousButton = By.cssSelector(
        "#carouselExampleIndicators .carousel-control-prev"
    );

    private By nextButton = By.cssSelector(
        "#carouselExampleIndicators .carousel-control-next"
    );

    private By activeBannerImage = By.cssSelector(
        "#carouselExampleIndicators .carousel-item.active img"
    );

    // Products

    private By productsContainer = By.id("tbodyid");

    private By productNames = By.cssSelector(
        "#tbodyid .card-title a"
    );

    private By firstProduct = By.cssSelector(
        "#tbodyid .card-title a"
    );

    // Categories

    private By laptopsCategory = By.xpath(
        "//a[@id='itemc' and normalize-space()='Laptops']"
    );

    private By monitorsCategory = By.xpath(
        "//a[@id='itemc' and normalize-space()='Monitors']"
    );

    private By phonesCategory = By.xpath(
        "//a[@id='itemc' and normalize-space()='Phones']"
    );

    public HomePage(WebDriver driver) {

        this.driver = driver;

        this.wait = new WebDriverWait(
            driver,
            Duration.ofSeconds(15)
        );
    }

    // Common Modal Handling

    private void waitForNoActiveModal() {

        wait.until(
            ExpectedConditions.invisibilityOfElementLocated(activeModal)
        );
    }

    // Navigation Methods

    public void clickHome() {

        waitForNoActiveModal();

        wait.until(
            ExpectedConditions.elementToBeClickable(homeButton)
        ).click();

        wait.until(
            ExpectedConditions.urlContains("demoblaze.com")
        );
    }

    public void clickContact() {

        waitForNoActiveModal();

        wait.until(
            ExpectedConditions.elementToBeClickable(contactButton)
        ).click();

        wait.until(
            ExpectedConditions.visibilityOfElementLocated(contactModal)
        );
    }

    public void clickAbout() {

        waitForNoActiveModal();

        wait.until(
            ExpectedConditions.elementToBeClickable(aboutButton)
        ).click();

        wait.until(
            ExpectedConditions.visibilityOfElementLocated(aboutModal)
        );
    }

    public void clickCart() {

        waitForNoActiveModal();

        wait.until(
            ExpectedConditions.elementToBeClickable(cartButton)
        ).click();

        wait.until(
            ExpectedConditions.urlContains("cart.html")
        );
    }

    public void clickLogin() {

        waitForNoActiveModal();

        wait.until(
            ExpectedConditions.elementToBeClickable(loginButton)
        ).click();
    }

    public void clickSignUp() {

        waitForNoActiveModal();

        wait.until(
            ExpectedConditions.elementToBeClickable(signUpButton)
        ).click();
    }

    public void clickLogout() {

        waitForNoActiveModal();

        wait.until(
            ExpectedConditions.elementToBeClickable(logoutButton)
        ).click();

        wait.until(
            ExpectedConditions.visibilityOfElementLocated(loginButton)
        );
    }

    public boolean isUserLoggedOut() {

        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(loginButton)
        ).isDisplayed();
    }

    // Contact Methods

    public void enterContactEmail(String email) {

        wait.until(
            ExpectedConditions.visibilityOfElementLocated(contactEmail)
        ).sendKeys(email);
    }

    public void enterContactName(String name) {

        wait.until(
            ExpectedConditions.visibilityOfElementLocated(contactName)
        ).sendKeys(name);
    }

    public void enterContactMessage(String message) {

        wait.until(
            ExpectedConditions.visibilityOfElementLocated(contactMessage)
        ).sendKeys(message);
    }

    public void sendContactMessage() {

        wait.until(
            ExpectedConditions.elementToBeClickable(sendMessageButton)
        ).click();
    }

    public String getContactAlertMessage() {

        Alert alert = wait.until(
            ExpectedConditions.alertIsPresent()
        );

        String message = alert.getText();

        alert.accept();

        return message;
    }

    public boolean isContactModalDisplayed() {

        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(contactModal)
        ).isDisplayed();
    }

    public void closeContact() {

        if (!driver.findElements(contactModal).isEmpty()
                && driver.findElement(contactModal).isDisplayed()) {

            wait.until(
                ExpectedConditions.elementToBeClickable(contactCloseButton)
            ).click();
        }

        wait.until(
            ExpectedConditions.invisibilityOfElementLocated(contactModal)
        );
    }

    // About Methods

    public boolean isAboutModalDisplayed() {

        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(aboutModal)
        ).isDisplayed();
    }

    public void closeAbout() {

        wait.until(
            ExpectedConditions.elementToBeClickable(aboutCloseButton)
        ).click();

        wait.until(
            ExpectedConditions.invisibilityOfElementLocated(aboutModal)
        );
    }

    // Carousel Methods

    public boolean isCarouselDisplayed() {

        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(carousel)
        ).isDisplayed();
    }

    public String getActiveBannerImage() {

        WebElement image = wait.until(
            ExpectedConditions.visibilityOfElementLocated(activeBannerImage)
        );

        return image.getAttribute("src");
    }

    public void clickNext() {

        wait.until(
            ExpectedConditions.elementToBeClickable(nextButton)
        ).click();
    }

    public void clickPrevious() {

        wait.until(
            ExpectedConditions.elementToBeClickable(previousButton)
        ).click();
    }

    // Products Methods

    public boolean isProductsContainerDisplayed() {

        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(productsContainer)
        ).isDisplayed();
    }

    public List<String> getProductNames() {

        List<WebElement> elements = wait.until(
            ExpectedConditions.visibilityOfAllElementsLocatedBy(productNames)
        );

        List<String> names = new ArrayList<>();

        for (WebElement element : elements) {
            names.add(element.getText());
        }

        return names;
    }

    public void clickFirstProduct() {

        wait.until(
            ExpectedConditions.elementToBeClickable(firstProduct)
        ).click();

        wait.until(
            ExpectedConditions.urlContains("prod.html")
        );
    }

    // Categories Methods

    private void selectCategory(By categoryLocator) {

        List<WebElement> oldProducts =
            driver.findElements(productNames);

        wait.until(
            ExpectedConditions.elementToBeClickable(categoryLocator)
        ).click();

        if (!oldProducts.isEmpty()) {

            wait.until(
                ExpectedConditions.stalenessOf(oldProducts.get(0))
            );
        }

        wait.until(
            ExpectedConditions.visibilityOfAllElementsLocatedBy(productNames)
        );
    }

    public void clickLaptopsCategory() {
        selectCategory(laptopsCategory);
    }

    public void clickMonitorsCategory() {
        selectCategory(monitorsCategory);
    }

    public void clickPhonesCategory() {
        selectCategory(phonesCategory);
    }

    // Other Verification Methods

    public String getPageTitle() {
        return driver.getTitle();
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}