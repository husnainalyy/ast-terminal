package shop.steps;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import shop.CartException;
import shop.World;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Step definitions for the Shopping Cart feature files.
 *
 * The {@link World} (cart + last error) is injected by PicoContainer, so these
 * steps hold no state of their own and share state cleanly with the hooks.
 * No business logic lives here - every step just drives {@link shop.Cart}.
 */
public class CartSteps {

    private static final double DELTA = 0.001;

    private final World world;

    public CartSteps(World world) {
        this.world = world;
    }

    // ----- Given: set up cart state -------------------------------------------

    @Given("an empty cart")
    public void anEmptyCart() {
        assertTrue(world.cart.isEmpty(), "cart should start empty");
    }

    @Given("the cart contains {int} {string}")
    public void theCartContains(int quantity, String item) {
        world.cart.add(item, quantity);
    }

    // ----- When: actions ------------------------------------------------------

    @When("I add {int} {string}")
    public void iAdd(int quantity, String item) {
        world.cart.add(item, quantity);
    }

    @When("the customer adds these items:")
    public void theCustomerAddsTheseItems(DataTable table) {
        List<Map<String, String>> rows = table.asMaps();
        for (Map<String, String> row : rows) {
            world.cart.add(row.get("item"), Integer.parseInt(row.get("quantity")));
        }
    }

    @When("the customer buys {int} pens, {int} notebooks, {int} backpacks and {int} headphones")
    public void theCustomerBuys(int pens, int notebooks, int backpacks, int headphones) {
        addIfAny("Pen", pens);
        addIfAny("Notebook", notebooks);
        addIfAny("Backpack", backpacks);
        addIfAny("Headphones", headphones);
    }

    private void addIfAny(String item, int quantity) {
        if (quantity > 0) {
            world.cart.add(item, quantity);
        }
    }

    @When("I remove {string}")
    public void iRemove(String item) {
        world.cart.remove(item);
    }

    @When("I apply the code {code}")
    public void iApplyTheCode(String code) {
        world.cart.applyCode(code);
    }

    // ----- When: actions expected to be refused (caught into World) -----------

    @When("I try to add {int} {string}")
    public void iTryToAdd(int quantity, String item) {
        try {
            world.cart.add(item, quantity);
        } catch (CartException e) {
            world.lastError = e;
        }
    }

    @When("I try to apply the code {string}")
    public void iTryToApplyTheCode(String code) {
        try {
            world.cart.applyCode(code);
        } catch (CartException e) {
            world.lastError = e;
        }
    }

    // ----- Then: assertions ---------------------------------------------------

    @Then("the cart should contain {int} {string}")
    public void theCartShouldContain(int quantity, String item) {
        assertEquals(quantity, world.cart.quantityOf(item),
                "quantity of " + item);
    }

    @Then("the cart should be empty")
    public void theCartShouldBeEmpty() {
        assertTrue(world.cart.isEmpty(), "cart should be empty");
    }

    @Then("{string} should not be in the cart")
    public void shouldNotBeInTheCart(String item) {
        assertFalse(world.cart.contains(item), item + " should be absent");
    }

    @Then("the subtotal should be {double} dollars")
    public void theSubtotalShouldBe(double expected) {
        assertEquals(expected, world.cart.subtotal(), DELTA);
    }

    @Then("the discounted subtotal should be {money}")
    public void theDiscountedSubtotalShouldBe(double expected) {
        assertEquals(expected, world.cart.discountedSubtotal(), DELTA);
    }

    @Then("shipping should be {money}")
    public void shippingShouldBe(double expected) {
        assertEquals(expected, world.cart.shipping(), DELTA);
    }

    @And("shipping should be free")
    public void shippingShouldBeFree() {
        assertEquals(0.0, world.cart.shipping(), DELTA);
    }

    @Then("the total should be {money}")
    public void theTotalShouldBe(double expected) {
        assertEquals(expected, world.cart.total(), DELTA);
    }

    // ----- Then: expected-error assertions (task 2G) --------------------------

    @Then("it should fail with {string}")
    public void itShouldFailWith(String expectedMessage) {
        assertNotNull(world.lastError, "expected an error but none was thrown");
        assertEquals(expectedMessage, world.lastError.getMessage());
    }
}
