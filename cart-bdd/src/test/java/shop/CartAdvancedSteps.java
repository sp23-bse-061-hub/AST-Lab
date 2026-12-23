package shop;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Task 2 step definitions: data tables (2B), the custom {money} type (2C), and
 * applying discount codes. Receives the SAME World as CartSteps (2G).
 */
public class CartAdvancedSteps {

    private final World world;

    public CartAdvancedSteps(World world) {
        this.world = world;
    }

    // 2B: read a DataTable of item + quantity columns with asMaps()
    @When("I add these items:")
    public void i_add_these_items(DataTable table) {
        List<Map<String, String>> rows = table.asMaps();
        for (Map<String, String> row : rows) {
            world.cart.add(row.get("item"), Integer.parseInt(row.get("quantity")));
        }
    }

    // 2C: uses the custom {money} type. "NONE" means no discount code.
    @Then("the discounted subtotal with code {string} is {money}")
    public void the_discounted_subtotal_is(String code, double expected) {
        assertEquals(expected, world.cart.discountedSubtotal(effective(code)), 0.001);
    }

    // 2C: {money} again
    @Then("the shipping for code {string} is {money}")
    public void the_shipping_for_code_is(String code, double expected) {
        assertEquals(expected, world.cart.shipping(effective(code)), 0.001);
    }

    // 2G: apply a code and CATCH any error so a Then step can check the message
    @When("I apply code {string}")
    public void i_apply_code(String code) {
        try {
            world.cart.discountedSubtotal(code);
        } catch (RuntimeException e) {
            world.caughtException = e;
        }
    }

    private String effective(String code) {
        return "NONE".equals(code) ? null : code;
    }
}
