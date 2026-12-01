package com.sandarbh.qa.e2e.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.options.AriaRole;
import com.sandarbh.qa.core.page.BasePage;

/** Sample page object - shows the conventions the playwright-test agent follows. */
public class LoginPage extends BasePage {

    private final Locator username = byRole(AriaRole.TEXTBOX, "Username");
    private final Locator password = byRole(AriaRole.TEXTBOX, "Password");
    private final Locator loginButton = byRole(AriaRole.BUTTON, "Login");
    private final Locator error = byTestId("error");

    public void openLogin() {
        open("/");
    }

    public void loginAs(String user, String pass) {
        fill(username, user);
        fill(password, pass);
        click(loginButton);
    }

    public void shouldShowError(String expected) {
        assertContainsText(error, expected);
    }
}
