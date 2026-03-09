package main.java.com.airtribe.meditrack.strategy;

public class StandardBillingStrategy implements BillingStrategy {

    private static final double TAX_RATE = 0.10;

    @Override
    public double calculateTax(double baseAmount) {
        return baseAmount * TAX_RATE;
    }
}
