package main.java.com.airtribe.meditrack.strategy;

public class EmergencyBillingStrategy implements BillingStrategy {

    private static final double TAX_RATE = 0.10;
    private static final double SURCHARGE_RATE = 0.20;

    @Override
    public double calculateTax(double baseAmount) {

        double tax = baseAmount * TAX_RATE;
        double surcharge = baseAmount * SURCHARGE_RATE;

        return tax + surcharge;
    }
}