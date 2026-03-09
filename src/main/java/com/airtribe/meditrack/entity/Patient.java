package main.java.com.airtribe.meditrack.entity;

import java.util.ArrayList;
import java.util.List;

public class Patient extends Person implements Cloneable {

    private List<String> medicalHistory;

    public Patient(String id, String name, int age) {
        super(id, name, age);
        this.medicalHistory = new ArrayList<>();
    }

    public List<String> getMedicalHistory() {
        return medicalHistory;
    }

    public void addMedicalRecord(String record) {
        medicalHistory.add(record);
    }

    @Override
    public Patient clone() {

        try {

            Patient cloned = (Patient) super.clone();

            // deep copy the list
            cloned.medicalHistory = new ArrayList<>(this.medicalHistory);

            return cloned;

        } catch (CloneNotSupportedException e) {
            throw new RuntimeException("Cloning failed");
        }
    }
}