package com.sandarbh.qa.e2e.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.options.AriaRole;
import com.sandarbh.qa.core.page.BasePage;

public class InventoryPage extends BasePage {

    private final Locator heading = byTestId("title");
    private final Locator firstProduct = byTestId("inventory-item").first();
    private final Locator firstProductName = firstProduct.getByTestId("inventory-item-name");
    private final Locator firstProductPrice = firstProduct.getByTestId("inventory-item-price");
    private final Locator firstProductAddButton =
            firstProduct.getByRole(AriaRole.BUTTON, new Locator.GetByRoleOptions().setName("Add to cart"));
    private final Locator firstProductRemoveButton =
            firstProduct.getByRole(AriaRole.BUTTON, new Locator.GetByRoleOptions().setName("Remove"));
    // The cart button's accessible name changes with its contents ("Cart, empty" / "Cart, 1 items"),
    // and a partial name "Cart" would also match "Add to cart", so the stable test id is used instead.
    private final Locator cartLink = byTestId("shopping-cart-link");

    public void shouldBeDisplayed() {
        assertUrlMatches(".*/inventory\\.html");
        assertText(heading, "Products");
    }

    /** Adds the first product in the list to the cart and returns what was added. */
    public Product addFirstProductToCart() {
        Product product = new Product(text(firstProductName), text(firstProductPrice));
        click(firstProductAddButton);
        assertVisible(firstProductRemoveButton);
        return product;
    }

    public void openCart() {
        click(cartLink);
    }

    /** A product as shown in the catalogue: display name and price text (e.g. "$29.99"). */
    public record Product(String name, String price) { }
}
