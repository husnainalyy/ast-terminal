package shop.steps;

import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import shop.Cart;
import shop.World;

/**
 * Lifecycle hooks (task 2D). The World is injected by PicoContainer, so these
 * hooks share the very same cart instance the step definitions use.
 */
public class Hooks {

    private final World world;

    public Hooks(World world) {
        this.world = world;
    }

    /** Start every scenario from a guaranteed-empty cart. */
    @Before
    public void freshCart(Scenario scenario) {
        world.cart = new Cart();
        world.lastError = null;
    }

    /** After each step, if the scenario has failed, attach a diagnostic note. */
    @AfterStep
    public void reportOnFailure(Scenario scenario) {
        if (scenario.isFailed()) {
            scenario.log("Step failed in scenario: " + scenario.getName()
                    + " | last cart error = "
                    + (world.lastError == null ? "none" : world.lastError.getMessage()));
        }
    }

    /** Clean-up placeholder (nothing external to release, but required by 2D). */
    @After
    public void cleanUp(Scenario scenario) {
        world.cart = null;
    }
}
