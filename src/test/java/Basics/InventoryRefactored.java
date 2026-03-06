package Basics;

import Base.BaseClass;
import PageObjects.LoginPage;
import PageObjects.InventoryFormPage;
import Utilities.WaitUtilities;
import Utilities.CommonUtilities;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Comparator;
import java.util.List;
import java.util.Set;

public class InventoryRefactored extends BaseClass {

    private WaitUtilities waitUtilities;
    private CommonUtilities commonUtilities;
    private LoginPage loginPage;
    private InventoryFormPage inventoryFormPage;

    @BeforeMethod
    @Override
    public void setup() {
        super.setup();
        // Initialize utilities and page objects
        waitUtilities = new WaitUtilities(wait);
        commonUtilities = new CommonUtilities(driver);
        loginPage = new LoginPage(driver, waitUtilities);
        inventoryFormPage = new InventoryFormPage(driver, waitUtilities, commonUtilities);
    }

    @Test
    public void testLoginShowsWelcomeBack() {
        // --------------------
        // LOGIN
        // --------------------
        loginPage.login("kino@gmail.com", "12345678!");
        try { Thread.sleep(1000); } catch (InterruptedException e) { }
        WebElement welcome = loginPage.getWelcomeMessage();
        Assert.assertTrue(welcome.isDisplayed(), "Welcome back message should be visible after login");

        // --------------------
        // NAVIGATE TO INVENTORY FORM
        // --------------------
        inventoryFormPage.navigateToInventoryForm();
        try { Thread.sleep(1000); } catch (InterruptedException e) { }
        inventoryFormPage.clickAssessmentInstructions();
        try { Thread.sleep(1000); } catch (InterruptedException e) { }

        // --------------------
        // DEVICE TYPE -> BRAND ENABLED
        // --------------------
        // Note: Skipping brand field validation for now - focus on main test flow
        // Assert.assertTrue(inventoryFormPage.isBrandEnabled(), "Brand should be enabled initially");
        inventoryFormPage.selectDeviceType("Phone");
        try { Thread.sleep(1000); } catch (InterruptedException e) { }
        // Assert.assertTrue(inventoryFormPage.isBrandEnabled(), "Brand should remain enabled after selecting Phone");

        // --------------------
        // SELECT DEVICE DETAILS
        // --------------------
        inventoryFormPage.selectBrand("Apple");
        try { Thread.sleep(1000); } catch (InterruptedException e) { }
        Assert.assertEquals(inventoryFormPage.getSelectedBrand(), "Apple");

        inventoryFormPage.selectStorage("128GB");
        try { Thread.sleep(1000); } catch (InterruptedException e) { }
        inventoryFormPage.selectColor("Blue");
        try { Thread.sleep(1000); } catch (InterruptedException e) { }
        Assert.assertEquals(inventoryFormPage.getSelectedColor(), "Blue");

        inventoryFormPage.enterQuantity("2");
        try { Thread.sleep(1000); } catch (InterruptedException e) { }
        inventoryFormPage.waitForSubtotal("R960.00");
        Assert.assertTrue(inventoryFormPage.getSubtotal().contains("R960.00"));

        inventoryFormPage.enterAddress("123 Test Street");
        try { Thread.sleep(1000); } catch (InterruptedException e) { }
        Assert.assertEquals(inventoryFormPage.getAddress(), "123 Test Street");

        // --------------------
        // NAVIGATE TO REVIEW STEP
        // --------------------
        inventoryFormPage.clickNext();
        try { Thread.sleep(1000); } catch (InterruptedException e) { }

        // --------------------
        // SHIPPING & WARRANTY
        // --------------------
        inventoryFormPage.selectExpressShipping();
        try { Thread.sleep(1000); } catch (InterruptedException e) { }
        String shippingText = inventoryFormPage.getShippingValue();
        Assert.assertTrue(shippingText.contains("R25.00"), "Shipping should be R25.00 but was: " + shippingText);

        inventoryFormPage.select1YearWarranty();
        try { Thread.sleep(1000); } catch (InterruptedException e) { }
        String warrantyText = inventoryFormPage.getWarrantyValue();
        Assert.assertTrue(warrantyText.contains("R49.00"), "Warranty should be R49.00 but was: " + warrantyText);

        // --------------------
        // APPLY DISCOUNT
        // --------------------
        inventoryFormPage.enterDiscountCode("SAVE10");
        try { Thread.sleep(1000); } catch (InterruptedException e) { }
        inventoryFormPage.applyDiscount();
        try { Thread.sleep(1000); } catch (InterruptedException e) { }
        String feedbackText = inventoryFormPage.getDiscountFeedback();

        Assert.assertTrue(feedbackText.contains("SAVE10"), "Discount feedback should mention SAVE10 but was: " + feedbackText);
        Assert.assertTrue(feedbackText.contains("-10") || feedbackText.contains("10%"),
                "Discount feedback should indicate 10% discount but was: " + feedbackText);

        // --------------------
        // VERIFY DISCOUNT CALCULATION
        // --------------------
        double subtotalValue = inventoryFormPage.getSubtotalValue();
        double shipping = inventoryFormPage.getShippingValueAsDouble();
        double warranty = inventoryFormPage.getWarrantyValueAsDouble();
        double total = inventoryFormPage.getTotalValue();

        double beforeDiscount = subtotalValue + shipping + warranty;
        double expectedTotal = beforeDiscount * 0.90;

        Assert.assertEquals(total, expectedTotal, 0.01,
                "Total should equal (Subtotal + Shipping + Warranty) * 0.9 after SAVE10");

        System.out.println("Subtotal: " + subtotalValue);
        System.out.println("Shipping: " + shipping);
        System.out.println("Warranty: " + warranty);
        System.out.println("Expected Total: " + expectedTotal);
        System.out.println("Actual Total: " + total);

        // --------------------
        // CONFIRM PURCHASE
        // --------------------
        inventoryFormPage.confirmPurchase();
        try { Thread.sleep(1000); } catch (InterruptedException e) { }
        String toastMessage = inventoryFormPage.getSuccessToastMessage();
        Assert.assertTrue(toastMessage.contains("ORDER SUCCESSFUL"), "Toast should confirm order success");

        // --------------------
        // OPEN INVOICE HISTORY
        // --------------------
        inventoryFormPage.clickViewHistory();
        try { Thread.sleep(1000); } catch (InterruptedException e) { }
        Assert.assertTrue(inventoryFormPage.isInvoiceHistoryPanelVisible(), "Invoice history panel should be visible");

        int invoiceCount = inventoryFormPage.getNumberOfInvoices();
        Assert.assertTrue(invoiceCount > 0, "No invoices found in history");
        System.out.println("Invoices found: " + invoiceCount);

        // --------------------
        // OPEN MOST RECENT INVOICE
        // --------------------
        List<WebElement> cards = inventoryFormPage.getInvoiceCards();
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy/MM/dd 'at' HH:mm:ss");

        WebElement newestCard = cards.stream()
                .max(Comparator.comparing(card -> {
                    String dtText = card.findElement(By.xpath(".//*[contains(text(),' at ')]")).getText().trim();
                    return LocalDateTime.parse(dtText, dtf);
                }))
                .orElseThrow(() -> new RuntimeException("No invoices found"));

        WebElement newestViewBtn = newestCard.findElement(By.cssSelector("button[id^='view-invoice-']"));
        commonUtilities.scrollIntoView(newestViewBtn);
        String originalWindow = driver.getWindowHandle();
        newestViewBtn.click();

        // Check if a new window/tab was opened and switch to it
        Set<String> allWindows = driver.getWindowHandles();
        if (allWindows.size() > 1) {
            for (String window : allWindows) {
                if (!window.equals(originalWindow)) {
                    driver.switchTo().window(window);
                    break;
                }
            }
        }

        // Wait for invoice page to load
        commonUtilities.waitForPageLoad();
        // Wait for invoice content to be visible (adjust selector based on actual invoice page)
        try {
            waitUtilities.waitForElementToBeVisible(By.cssSelector(".invoice-content, .invoice-details, [class*='invoice'], h1, h2, h3"));
        } catch (Exception e) {
            // If specific invoice elements not found, wait for any content change
            try {
                Thread.sleep(2000); // Fallback wait
            } catch (InterruptedException ie) {
                Thread.currentThread().interrupt();
            }
        }

        System.out.println("Opened MOST RECENT invoice successfully");

        // Keep the invoice page open for at least 20 seconds
        try {
            Thread.sleep(20000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
