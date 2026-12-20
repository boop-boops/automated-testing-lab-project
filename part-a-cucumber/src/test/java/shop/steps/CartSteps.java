package shop.steps;

import static org.junit.jupiter.api.Assertions.*;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import java.util.List;
import java.util.Map;
import shop.Cart;

public class CartSteps {

    private World world;

    public CartSteps(World world) {
        this.world = world;
    }

    @Given("an empty cart")
    public void anEmptyCart() {
        world.cart = new Cart();
    }

    @Given("the customer has added {int} {string}")
    @When("the customer adds {int} {string}")
    public void theCustomerAdds(int quantity, String item) {
        world.cart.add(item, quantity);
    }

    @Given("the customer has added {int} {string}, {int} {string} and {int} {string}")
    public void theCustomerHasAddedThreeItems(int q1, String item1, int q2, String item2, int q3, String item3) {
        world.cart.add(item1, q1);
        world.cart.add(item2, q2);
        world.cart.add(item3, q3);
    }

    @When("the customer adds these items")
    public void theCustomerAddsTheseItems(DataTable table) {
        List<Map<String, String>> rows = table.asMaps();
        for (Map<String, String> row : rows) {
            world.cart.add(row.get("item"), Integer.parseInt(row.get("quantity")));
        }
    }

    @When("the customer tries to add {int} {string}")
    public void theCustomerTriesToAdd(int quantity, String item) {
        try {
            world.cart.add(item, quantity);
        } catch (IllegalArgumentException e) {
            world.error = e;
        }
    }

    @When("the customer removes {string}")
    public void theCustomerRemoves(String item) {
        world.cart.remove(item);
    }

    @When("the customer applies the discount code {string}")
    public void theCustomerAppliesTheDiscountCode(String code) {
        try {
            world.cart.applyDiscountCode(code);
        } catch (IllegalArgumentException e) {
            world.error = e;
        }
    }

    @Then("the cart contains {int} {string}")
    public void theCartContains(int quantity, String item) {
        assertEquals(quantity, world.cart.getQuantity(item));
    }

    @Then("the cart does not contain {string}")
    public void theCartDoesNotContain(String item) {
        assertFalse(world.cart.contains(item));
    }

    @Then("the cart is empty")
    public void theCartIsEmpty() {
        assertTrue(world.cart.isEmpty());
    }

    @Then("the subtotal is {money}")
    public void theSubtotalIs(Double amount) {
        assertEquals(amount, world.cart.getSubtotal(), 0.001);
    }

    @Then("the subtotal after discount is {money}")
    public void theSubtotalAfterDiscountIs(Double amount) {
        assertEquals(amount, world.cart.getDiscountedSubtotal(), 0.001);
    }

    @Then("the shipping is {money}")
    public void theShippingIs(Double amount) {
        assertEquals(amount, world.cart.getShipping(), 0.001);
    }

    @Then("the total is {money}")
    public void theTotalIs(Double amount) {
        assertEquals(amount, world.cart.getTotal(), 0.001);
    }

    @Then("the error {string} is shown")
    public void theErrorIsShown(String message) {
        assertNotNull(world.error, "expected an error but there was none");
        assertEquals(message, world.error.getMessage());
    }
}
