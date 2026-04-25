package edu.pe.cibertec.saucedemo.questions;
import net.serenitybdd.screenplay.playwright.Target;
import net.serenitybdd.screenplay.playwright.questions.Text;
import edu.pe.cibertec.saucedemo.ui.ProductPage;
import net.serenitybdd.screenplay.Question;

public class TheProduct {
    public static Question<Integer> count() {
        return actor -> Text.ofEach(Target.the("Product items")
                .locatedBy(ProductPage.PRODUCT)).answeredBy(actor).size();
    }
}
