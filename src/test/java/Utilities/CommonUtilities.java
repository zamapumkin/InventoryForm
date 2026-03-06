package Utilities;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * CommonUtilities provides common utility methods for test execution
 */
public class CommonUtilities {

    private WebDriver driver;

    public CommonUtilities(WebDriver driver) {
        this.driver = driver;
    }

    /**
     * Parse currency string and return as double
     * Supports format like "R960.00" or "R960,00"
     */
    public double parseMoney(String text) {
        return Double.parseDouble(text.replace("R", "").replace(",", "").trim());
    }

    /**
     * Scroll element into view using JavaScript
     */
    public void scrollIntoView(WebElement element) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView({block:'center'});", element);
    }

    /**
     * Click element using JavaScript (useful for elements blocked by overlays)
     */
    public void clickUsingJavaScript(WebElement element) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", element);
    }

    /**
     * Get text from element and trim whitespace
     */
    public String getTextTrimmed(WebElement element) {
        return element.getText().trim();
    }

    /**
     * Wait for page to load (checks for document ready state)
     */
    public void waitForPageLoad() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(wd -> js.executeScript("return document.readyState").equals("complete"));
    }
}
