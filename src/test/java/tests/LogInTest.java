package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import utilis.BaseClass;

public class LogInTest extends BaseClass {

    @Test
    public void TC_001_validLogin() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.clickSignIn();
        loginPage.selectUsername("demouser");
        loginPage.selectPassword("testingisfun99");
        loginPage.clickLogin();

        Assert.assertTrue(loginPage.isLoginSuccessful(),
                "Login should succeed with valid credentials");
    }

    @Test
    public void TC_002_invalidLogin() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.clickSignIn();

        // Create new username and password
        loginPage.enterAndCreateUsername("Mona");
        loginPage.enterAndCreatePassword("Mona@123");

        loginPage.clickLogin();

        Assert.assertEquals(
        	    loginPage.getErrorMessage1(),
        	    "Invalid Username"
        	);
    }

    @Test
    public void TC_003_emptyCredentials() {

        LoginPage loginPage = new LoginPage(driver);

        loginPage.clickSignIn();

        // Do not touch username/password

        loginPage.clickLogin();

        Assert.assertEquals(
            loginPage.getErrorMessage(),
            "Invalid Username"
        );
    }
}
