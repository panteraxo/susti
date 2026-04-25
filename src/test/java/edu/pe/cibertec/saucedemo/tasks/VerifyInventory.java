package edu.pe.cibertec.saucedemo.tasks;

import edu.pe.cibertec.saucedemo.questions.TheProduct;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;

public class VerifyInventory {
    public static Performable hasExactly(int expectedCount) {
        return Task.where("{0} verifies that inventory has exactly " + expectedCount + " products",
                actor -> {
                    int currentCount = TheProduct.count().answeredBy(actor);
                    if (currentCount != expectedCount) {
                        throw new AssertionError("Expected " + expectedCount + " products, but found " + currentCount);
                    }
                }
        );
    }
}
