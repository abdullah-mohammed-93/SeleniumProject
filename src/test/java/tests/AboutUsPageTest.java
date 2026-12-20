package tests;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import pages.AboutUsPage;

public class AboutUsPageTest {

    WebDriver driver;
    AboutUsPage aboutUsPage;

    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://demoblaze.com");
        aboutUsPage = new AboutUsPage(driver);
    }

    @Test
    void testAboutUsModalOpensAndDisplaysTitleAndVideo() {
        aboutUsPage.openAboutUsModal();
        assertTrue(aboutUsPage.isModalDisplayed());
        assertEquals("About us", aboutUsPage.getModalTitle());
        assertTrue(aboutUsPage.isVideoPlayerDisplayed());
    }

    @Test
    void testVideoPlayerControlBarButtonsPresent() {
        aboutUsPage.openAboutUsModal();
        aboutUsPage.clickPlayVideo();
        assertTrue(aboutUsPage.areVideoControlsPresent());
    }

    @Test
    void testPlayAndPauseVideo() throws InterruptedException {
        aboutUsPage.openAboutUsModal();
        aboutUsPage.clickPlayVideo();
        assertFalse(aboutUsPage.isVideoPaused());

        // Let the video play for 3 seconds before pausing
        Thread.sleep(3000);

        aboutUsPage.clickPlayPauseToggle();
        assertTrue(aboutUsPage.isVideoPaused());
    }

    @Test
    void testMuteAndUnmuteVideo() throws InterruptedException {
        aboutUsPage.openAboutUsModal();
        aboutUsPage.clickPlayVideo();

        // Mute the video and wait 2 seconds
        aboutUsPage.setVideoMuted(true);
        assertTrue(aboutUsPage.isVideoMuted());
        Thread.sleep(2000);

        // Unmute the video
        aboutUsPage.setVideoMuted(false);
        assertFalse(aboutUsPage.isVideoMuted());
    }

    @Test
    void testForwardAndBackwardVideo() throws InterruptedException {
        aboutUsPage.openAboutUsModal();
        aboutUsPage.clickPlayVideo();

        // Forward video to 30 seconds and wait 2 seconds to observe
        aboutUsPage.seekVideoTo(30.0);
        Thread.sleep(2000);
        double timeAfterForward = aboutUsPage.getCurrentVideoTime();
        assertTrue(timeAfterForward >= 30.0, "Video time should advance to at least 30 seconds");

        // Backward (rewind) video to 15 seconds and wait 2 seconds to observe
        aboutUsPage.seekVideoTo(15.0);
        Thread.sleep(2000);
        double timeAfterBackward = aboutUsPage.getCurrentVideoTime();
        assertTrue(timeAfterBackward >= 15.0 && timeAfterBackward < timeAfterForward,
                "Video time should rewind back to ~15 seconds");
    }

    @Test
    void testFullscreenToggle() throws InterruptedException {
        aboutUsPage.openAboutUsModal();
        aboutUsPage.clickPlayVideo();

        // Enter fullscreen and wait 2 seconds so you can observe it
        aboutUsPage.clickFullscreenToggle();
        assertTrue(aboutUsPage.isVideoFullscreen());
        Thread.sleep(2000);

        // Exit fullscreen
        aboutUsPage.clickFullscreenToggle();
        assertFalse(aboutUsPage.isVideoFullscreen());
    }

    @Test
    void testCloseModalWithCloseButton() {
        aboutUsPage.openAboutUsModal();
        assertTrue(aboutUsPage.closeWithCloseButton());
    }

    @Test
    void testCloseModalWithTopXIcon() {
        aboutUsPage.openAboutUsModal();
        assertTrue(aboutUsPage.closeWithTopXIcon());
    }

    @AfterEach
    void tearDown() throws InterruptedException {
        Thread.sleep(5000);
        if (driver != null) {
            driver.quit();
        }
    }
}
