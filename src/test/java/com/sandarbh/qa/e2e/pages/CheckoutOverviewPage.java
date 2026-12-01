package com.sandarbh.qa.e2e.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.options.AriaRole;
import com.sandarbh.qa.core.page.BasePage;
import com.sandarbh.qa.e2e.pages.InventoryPage.Product;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

/** "Checkout: Overview" (review) step. */
public class CheckoutOverviewPage extends BasePage {

    private final Locator heading = byTestId("title");
    // Line items and price summary rows are plain divs with no ARIA role or label, so test ids are used.
    private final Locator lineItems = byTestId("inventory-item");
    private final Locator lineItemName = lineItems.getByTestId("inventory-item-name");
    private final Locator lineItemPrice = lineItems.getByTestId("inventory-item-price");
    private final Locator itemTotal = byTestId("subtotal-label");
    private final Locator tax = byTestId("tax-label");
    private final Locator total = byTestId("total-label");
    private final Locator finishButton = byRole(AriaRole.BUTTON, "Finish");

    public void shouldBeDisplayed() {
        assertUrlMatches(".*/checkout-step-two\\.html");
        assertText(heading, "Checkout: Overview");
    }

    /** The review lists exactly the one product that was added, at the catalogue price. */
    public void shouldListOnly(Product product) {
        assertCount(lineItems, 1);
        assertText(lineItemName, product.name());
        assertText(lineItemPrice, product.price());
    }

    /** Item total equals the product price, and Total equals item total plus tax. */
    public void shouldShowTotalsFor(Product product) {
        assertText(itemTotal, "Item total: " + product.price());
        assertContainsText(tax, "Tax: $");
        assertContainsText(total, "Total: $");

        BigDecimal expectedTotal = amountOf(text(itemTotal)).add(amountOf(text(tax)));
        assertEquals(expectedTotal, amountOf(text(total)), "Order total should equal item total plus tax");
    }

    public void finishOrder() {
        click(finishButton);
    }

    /** "Item total: $29.99" -> 29.99 */
    private static BigDecimal amountOf(String label) {
        return new BigDecimal(label.substring(label.indexOf('$') + 1).trim());
    }
}
