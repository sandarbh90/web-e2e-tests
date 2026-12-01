package com.sandarbh.qa.e2e.pages;

import com.microsoft.playwright.Locator;
import com.sandarbh.qa.core.page.BasePage;

/** "Checkout: Complete!" confirmation page. */
public class CheckoutCompletePage extends BasePage {

    private final Locator heading = byTestId("title");
    // byRole(HEADING, name) would bake the expected message into the locator itself;
    // the test id lets the scenario supply the message and assert it exactly.
    private final Locator confirmationHeader = byTestId("complete-header");

    public void shouldShowConfirmation(String message) {
        assertUrlMatches(".*/checkout-complete\\.html");
        assertText(heading, "Checkout: Complete!");
        assertText(confirmationHeader, message);
    }
}
