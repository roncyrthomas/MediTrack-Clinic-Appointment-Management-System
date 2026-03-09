package main.java.com.airtribe.meditrack.strategy;

public class InsuranceBillingStrategy implements BillingStrategy {

    @Override
    public double calculateTax(double baseAmount) {
        return 0;
    }
}