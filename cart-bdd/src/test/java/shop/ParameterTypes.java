package shop;

import io.cucumber.java.ParameterType;

/**
 * Task 2 (2C): a custom parameter type.
 *
 * {money} matches text like "$12.50", "$60.00" or "$0.00" and hands the step a
 * plain double. The ONE capture group (the number after the $) is what the
 * method receives. Used by several steps in CartAdvancedSteps.
 */
public class ParameterTypes {

    @ParameterType("\\$(\\d+(?:\\.\\d{1,2})?)")
    public double money(String amount) {
        return Double.parseDouble(amount);
    }
}
