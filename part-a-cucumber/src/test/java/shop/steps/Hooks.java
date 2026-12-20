package shop.steps;

import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import shop.Cart;

public class Hooks {

    private World world;

    public Hooks(World world) {
        this.world = world;
    }

    @Before
    public void createFreshCart() {
        world.cart = new Cart();
        world.error = null;
    }

    @After
    public void cleanUp() {
        world.cart = null;
        world.error = null;
    }

    @AfterStep
    public void reportFailedStep(Scenario scenario) {
        if (scenario.isFailed()) {
            scenario.log("Step failed in scenario: " + scenario.getName());
            System.out.println("FAILED: " + scenario.getName());
        }
    }
}
