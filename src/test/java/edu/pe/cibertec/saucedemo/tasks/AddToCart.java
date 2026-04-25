package edu.pe.cibertec.saucedemo.tasks;

import edu.pe.cibertec.saucedemo.ui.CartPage;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.playwright.Target;
import net.serenitybdd.screenplay.playwright.interactions.Click;

public class AddToCart {
    public static Performable named(String productName) {
        return Task.where("{0} adds '" + productName + "' to the cart",
                Click.on(Target.the("Add to cart button for " + productName)
                        .locatedBy(addButton(productName))));
    }
    private static String addButton(String productName) {
        return "[data-test='add-to-cart-" + productSlug(productName) + "']";
    }
    private static String productSlug(String productName) {
        return productName.toLowerCase()
                .trim()
                .replaceAll("[^a-z0-9]+", "-")
                .replaceAll("^-+|-+$", "");
    }
    public static Performable page() {
        return Task.where("{0} opens the shopping cart",
                Click.on(Target.the("Shopping cart link")
                        .locatedBy(CartPage.CART_LINK)));
    }
}
