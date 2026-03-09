package main.java.com.airtribe.meditrack.util;

public class IdGenerator {

    private static IdGenerator instance;

    private int doctorCounter;
    private int patientCounter;
    private int appointmentCounter;
    private int billCounter;

    private IdGenerator() {
        doctorCounter = 1;
        patientCounter = 1;
        appointmentCounter = 1;
        billCounter = 1;
    }
    public static IdGenerator getInstance() {

        if (instance == null) {
            instance = new IdGenerator();
        }

        return instance;
    }

    public String generateDoctorId() {
        return "DOC-" + doctorCounter++;
    }

    public String generatePatientId() {
        return "PAT-" + patientCounter++;
    }

    public String generateAppointmentId() {
        return "APT-" + appointmentCounter++;
    }

    public String generateBillId() {
        return "BILL-" + billCounter++;
    }
}





