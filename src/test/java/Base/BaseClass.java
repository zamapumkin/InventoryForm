package Base;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;

/**
 * BaseClass provides common setup and teardown for all test cases.
 * It initializes the WebDriver, WebDriverWait, and manages browser lifecycle.
 */
public class BaseClass {

    protected WebDriver driver;
    protected WebDriverWait wait;
    protected static final String BASE_URL = "https://ndosisimplifiedautomation.vercel.app/";
    protected static final long DEFAULT_TIMEOUT = 10;

    @BeforeMethod
    public void setup() {
        initializeDriver();
        navigateToBaseUrl();
    }

    @AfterMethod
    public void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }

    /**
     * Initialize WebDriver with ChromeDriver and WebDriverWait
     */
    protected void initializeDriver() {
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        // options.addArguments("--headless=new"); // enable when ready for production
        options.addArguments("--disable-gpu", "--window-size=1920,1080");

        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(DEFAULT_TIMEOUT));
    }

    /**
     * Navigate to the base URL and maximize browser window
     */
    protected void navigateToBaseUrl() {
        driver.get(BASE_URL);
        driver.manage().window().maximize();
    }

    /**
     * Get the WebDriver instance
     */
    public WebDriver getDriver() {
        return driver;
    }

    /**
     * Get the WebDriverWait instance
     */
    public WebDriverWait getWait() {
        return wait;
    }
}
