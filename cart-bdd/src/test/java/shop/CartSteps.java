package shop;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Core step definitions (Task 1C, reused by Task 2).
 *
 * State now lives in the injected World (Task 2, 2G) instead of local fields,
 * so these steps and CartAdvancedSteps share the same cart. Steps stay thin:
 * all real logic lives in Cart.java.
 *
 * Cucumber Expressions used: {int}, {word}, {string}.
 */
public class CartSteps {

    private final World world;

    // picocontainer passes in the shared World.
    public CartSteps(World world) {
        this.world = world;
    }

    @Given("an empty cart")
    public void an_empty_cart() {
        world.cart = new Cart();
        world.caughtException = null;
    }

    @When("I add {int} {word}")
    public void i_add_qty_item(int qty, String item) {
        try {
            world.cart.add(item, qty);
        } catch (RuntimeException e) {
            world.caughtException = e;   // store it so a Then step can assert the message
        }
    }

    @When("I remove {word}")
    public void i_remove_item(String item) {
        world.cart.remove(item);
    }

    @Then("the cart has {int} {word}")
    public void the_cart_has(int qty, String item) {
        assertEquals(qty, world.cart.quantityOf(item));
    }

    @Then("the subtotal is ${int}")
    public void the_subtotal_is(int amount) {
        assertEquals(amount, world.cart.subtotal());
    }

    @Then("the shipping is ${int}")
    public void the_shipping_is(int amount) {
        assertEquals(amount, world.cart.shipping(), 0.001);
    }

    @Then("the error message is {string}")
    public void the_error_message_is(String message) {
        assertNotNull(world.caughtException, "expected an error but none was thrown");
        assertEquals(message, world.caughtException.getMessage());
    }
}
