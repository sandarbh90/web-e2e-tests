package com.sandarbh.qa.e2e.steps;

import com.sandarbh.qa.e2e.pages.CartPage;
import com.sandarbh.qa.e2e.pages.CheckoutCompletePage;
import com.sandarbh.qa.e2e.pages.CheckoutInformationPage;
import com.sandarbh.qa.e2e.pages.CheckoutOverviewPage;
import com.sandarbh.qa.e2e.pages.InventoryPage;
import com.sandarbh.qa.e2e.pages.InventoryPage.Product;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

/**
 * Checkout flow steps (KAN-1). Thin: page-object calls only.
 * Cucumber creates a new instance per scenario, so {@link #productInCart} is scenario-scoped.
 */
public class CheckoutSteps {

    private Product productInCart;

    @Given("the user adds the first listed product to the cart")
    public void theUserAddsTheFirstListedProductToTheCart() {
        productInCart = new InventoryPage().addFirstProductToCart();
    }

    @Given("the user proceeds to checkout from the cart")
    public void theUserProceedsToCheckoutFromTheCart() {
        new InventoryPage().openCart();
        new CartPage().proceedToCheckout();
    }

    @When("the user enters checkout information with first name {string}, last name {string} and postal code {string}")
    public void theUserEntersCheckoutInformation(String firstName, String lastName, String postalCode) {
        new CheckoutInformationPage().enterCustomerDetails(firstName, lastName, postalCode);
    }

    @When("the user continues to the order review")
    public void theUserContinuesToTheOrderReview() {
        new CheckoutInformationPage().continueToReview();
    }

    @Then("the order review lists the product added to the cart")
    public void theOrderReviewListsTheProductAddedToTheCart() {
        CheckoutOverviewPage overview = new CheckoutOverviewPage();
        overview.shouldBeDisplayed();
        overview.shouldListOnly(productInCart);
    }

    @Then("the order review shows the item total and the total including tax")
    public void theOrderReviewShowsTheTotals() {
        new CheckoutOverviewPage().shouldShowTotalsFor(productInCart);
    }

    @When("the user finishes the order")
    public void theUserFinishesTheOrder() {
        new CheckoutOverviewPage().finishOrder();
    }

    @Then("the order confirmation message {string} is displayed")
    public void theOrderConfirmationMessageIsDisplayed(String message) {
        new CheckoutCompletePage().shouldShowConfirmation(message);
    }
}
