package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AboutUsPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // --- Navbar Trigger ---
    private By aboutUsNavLink = By.linkText("About us");

    // --- About Us Modal Locators ---
    private By aboutModal = By.id("videoModal");
    private By modalTitle = By.id("videoModalLabel");
    private By videoContainer = By.id("example-video");
    private By bigPlayBtn = By.cssSelector("#example-video .vjs-big-play-button");
    private By playPauseControlBtn = By.cssSelector("#example-video .vjs-play-control");
    private By muteControlBtn = By.cssSelector("#example-video .vjs-mute-control");
    private By fullscreenControlBtn = By.cssSelector("#example-video .vjs-fullscreen-control");
    private By closeBtn = By.xpath("//div[@id='videoModal']//button[text()='Close']");
    private By topXCloseBtn = By.xpath("//div[@id='videoModal']//button[@class='close']");

    public AboutUsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // --- Actions & Verifications ---
    public void openAboutUsModal() {
        wait.until(ExpectedConditions.elementToBeClickable(aboutUsNavLink)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(aboutModal));
    }

    public boolean isModalDisplayed() {
        return driver.findElement(aboutModal).isDisplayed();
    }

    public String getModalTitle() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(modalTitle)).getText();
    }

    public boolean isVideoPlayerDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(videoContainer)).isDisplayed();
    }

    public void clickPlayVideo() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(videoContainer));
        WebElement bigBtn = driver.findElement(bigPlayBtn);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", bigBtn);
        wait.until(ExpectedConditions.attributeContains(videoContainer, "class", "vjs-playing"));
    }

    public void clickPlayPauseToggle() {
        WebElement btn = driver.findElement(playPauseControlBtn);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", btn);
    }

    public boolean isVideoPaused() {
        String classes = driver.findElement(videoContainer).getAttribute("class");
        return classes.contains("vjs-paused");
    }

    public void setVideoMuted(boolean mute) {
        ((JavascriptExecutor) driver).executeScript(
                "var player = videojs('example-video'); player.muted(arguments[0]);", mute);
    }

    public boolean isVideoMuted() {
        return (Boolean) ((JavascriptExecutor) driver).executeScript(
                "return videojs('example-video').muted();");
    }

    public void seekVideoTo(double seconds) {
        ((JavascriptExecutor) driver).executeScript(
                "videojs('example-video').currentTime(arguments[0]);", seconds);
    }

    public double getCurrentVideoTime() {
        Object time = ((JavascriptExecutor) driver).executeScript(
                "return videojs('example-video').currentTime();");
        return ((Number) time).doubleValue();
    }

    public void clickFullscreenToggle() {
        WebElement btn = driver.findElement(fullscreenControlBtn);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", btn);
    }

    public boolean isVideoFullscreen() {
        return (Boolean) ((JavascriptExecutor) driver).executeScript(
                "return videojs('example-video').isFullscreen();");
    }

    public boolean areVideoControlsPresent() {
        return driver.findElements(playPauseControlBtn).size() > 0
                && driver.findElements(muteControlBtn).size() > 0
                && driver.findElements(fullscreenControlBtn).size() > 0;
    }

    public boolean closeWithCloseButton() {
        wait.until(ExpectedConditions.elementToBeClickable(closeBtn)).click();
        return wait.until(ExpectedConditions.invisibilityOfElementLocated(aboutModal));
    }

    public boolean closeWithTopXIcon() {
        wait.until(ExpectedConditions.elementToBeClickable(topXCloseBtn)).click();
        return wait.until(ExpectedConditions.invisibilityOfElementLocated(aboutModal));
    }
}
