package com.sandarbh.qa.e2e.pages;

import com.microsoft.playwright.Locator;
import com.sandarbh.qa.core.page.BasePage;

public class InventoryPage extends BasePage {

    private final Locator heading = byTestId("title");

    public void shouldBeDisplayed() {
        assertUrlMatches(".*/inventory\\.html");
        assertText(heading, "Products");
    }
}
