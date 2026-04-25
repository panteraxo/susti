package edu.pe.cibertec.saucedemo.stepdefinitions;

import edu.pe.cibertec.saucedemo.questions.TheCart;
import edu.pe.cibertec.saucedemo.tasks.AddToCart;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import net.serenitybdd.screenplay.actors.OnStage;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.equalTo;

public class CartStepDefinitions {
    @And("she adds the product {string} to the cart")
    public void sheAddsTheProductToTheCart(String productName) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                AddToCart.named(productName)
        );
    }
    @And ("she navigates to the cart page")
    public void sheNavigatesToThePage(){
        OnStage.theActorInTheSpotlight().attemptsTo(
                AddToCart.page()
        );
    }
    @Then("she should see the product {string} in the cart")
    public void sheShouldSeeTheProductInTheCart(String productName){
        OnStage.theActorInTheSpotlight().should(
                seeThat(TheCart.productName(), equalTo(productName))
        );
    }
}
