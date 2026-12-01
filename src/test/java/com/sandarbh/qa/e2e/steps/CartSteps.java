package com.sandarbh.qa.e2e.steps;

import com.sandarbh.qa.e2e.pages.CartPage;
import com.sandarbh.qa.e2e.pages.InventoryPage;
import com.sandarbh.qa.e2e.pages.InventoryPage.Product;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.util.ArrayList;
import java.util.List;

/**
 * Cart add/remove steps (KAN-2). Thin: page-object calls only.
 * Cucumber creates a new instance per scenario, so the fields below are scenario-scoped.
 */
public class CartSteps {

    private final List<Product> productsInCart = new ArrayList<>();
    private Product removedProduct;

    @Given("the user adds the first {int} listed products to the cart")
    public void theUserAddsTheFirstListedProductsToTheCart(int count) {
        productsInCart.addAll(new InventoryPage().addFirstProductsToCart(count));
    }

    @When("the user opens the cart")
    public void theUserOpensTheCart() {
        new InventoryPage().openCart();
        new CartPage().shouldBeDisplayed();
    }

    @Then("the cart lists exactly the products added")
    public void theCartListsExactlyTheProductsAdded() {
        new CartPage().shouldListExactly(productsInCart);
    }

    @Then("the cart icon shows {int} item(s)")
    public void theCartIconShowsItems(int count) {
        new CartPage().shouldShowCartCount(count);
    }

    @When("the user removes the first added product from the cart")
    public void theUserRemovesTheFirstAddedProductFromTheCart() {
        removedProduct = productsInCart.remove(0);
        new CartPage().removeFromCart(removedProduct);
    }

    @Then("the cart no longer lists the removed product")
    public void theCartNoLongerListsTheRemovedProduct() {
        new CartPage().shouldNotList(removedProduct);
    }

    @Then("the cart still lists the other added products")
    public void theCartStillListsTheOtherAddedProducts() {
        new CartPage().shouldListExactly(productsInCart);
    }
}
