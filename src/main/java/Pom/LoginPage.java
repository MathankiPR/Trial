package Pom;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {

    WebDriver driver;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    private By usernameField = By.xpath("//input[@data-qa='login-email']");
    private By passwordField = By.xpath("//input[@data-qa='login-password']");
    private By loginBtn = By.xpath("//button[@data-qa='login-button']");
    private By loggedUser = By.xpath("//a[contains(text(),'Logged in as')]");

    // ----------- FIX FOR ADS / IFRAME ------------
    public void closeAdsIfPresent() {
        try {
            // Try switching to ad iframe
            driver.switchTo().frame("aswift_2");

            // Try closing ad (if close button exists)
            WebElement closeBtn = driver.findElement(By.cssSelector("svg"));
            closeBtn.click();

            driver.switchTo().defaultContent();
        } catch (Exception e) {
            // No ad found → go back to main page
            driver.switchTo().defaultContent();
        }
    }

    // ----------- ENTER USERNAME ------------
    public void enterUserName(String userName) {
        driver.findElement(usernameField).sendKeys(userName);
    }

    // ----------- ENTER PASSWORD ------------
    public void enterPassword(String password) {
        driver.findElement(passwordField).sendKeys(password);
    }

    // ----------- CLICK LOGIN (FINAL FIX) ------------
    public void clickLogin() {

        closeAdsIfPresent(); // remove ads before clicking

        WebElement btn = driver.findElement(loginBtn);

        // scroll to button
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", btn);

        // wait until clickable
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(btn));

        // force JS click (bypasses iframe ads)
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", btn);
    }

    // ----------- GET LOGGED-IN TEXT ------------
    public String getLoggedUserName() {
        return driver.findElement(loggedUser).getText();
    }
}
