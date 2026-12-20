
package tests;

import base.BaseTest;
import pages.HomePage;
import pages.SignUpPage;

import org.junit.jupiter.api.Test;

public class SignUpTests extends BaseTest {

    @Test
    public void testSignUpWindowOpens() {

        HomePage homePage = new HomePage(driver);

        SignUpPage signUpPage = new SignUpPage(driver);

        homePage.clickSignUp();

        signUpPage.enterUsername("TestUser123");

        signUpPage.enterPassword("TestPassword123");

    }
}
