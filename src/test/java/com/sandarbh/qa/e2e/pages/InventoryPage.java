package com.sandarbh.qa.e2e.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.options.AriaRole;
import com.sandarbh.qa.core.page.BasePage;

import java.util.ArrayList;
import java.util.List;

public class InventoryPage extends BasePage {

    private final Locator heading = byTestId("title");
    // Product cards are plain divs with no ARIA role or label, so the test id is used.
    private final Locator products = byTestId("inventory-item");
    // The cart button's accessible name changes with its contents ("Cart, empty" / "Cart, 1 items"),
    // and a partial name "Cart" would also match "Add to cart", so the stable test id is used instead.
    private final Locator cartLink = byTestId("shopping-cart-link");

    // The header logo is a plain div with no role, label or test id; its visible text is the only stable handle.
    private final Locator headerLogo = byText("Swag Labs");

    public void shouldHaveBrowserTabTitle(String expected) {
        assertTitle(expected);
    }

    public void shouldShowHeaderLogo(String expected) {
        assertText(headerLogo, expected);
    }

    public void shouldBeDisplayed() {
        assertUrlMatches(".*/inventory\\.html");
        assertText(heading, "Products");
    }

    /** Adds the first product in the list to the cart and returns what was added. */
    public Product addFirstProductToCart() {
        return addFirstProductsToCart(1).get(0);
    }

    /** Adds the first {@code count} products in the list to the cart and returns what was added, in list order. */
    public List<Product> addFirstProductsToCart(int count) {
        List<Product> added = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            Locator card = products.nth(i);
            Product product = new Product(
                    text(card.getByTestId("inventory-item-name")),
                    text(card.getByTestId("inventory-item-price")));
            click(card.getByRole(AriaRole.BUTTON, new Locator.GetByRoleOptions().setName("Add to cart")));
            assertVisible(card.getByRole(AriaRole.BUTTON, new Locator.GetByRoleOptions().setName("Remove")));
            added.add(product);
        }
        return added;
    }

    /** Asserts the price shown on the product card whose name is {@code productName} (e.g. "$49.99"). */
    public void shouldShowPriceFor(String productName, String expectedPrice) {
        Locator card = products.filter(new Locator.FilterOptions().setHasText(productName));
        assertText(card.getByTestId("inventory-item-price1"), expectedPrice);
    }

    public void openCart() {
        click(cartLink);
    }

    /** A product as shown in the catalogue: display name and price text (e.g. "$29.99"). */
    public record Product(String name, String price) { }
}
