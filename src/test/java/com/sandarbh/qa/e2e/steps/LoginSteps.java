package com.sandarbh.qa.e2e.steps;

import com.sandarbh.qa.core.config.FrameworkConfig;
import com.sandarbh.qa.e2e.pages.InventoryPage;
import com.sandarbh.qa.e2e.pages.LoginPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

/**
 * Step definitions stay thin: translate Gherkin to page-object calls, no locators here.
 * Page objects are created lazily so they bind to the page started in Hooks.
 */
public class LoginSteps {

    private LoginPage loginPage;
    private InventoryPage inventoryPage;

    private LoginPage login() {
        if (loginPage == null) loginPage = new LoginPage();
        return loginPage;
    }

    private InventoryPage inventory() {
        if (inventoryPage == null) inventoryPage = new InventoryPage();
        return inventoryPage;
    }

    @Given("the user is on the login page")
    public void theUserIsOnTheLoginPage() {
        login().openLogin();
    }

    @When("the user logs in with valid credentials")
    public void theUserLogsInWithValidCredentials() {
        login().loginAs(FrameworkConfig.get("app.username", ""), FrameworkConfig.get("app.password", ""));
    }

    @When("the user logs in with username {string} and password {string}")
    public void theUserLogsInWith(String user, String pass) {
        login().loginAs(user, pass);
    }

    @Then("the products page is displayed")
    public void theProductsPageIsDisplayed() {
        inventory().shouldBeDisplayed();
    }

    @Then("the browser tab title is {string}")
    public void theBrowserTabTitleIs(String title) {
        inventory().shouldHaveBrowserTabTitle(title);
    }

    @Then("the header logo reads {string}")
    public void theHeaderLogoReads(String text) {
        inventory().shouldShowHeaderLogo(text);
    }

    @Then("the login error {string} is shown")
    public void theLoginErrorIsShown(String message) {
        login().shouldShowError(message);
    }
}
