package shop.steps;

import shop.Cart;

// shared state, picocontainer gives the same object to every step class in a scenario
public class World {
    public Cart cart;
    public Exception error;
}
