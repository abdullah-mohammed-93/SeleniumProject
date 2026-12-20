package pages;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CartPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // --- Cart Table & Total Locators ---
    private By productsHeading = By.xpath("//h2[text()='Products']");
    private By picHeader = By.xpath("//th[text()='Pic']");
    private By titleHeader = By.xpath("//th[text()='Title']");
    private By priceHeader = By.xpath("//th[text()='Price']");
    private By deleteHeader = By.xpath("//th[text()='x']");
    private By totalHeading = By.xpath("//h2[text()='Total']");
    private By totalPrice = By.id("totalp");
    private By placeOrderBtn = By.xpath("//button[text()='Place Order']");

    // --- Place Order Modal Locators ---
    private By orderModal = By.id("orderModal");
    private By orderModalTitle = By.id("orderModalLabel");
    private By modalTotalLabel = By.id("totalm");
    private By nameInput = By.id("name");
    private By countryInput = By.id("country");
    private By cityInput = By.id("city");
    private By cardInput = By.id("card");
    private By monthInput = By.id("month");
    private By yearInput = By.id("year");
    private By purchaseBtn = By.xpath("//button[text()='Purchase']");
    private By closeModalBtn = By.xpath("//div[@id='orderModal']//button[text()='Close']");
    private By closeModalTopXBtn = By.xpath("//div[@id='orderModal']//button[@class='close']");

    // --- Confirmation Popup Locators ---
    private By sweetAlertBox = By.cssSelector(".sweet-alert");
    private By sweetAlertOkBtn = By.xpath("//button[text()='OK']");

    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // --- Cart Table Verifications & Actions ---
    public boolean areCartTableElementsDisplayed() {
        return driver.findElement(productsHeading).isDisplayed()
                && driver.findElement(picHeader).isDisplayed()
                && driver.findElement(titleHeader).isDisplayed()
                && driver.findElement(priceHeader).isDisplayed()
                && driver.findElement(deleteHeader).isDisplayed()
                && driver.findElement(totalHeading).isDisplayed();
    }

    public boolean isPlaceOrderButtonReady() {
        WebElement btn = driver.findElement(placeOrderBtn);
        return btn.isDisplayed() && btn.isEnabled();
    }

    public boolean isProductInCart(String productName) {
        By specificProductRow = By.xpath("//tr[@class='success' and contains(.,'" + productName + "')]");
        WebElement row = wait.until(ExpectedConditions.visibilityOfElementLocated(specificProductRow));
        return row.isDisplayed();
    }

    public boolean isProductImageDisplayed(String productName) {
        By imgLocator = By.xpath("//tr[@class='success' and contains(.,'" + productName + "')]//img");
        WebElement img = wait.until(ExpectedConditions.visibilityOfElementLocated(imgLocator));
        return img.isDisplayed();
    }

    public String getProductPriceInTable(String productName) {
        By priceCell = By.xpath("//tr[@class='success' and contains(.,'" + productName + "')]/td[3]");
        return wait.until(ExpectedConditions.visibilityOfElementLocated(priceCell)).getText();
    }

    public String getTotalPrice() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(totalPrice)).getText();
    }

    public boolean deleteProductFromCart(String productName) {
        By specificProductRow = By.xpath("//tr[@class='success' and contains(.,'" + productName + "')]");
        WebElement row = wait.until(ExpectedConditions.visibilityOfElementLocated(specificProductRow));
        row.findElement(By.linkText("Delete")).click();
        return wait.until(ExpectedConditions.invisibilityOf(row));
    }

    // --- Place Order Modal Actions ---
    public void openPlaceOrderModal() {
        driver.findElement(placeOrderBtn).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(orderModal));
    }

    public String getOrderModalTitle() {
        return driver.findElement(orderModalTitle).getText();
    }

    public String getOrderModalTotalText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(modalTotalLabel)).getText();
    }

    public boolean areOrderModalFieldsDisplayed() {
        return driver.findElement(modalTotalLabel).isDisplayed()
                && driver.findElement(nameInput).isDisplayed()
                && driver.findElement(countryInput).isDisplayed()
                && driver.findElement(cityInput).isDisplayed()
                && driver.findElement(cardInput).isDisplayed()
                && driver.findElement(monthInput).isDisplayed()
                && driver.findElement(yearInput).isDisplayed();
    }

    public void closePlaceOrderModal() {
        driver.findElement(closeModalBtn).click();
        wait.until(ExpectedConditions.invisibilityOfElementLocated(orderModal));
    }

    public void closePlaceOrderModalWithTopX() {
        driver.findElement(closeModalTopXBtn).click();
        wait.until(ExpectedConditions.invisibilityOfElementLocated(orderModal));
    }

    public void fillOrderForm(String name, String country, String city, String card, String month, String year) {
        driver.findElement(nameInput).sendKeys(name);
        driver.findElement(countryInput).sendKeys(country);
        driver.findElement(cityInput).sendKeys(city);
        driver.findElement(cardInput).sendKeys(card);
        driver.findElement(monthInput).sendKeys(month);
        driver.findElement(yearInput).sendKeys(year);
    }

    public void clickPurchase() {
        driver.findElement(purchaseBtn).click();
    }

    public String acceptValidationAlert() {
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        String text = alert.getText();
        alert.accept();
        return text;
    }

    public String getConfirmationAndAccept() {
        WebElement confirmation = wait.until(ExpectedConditions.visibilityOfElementLocated(sweetAlertBox));
        String message = confirmation.getText();
        driver.findElement(sweetAlertOkBtn).click();
        return message;
    }
}
