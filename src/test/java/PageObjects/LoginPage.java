package PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import Utilities.WaitUtilities;

/**
 * LoginPage encapsulates all login-related interactions
 */
public class LoginPage {

    private WebDriver driver;
    private WaitUtilities waitUtilities;

    // Locators
    private static final By LOGIN_BUTTON = By.xpath("//*[@id='app-root']/nav/div[1]/div[3]/button/span[2]");
    private static final By EMAIL_FIELD = By.id("login-email");
    private static final By PASSWORD_FIELD = By.id("login-password");
    private static final By SUBMIT_BUTTON = By.id("login-submit");
    private static final By WELCOME_MESSAGE = By.xpath("//*[contains(normalize-space(.),'Welcome back')]");

    public LoginPage(WebDriver driver, WaitUtilities waitUtilities) {
        this.driver = driver;
        this.waitUtilities = waitUtilities;
    }

    /**
     * Click the login button to open login form
     */
    public void clickLoginButton() {
        waitUtilities.waitForElementToBeClickable(LOGIN_BUTTON).click();
    }

    /**
     * Enter email in login form
     */
    public void enterEmail(String email) {
        waitUtilities.waitForElementToBeVisible(EMAIL_FIELD).sendKeys(email);
    }

    /**
     * Enter password in login form
     */
    public void enterPassword(String password) {
        waitUtilities.waitForElementToBeVisible(PASSWORD_FIELD).sendKeys(password);
    }

    /**
     * Click submit button
     */
    public void clickSubmit() {
        waitUtilities.waitForElementToBeClickable(SUBMIT_BUTTON).click();
    }

    /**
     * Verify welcome message is displayed after login
     */
    public WebElement getWelcomeMessage() {
        return waitUtilities.waitForElementToBeVisible(WELCOME_MESSAGE);
    }

    /**
     * Complete login flow
     */
    public void login(String email, String password) {
        clickLoginButton();
        enterEmail(email);
        enterPassword(password);
        clickSubmit();
        getWelcomeMessage(); // Verify successful login
    }
}
