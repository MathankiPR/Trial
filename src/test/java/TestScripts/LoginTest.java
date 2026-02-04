package TestScripts;

import base.BaseClass;
import Pom.LoginPage;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;

public class LoginTest extends BaseClass {

    private LoginPage loginPage;

    @BeforeClass
    public void setup() {
        driver = startBrowser();
        loginPage = new LoginPage(driver);
    }

    @Test
    public void verifyLoginSuccessful() {

        loginPage.enterUserName("mathanki@gmail.com");
        loginPage.enterPassword("12345678");
        loginPage.clickLogin();

        String actualUser = loginPage.getLoggedUserName();
        System.out.println("User displayed on UI: " + actualUser);

        Assert.assertTrue(actualUser.contains("Logged in as"),
                "Login failed! Username not visible on UI.");
    }

    @AfterClass
    public void teardown() {
        closeBrowser();
    }
}
