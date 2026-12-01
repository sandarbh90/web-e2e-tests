package com.sandarbh.qa.e2e.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.options.AriaRole;
import com.sandarbh.qa.core.page.BasePage;

public class CartPage extends BasePage {

    private final Locator heading = byTestId("title");
    private final Locator checkoutButton = byRole(AriaRole.BUTTON, "Checkout");

    public void proceedToCheckout() {
        assertUrlMatches(".*/cart\\.html");
        assertText(heading, "Your Cart");
        click(checkoutButton);
    }
}
