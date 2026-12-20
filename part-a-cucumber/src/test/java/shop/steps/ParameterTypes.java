package shop.steps;

import io.cucumber.java.ParameterType;

public class ParameterTypes {

    // money like $12.50 becomes 12.5
    @ParameterType("\\$(\\d+\\.\\d{2})")
    public Double money(String amount) {
        return Double.parseDouble(amount);
    }
}
