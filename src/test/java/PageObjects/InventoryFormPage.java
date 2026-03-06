package PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import Utilities.WaitUtilities;
import Utilities.CommonUtilities;

import java.util.List;

/**
 * InventoryFormPage encapsulates all inventory form interactions
 */
public class InventoryFormPage {

    private WebDriver driver;
    private WaitUtilities waitUtilities;
    private CommonUtilities commonUtilities;

    // Locators for navigation
    private static final By MENU_BUTTON = By.xpath("//*[@id='app-root']/nav/div[1]/div[2]/div[1]/button/span[3]");
    private static final By INVENTORY_MENU_ITEM = By.xpath("//*[@id='app-root']/nav/div[1]/div[2]/div[1]/div/button[2]");
    private static final By WEB_TAB_BUTTON = By.id("tab-btn-web");
    private static final By INVENTORY_TITLE = By.xpath("//h3[contains(text(),'Inventory Form')]");
    private static final By ASSESSMENT_INSTRUCTIONS = By.id("assessment-instructions");

    // Form field locators
    private static final By DEVICE_TYPE = By.id("deviceType");
    private static final By BRAND_SELECT = By.id("brand");
    private static final By BRAND_LABEL = By.xpath("//label[contains(normalize-space(.),'Brand')]/following::select[1]");
    private static final By STORAGE_128GB = By.id("storage-128GB");
    private static final By UNIT_PRICE_LABEL = By.id("unit-price-label");
    private static final By COLOR_SELECT = By.id("color");
    private static final By QUANTITY_FIELD = By.id("quantity");
    private static final By SUBTOTAL_LABEL = By.id("subtotal-label");
    private static final By ADDRESS_FIELD = By.id("address");
    private static final By NEXT_BUTTON = By.xpath("//button[normalize-space()='Next']");

    // Review step locators
    private static final By INVENTORY_REVIEW_STEP = By.id("inventory-review-step");
    private static final By SHIPPING_EXPRESS_OPTION = By.id("shipping-option-express");
    private static final By WARRANTY_1YR_OPTION = By.id("warranty-option-1yr");
    private static final By DISCOUNT_CODE_INPUT = By.id("discount-code");
    private static final By APPLY_DISCOUNT_BUTTON = By.id("apply-discount-btn");
    private static final By DISCOUNT_FEEDBACK = By.id("discount-feedback");
    private static final By CONFIRM_PURCHASE_BUTTON = By.xpath("//button[normalize-space()='Confirm Purchase']");
    private static final By SUCCESS_TOAST = By.id("purchase-success-toast");

    // Breakdown locators
    private static final By BREAKDOWN_SUBTOTAL = By.id("breakdown-subtotal-value");
    private static final By BREAKDOWN_SHIPPING = By.id("breakdown-shipping-value");
    private static final By BREAKDOWN_WARRANTY = By.id("breakdown-warranty-value");
    private static final By BREAKDOWN_TOTAL = By.id("breakdown-total-value");

    // History locators
    private static final By VIEW_HISTORY_BUTTON = By.id("view-history-btn");
    private static final By INVOICE_HISTORY_PANEL = By.id("invoice-history-panel");
    private static final By VIEW_INVOICE_BUTTONS = By.cssSelector("#invoice-history-panel button[id^='view-invoice-']");
    private static final By INVOICE_CARDS = By.cssSelector("#invoice-history-panel [id^='invoice-actions-INV-']");

    public InventoryFormPage(WebDriver driver, WaitUtilities waitUtilities, CommonUtilities commonUtilities) {
        this.driver = driver;
        this.waitUtilities = waitUtilities;
        this.commonUtilities = commonUtilities;
    }

    /**
     * Navigate to inventory form from dashboard
     */
    public void navigateToInventoryForm() {
        waitUtilities.waitForElementToBeClickable(MENU_BUTTON).click();
        waitUtilities.waitForElementToBeClickable(INVENTORY_MENU_ITEM).click();
        waitUtilities.waitForElementToBeClickable(WEB_TAB_BUTTON).click();
        waitUtilities.waitForElementToBeVisible(INVENTORY_TITLE);
    }

    /**
     * Click on assessment instructions
     */
    public void clickAssessmentInstructions() {
        waitUtilities.waitForElementToBeClickable(ASSESSMENT_INSTRUCTIONS).click();
    }

    /**
     * Verify brand is disabled before device type selection
     */
    public boolean isBrandDisabled() {
        WebElement brand = waitUtilities.waitForElementPresence(BRAND_LABEL);
        return !brand.isEnabled();
    }

    /**
     * Select device type
     */
    public void selectDeviceType(String deviceType) {
        Select deviceTypeSelect = new Select(waitUtilities.waitForElementToBeClickable(DEVICE_TYPE));
        deviceTypeSelect.selectByVisibleText(deviceType);
        // Wait for brand to be enabled
        waitUtilities.waitForElementToBeVisible(BRAND_SELECT);
    }

    /**
     * Verify brand is enabled after device type selection
     */
    public boolean isBrandEnabled() {
        return waitUtilities.waitForElementPresence(BRAND_LABEL).isEnabled();
    }

    /**
     * Select brand
     */
    public void selectBrand(String brand) {
        Select brandSelect = new Select(waitUtilities.waitForElementToBeClickable(BRAND_SELECT));
        brandSelect.selectByVisibleText(brand);
    }

    /**
     * Get selected brand
     */
    public String getSelectedBrand() {
        Select brandSelect = new Select(driver.findElement(BRAND_SELECT));
        return brandSelect.getFirstSelectedOption().getText().trim();
    }

    /**
     * Select storage option
     */
    public void selectStorage(String storageId) {
        waitUtilities.waitForElementToBeClickable(STORAGE_128GB).click();
        waitUtilities.waitForTextInElement(UNIT_PRICE_LABEL, "R480.00");
    }

    /**
     * Select color
     */
    public void selectColor(String color) {
        Select colorSelect = new Select(waitUtilities.waitForElementToBeClickable(COLOR_SELECT));
        colorSelect.selectByVisibleText(color);
    }

    /**
     * Get selected color
     */
    public String getSelectedColor() {
        Select colorSelect = new Select(driver.findElement(COLOR_SELECT));
        return colorSelect.getFirstSelectedOption().getText().trim();
    }

    /**
     * Enter quantity
     */
    public void enterQuantity(String quantity) {
        WebElement qtyField = waitUtilities.waitForElementToBeClickable(QUANTITY_FIELD);
        qtyField.clear();
        qtyField.sendKeys(quantity);
    }

    /**
     * Wait for subtotal to update
     */
    public void waitForSubtotal(String expectedSubtotal) {
        waitUtilities.waitForTextInElement(SUBTOTAL_LABEL, expectedSubtotal);
    }

    /**
     * Get subtotal text
     */
    public String getSubtotal() {
        return commonUtilities.getTextTrimmed(driver.findElement(SUBTOTAL_LABEL));
    }

    /**
     * Enter address
     */
    public void enterAddress(String address) {
        WebElement addressField = waitUtilities.waitForElementToBeClickable(ADDRESS_FIELD);
        addressField.clear();
        addressField.sendKeys(address);
    }

    /**
     * Get address value
     */
    public String getAddress() {
        return driver.findElement(ADDRESS_FIELD).getAttribute("value");
    }

    /**
     * Click Next button to go to review step
     */
    public void clickNext() {
        waitUtilities.waitForElementToBeClickable(NEXT_BUTTON).click();
        waitUtilities.waitForElementToBeVisible(INVENTORY_REVIEW_STEP);
    }

    /**
     * Select express shipping
     */
    public void selectExpressShipping() {
        waitUtilities.waitForElementToBeClickable(SHIPPING_EXPRESS_OPTION).click();
    }

    /**
     * Get shipping breakdown value
     */
    public String getShippingValue() {
        return commonUtilities.getTextTrimmed(driver.findElement(BREAKDOWN_SHIPPING));
    }

    /**
     * Select 1 year warranty
     */
    public void select1YearWarranty() {
        waitUtilities.waitForElementToBeClickable(WARRANTY_1YR_OPTION).click();
    }

    /**
     * Get warranty breakdown value
     */
    public String getWarrantyValue() {
        return commonUtilities.getTextTrimmed(driver.findElement(BREAKDOWN_WARRANTY));
    }

    /**
     * Enter discount code
     */
    public void enterDiscountCode(String code) {
        WebElement discountInput = waitUtilities.waitForElementToBeClickable(DISCOUNT_CODE_INPUT);
        discountInput.clear();
        discountInput.sendKeys(code);
    }

    /**
     * Click apply discount button
     */
    public void applyDiscount() {
        waitUtilities.waitForElementToBeClickable(APPLY_DISCOUNT_BUTTON).click();
    }

    /**
     * Get discount feedback message
     */
    public String getDiscountFeedback() {
        return commonUtilities.getTextTrimmed(waitUtilities.waitForElementToBeVisible(DISCOUNT_FEEDBACK));
    }

    /**
     * Get subtotal value as double
     */
    public double getSubtotalValue() {
        return commonUtilities.parseMoney(driver.findElement(BREAKDOWN_SUBTOTAL).getText());
    }

    /**
     * Get shipping value as double
     */
    public double getShippingValueAsDouble() {
        return commonUtilities.parseMoney(driver.findElement(BREAKDOWN_SHIPPING).getText());
    }

    /**
     * Get warranty value as double
     */
    public double getWarrantyValueAsDouble() {
        return commonUtilities.parseMoney(driver.findElement(BREAKDOWN_WARRANTY).getText());
    }

    /**
     * Get total value as double
     */
    public double getTotalValue() {
        return commonUtilities.parseMoney(driver.findElement(BREAKDOWN_TOTAL).getText());
    }

    /**
     * Click confirm purchase button
     */
    public void confirmPurchase() {
        waitUtilities.waitForElementToBeClickable(CONFIRM_PURCHASE_BUTTON).click();
    }

    /**
     * Get success toast message
     */
    public String getSuccessToastMessage() {
        return commonUtilities.getTextTrimmed(waitUtilities.waitForElementToBeVisible(SUCCESS_TOAST));
    }

    /**
     * Click view history button
     */
    public void clickViewHistory() {
        WebElement historyBtn = waitUtilities.waitForElementPresence(VIEW_HISTORY_BUTTON);
        commonUtilities.scrollIntoView(historyBtn);
        try {
            waitUtilities.waitForElementToBeClickable(VIEW_HISTORY_BUTTON).click();
        } catch (ElementClickInterceptedException e) {
            commonUtilities.clickUsingJavaScript(historyBtn);
        }
    }

    /**
     * Verify invoice history panel is visible
     */
    public boolean isInvoiceHistoryPanelVisible() {
        return waitUtilities.waitForElementToBeVisible(INVOICE_HISTORY_PANEL).isDisplayed();
    }

    /**
     * Get number of invoices in history
     */
    public int getNumberOfInvoices() {
        List<WebElement> invoices = waitUtilities.waitForAllElementsToBeVisible(VIEW_INVOICE_BUTTONS);
        return invoices.size();
    }

    /**
     * Get all invoice cards
     */
    public List<WebElement> getInvoiceCards() {
        return waitUtilities.waitForAllElementsToBeVisible(INVOICE_CARDS);
    }

    /**
     * Click on a specific invoice by index
     */
    public void clickInvoice(int index) {
        List<WebElement> invoices = waitUtilities.waitForAllElementsToBeVisible(VIEW_INVOICE_BUTTONS);
        WebElement invoice = invoices.get(index);
        commonUtilities.scrollIntoView(invoice);
        invoice.click();
    }
}
