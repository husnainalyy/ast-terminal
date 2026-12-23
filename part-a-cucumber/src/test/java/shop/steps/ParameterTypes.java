package shop.steps;

import io.cucumber.java.ParameterType;

/**
 * Custom Cucumber parameter types (task 2C).
 *
 * {money} matches an amount written like $12.50 or $100 and hands the step a
 * plain double. {code} matches an upper-case discount code token so steps can be
 * written without quotes, e.g. "When I apply the code SAVE10".
 */
public class ParameterTypes {

    @ParameterType("\\$(\\d+(?:\\.\\d{1,2})?)")
    public double money(String amount) {
        return Double.parseDouble(amount);
    }

    @ParameterType("[A-Z0-9]+")
    public String code(String value) {
        return value;
    }
}
