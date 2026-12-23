package shop;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.ParameterType;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Step definitions for cart.feature.
 *
 * Business logic lives entirely in {@link Cart}; these steps only translate Gherkin into
 * calls on the cart and assertions on its state (Task 1D). The {@link World} is injected by
 * picocontainer so hooks and steps share one cart and one "caught exception" slot (Task 2G).
 */
public class CartSteps {

    private final World world;

    public CartSteps(World world) {
        this.world = world;
    }

    // ----- Hooks (Task 2D) -------------------------------------------------

    @Before
    public void freshCart() {
        world.cart = new Cart();
        world.caughtException = null;
    }

    @After
    public void cleanUp() {
        world.cart = null;
    }

    @AfterStep
    public void reportOnFailure(Scenario scenario) {
        if (scenario.isFailed()) {
            scenario.log("Scenario '" + scenario.getName() + "' failed. "
                    + "Last caught exception: " + world.caughtException);
        }
    }

    // ----- Custom parameter types (Task 2C) --------------------------------

    /** Parses money written as "$12.50" or "$40" into a double. */
    @ParameterType("\\$(\\d+(?:\\.\\d{1,2})?)")
    public double money(String amount) {
        return Double.parseDouble(amount);
    }

    /** Matches a discount-code token such as SAVE10, SAVE20 or FOO. */
    @ParameterType("[A-Z0-9]+")
    public String code(String value) {
        return value;
    }

    // ----- Given -----------------------------------------------------------

    @Given("an empty cart")
    public void anEmptyCart() {
        world.cart = new Cart();
    }

    @Given("the cart contains {int} {string}")
    public void theCartContains(int quantity, String item) {
        world.cart.addItem(item, quantity);
    }

    @Given("the cart has {int} pens, {int} notebooks, {int} backpacks and {int} headphones")
    public void theCartHasMixed(int pens, int notebooks, int backpacks, int headphones) {
        if (pens > 0)       world.cart.addItem("Pen", pens);
        if (notebooks > 0)  world.cart.addItem("Notebook", notebooks);
        if (backpacks > 0)  world.cart.addItem("Backpack", backpacks);
        if (headphones > 0) world.cart.addItem("Headphones", headphones);
    }

    // ----- When ------------------------------------------------------------

    @When("the customer adds {int} {string}")
    public void theCustomerAdds(int quantity, String item) {
        capture(() -> world.cart.addItem(item, quantity));
    }

    @When("the customer adds another {int} {string}")
    public void theCustomerAddsAnother(int quantity, String item) {
        capture(() -> world.cart.addItem(item, quantity));
    }

    @When("the customer removes {string}")
    public void theCustomerRemoves(String item) {
        world.cart.removeItem(item);
    }

    @When("the customer adds these items:")
    public void theCustomerAddsTheseItems(DataTable table) {
        // Task 2B — read the table with asMaps() (columns: item, quantity).
        List<Map<String, String>> rows = table.asMaps();
        for (Map<String, String> row : rows) {
            world.cart.addItem(row.get("item"), Integer.parseInt(row.get("quantity")));
        }
    }

    @When("the customer applies the code {code}")
    public void theCustomerAppliesTheCode(String code) {
        capture(() -> world.cart.applyCode(code));
    }

    @When("the customer checks out with code {string}")
    public void theCustomerChecksOutWithCode(String code) {
        // "NONE" means no code is applied; any other value is applied and validated.
        if (!"NONE".equals(code)) {
            capture(() -> world.cart.applyCode(code));
        }
    }

    // ----- Then ------------------------------------------------------------

    @Then("the cart has {int} {string}")
    public void theCartHas(int quantity, String item) {
        assertEquals(quantity, world.cart.quantityOf(item));
    }

    @Then("the subtotal is {money}")
    public void theSubtotalIs(double expected) {
        assertEquals(expected, world.cart.subtotal(), 0.001);
    }

    @Then("the discounted subtotal is {money}")
    public void theDiscountedSubtotalIs(double expected) {
        assertEquals(expected, world.cart.discountedSubtotal(), 0.001);
    }

    @Then("the shipping is {money}")
    public void theShippingIs(double expected) {
        assertEquals(expected, world.cart.shipping(), 0.001);
    }

    @Then("the total is {money}")
    public void theTotalIs(double expected) {
        assertEquals(expected, world.cart.total(), 0.001);
    }

    @Then("the cart is empty")
    public void theCartIsEmpty() {
        assertTrue(world.cart.isEmpty());
    }

    @Then("the cart does not contain {string}")
    public void theCartDoesNotContain(String item) {
        assertFalse(world.cart.contains(item));
    }

    @Then("the action is refused with {string}")
    public void theActionIsRefusedWith(String message) {
        assertNotNull(world.caughtException, "Expected the action to be refused, but it succeeded");
        assertEquals(message, world.caughtException.getMessage());
    }

    @Then("the outcome is {string}")
    public void theOutcomeIs(String expected) {
        // A "$" amount asserts the payable total; anything else asserts the refusal message.
        if (expected.startsWith("$")) {
            double amount = Double.parseDouble(expected.substring(1));
            assertEquals(amount, world.cart.total(), 0.001);
        } else {
            assertNotNull(world.caughtException, "Expected a refusal, but the code was accepted");
            assertEquals(expected, world.caughtException.getMessage());
        }
    }

    // ----- helpers ---------------------------------------------------------

    /** Runs an action, storing any RuntimeException so a Then step can inspect it. */
    private void capture(Runnable action) {
        try {
            action.run();
            world.caughtException = null;
        } catch (RuntimeException ex) {
            world.caughtException = ex;
        }
    }
}
