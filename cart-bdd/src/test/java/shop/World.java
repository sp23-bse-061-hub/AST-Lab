package shop;

/**
 * Task 2 (2G): shared state.
 *
 * cucumber-picocontainer creates ONE World per scenario and injects the SAME
 * instance into every step class that asks for it in its constructor, so
 * CartSteps and CartAdvancedSteps work on the same cart.
 */
public class World {
    public Cart cart;
    public RuntimeException caughtException;
}
