package com.sandarbh.qa.e2e.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.options.AriaRole;
import com.sandarbh.qa.core.page.BasePage;

/** "Checkout: Your Information" step. */
public class CheckoutInformationPage extends BasePage {

    private final Locator heading = byTestId("title");
    private final Locator firstName = byLabel("First Name");
    private final Locator lastName = byLabel("Last Name");
    private final Locator postalCode = byLabel("Zip/Postal Code");
    private final Locator continueButton = byRole(AriaRole.BUTTON, "Continue");

    public void enterCustomerDetails(String first, String last, String postal) {
        assertUrlMatches(".*/checkout-step-one\\.html");
        assertText(heading, "Checkout: Your Information");
        fill(firstName, first);
        fill(lastName, last);
        fill(postalCode, postal);
    }

    public void continueToReview() {
        click(continueButton);
    }
}
