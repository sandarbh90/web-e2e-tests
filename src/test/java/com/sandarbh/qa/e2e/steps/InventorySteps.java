package com.sandarbh.qa.e2e.steps;

import com.sandarbh.qa.e2e.pages.InventoryPage;
import io.cucumber.java.en.Then;

/** Product catalogue steps (KAN-4). Thin: page-object calls only. */
public class InventorySteps {

    @Then("the price of {string} is {string}")
    public void thePriceOfIs(String productName, String price) {
        new InventoryPage().shouldShowPriceFor(productName, price);
    }
}
