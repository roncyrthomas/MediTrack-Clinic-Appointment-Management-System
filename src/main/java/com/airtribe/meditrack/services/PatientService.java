package main.java.com.airtribe.meditrack.services;

import main.java.com.airtribe.meditrack.entity.Patient;
import main.java.com.airtribe.meditrack.repository.PatientRepository;

import java.util.List;

public class PatientService {

    private final PatientRepository patientRepository;

    public PatientService(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    public void addPatient(Patient patient) {

        if (patientRepository.exists(patient.getId())) {
            throw new RuntimeException("Patient already exists");
        }

        patientRepository.save(patient.getId(), patient);
    }

    public Patient getPatient(String id) {
        return patientRepository.findById(id);
    }

    public void deletePatient(String id) {
        patientRepository.delete(id);
    }

    public List<Patient> searchByName(String name) {
        return patientRepository.findByName(name);
    }

    public List<Patient> searchByAgeRange(int minAge, int maxAge) {
        return patientRepository.findByAgeRange(minAge, maxAge);
    }

    public List<Patient> getAllPatients() {
        return patientRepository.findAll().stream().toList();
    }
}