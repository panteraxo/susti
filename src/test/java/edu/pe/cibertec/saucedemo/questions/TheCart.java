package edu.pe.cibertec.saucedemo.questions;

import edu.pe.cibertec.saucedemo.ui.CartPage;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.playwright.Target;
import net.serenitybdd.screenplay.playwright.questions.Text;

public class TheCart {
    public static Question<String> productName(){
        return Text.of(Target.the("Product name in the cart")
                .locatedBy(CartPage.PRODUCT_NAME));
    }
}
