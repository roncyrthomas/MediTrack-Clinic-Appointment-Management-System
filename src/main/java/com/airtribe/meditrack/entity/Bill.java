package main.java.com.airtribe.meditrack.entity;


import main.java.com.airtribe.meditrack.strategy.BillingStrategy;

public class Bill {

    private String billId;
    private Appointment appointment;
    private double baseAmount;
    private double tax;
    private double totalAmount;

    public Bill(String billId,
                Appointment appointment,
                double baseAmount,
                BillingStrategy strategy) {

        this.billId = billId;
        this.appointment = appointment;
        this.baseAmount = baseAmount;

        this.tax = strategy.calculateTax(baseAmount);
        this.totalAmount = baseAmount + tax;
    }

    public String getBillId() {
        return billId;
    }

    public double getBaseAmount() {
        return baseAmount;
    }

    public double getTax() {
        return tax;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public Appointment getAppointment() {
        return appointment;
    }
}