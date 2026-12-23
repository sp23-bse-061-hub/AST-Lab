package shop;

import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

/**
 * Task 2 (2D): hooks. The same World is injected here too.
 */
public class Hooks {

    private final World world;

    public Hooks(World world) {
        this.world = world;
    }

    /** Before every scenario: start with a fresh, empty cart. */
    @Before
    public void createFreshCart() {
        world.cart = new Cart();
        world.caughtException = null;
    }

    /** After every step: if the scenario has failed, log a message via the Scenario object. */
    @AfterStep
    public void afterEachStep(Scenario scenario) {
        if (scenario.isFailed()) {
            scenario.log("A step failed in scenario: " + scenario.getName());
        }
    }

    /** After every scenario: clean up. */
    @After
    public void cleanUp(Scenario scenario) {
        scenario.log("Finished scenario: " + scenario.getName());
        world.cart = null;
        world.caughtException = null;
    }
}
