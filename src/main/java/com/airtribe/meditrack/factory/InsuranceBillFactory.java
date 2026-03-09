package main.java.com.airtribe.meditrack.factory;

import main.java.com.airtribe.meditrack.entity.Appointment;
import main.java.com.airtribe.meditrack.entity.Bill;
import main.java.com.airtribe.meditrack.strategy.InsuranceBillingStrategy;
import main.java.com.airtribe.meditrack.strategy.StandardBillingStrategy;

public class InsuranceBillFactory implements BillFactory {
    @Override
    public Bill createBill(String billId, Appointment appointment, double baseAmount) {

        return new Bill(
                billId,
                appointment,
                baseAmount,
                new InsuranceBillingStrategy()
        );
    }
}
