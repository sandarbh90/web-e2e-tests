package com.sandarbh.qa.e2e.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.options.AriaRole;
import com.sandarbh.qa.core.page.BasePage;
import com.sandarbh.qa.e2e.pages.InventoryPage.Product;

import java.util.List;

public class CartPage extends BasePage {

    private final Locator heading = byTestId("title");
    private final Locator checkoutButton = byRole(AriaRole.BUTTON, "Checkout");
    // Cart lines and the cart badge are plain divs/spans with no ARIA role or label, so test ids are used.
    private final Locator lineItems = byTestId("inventory-item");
    private final Locator cartBadge = byTestId("shopping-cart-badge1");

    public void shouldBeDisplayed() {
        assertUrlMatches(".*/cart\\.html");
        assertText(heading, "Your Cart");
    }

    public void proceedToCheckout() {
        shouldBeDisplayed();
        click(checkoutButton);
    }

    /** The cart holds exactly these products, each once, at the catalogue price. */
    public void shouldListExactly(List<Product> products) {
        assertCount(lineItems, products.size());
        for (Product product : products) {
            Locator line = lineFor(product);
            assertCount(line, 1);
            assertText(line.getByTestId("inventory-item-price"), product.price());
            assertText(line.getByTestId("item-quantity"), "1");
        }
    }

    public void shouldNotList(Product product) {
        assertCount(lineFor(product), 0);
    }

    public void removeFromCart(Product product) {
        click(lineFor(product).getByRole(AriaRole.BUTTON, new Locator.GetByRoleOptions().setName("Remove")));
    }

    /** The number on the cart icon in the header. */
    public void shouldShowCartCount(int count) {
        assertText(cartBadge, String.valueOf(count));
    }

    private Locator lineFor(Product product) {
        Locator exactName = page.getByTestId("inventory-item-name")
                .getByText(product.name(), new Locator.GetByTextOptions().setExact(true));
        return lineItems.filter(new Locator.FilterOptions().setHas(exactName));
    }
}
