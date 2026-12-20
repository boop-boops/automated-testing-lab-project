package shop;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class Cart {

    private static final int MAX_QUANTITY = 10;
    private static final Map<String, Double> PRICES = new HashMap<>();

    static {
        PRICES.put("Pen", 2.0);
        PRICES.put("Notebook", 5.0);
        PRICES.put("Backpack", 40.0);
        PRICES.put("Headphones", 60.0);
    }

    private Map<String, Integer> items = new LinkedHashMap<>();
    private double discountRate = 0;

    public void add(String item, int quantity) {
        if (quantity < 1) {
            throw new IllegalArgumentException("Quantity must be at least 1");
        }
        if (!PRICES.containsKey(item)) {
            throw new IllegalArgumentException("Item not in catalogue: " + item);
        }
        int newQuantity = getQuantity(item) + quantity;
        if (newQuantity > MAX_QUANTITY) {
            throw new IllegalArgumentException("Maximum 10 of any one item");
        }
        items.put(item, newQuantity);
    }

    public void remove(String item) {
        items.remove(item);
    }

    public int getQuantity(String item) {
        return items.getOrDefault(item, 0);
    }

    public boolean contains(String item) {
        return items.containsKey(item);
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    public double getSubtotal() {
        double subtotal = 0;
        for (String item : items.keySet()) {
            subtotal += PRICES.get(item) * items.get(item);
        }
        return subtotal;
    }

    public void applyDiscountCode(String code) {
        if (code.equals("SAVE10")) {
            discountRate = 0.10;
        } else if (code.equals("SAVE20")) {
            // only for orders of $100 or more
            if (getSubtotal() >= 100) {
                discountRate = 0.20;
            }
        } else {
            throw new IllegalArgumentException("Invalid code");
        }
    }

    public double getDiscountedSubtotal() {
        return round(getSubtotal() * (1 - discountRate));
    }

    public double getShipping() {
        if (isEmpty() || getDiscountedSubtotal() >= 50) {
            return 0;
        }
        return 5;
    }

    public double getTotal() {
        return round(getDiscountedSubtotal() + getShipping());
    }

    private double round(double amount) {
        return Math.round(amount * 100) / 100.0;
    }
}
