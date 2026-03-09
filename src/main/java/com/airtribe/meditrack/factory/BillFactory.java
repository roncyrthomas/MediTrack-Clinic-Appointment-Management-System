package main.java.com.airtribe.meditrack.factory;

import main.java.com.airtribe.meditrack.entity.Appointment;
import main.java.com.airtribe.meditrack.entity.Bill;

public interface BillFactory {

    Bill createBill(String billId, Appointment appointment, double baseAmount);

}