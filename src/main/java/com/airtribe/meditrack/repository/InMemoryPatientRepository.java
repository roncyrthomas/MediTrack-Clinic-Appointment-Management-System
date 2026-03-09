package main.java.com.airtribe.meditrack.repository;

import main.java.com.airtribe.meditrack.entity.Patient;

import java.util.List;
import java.util.stream.Collectors;

public class InMemoryPatientRepository
        extends InMemoryRepository<Patient>
        implements PatientRepository {

    @Override
    public List<Patient> findByName(String name) {

        return store.values()
                .stream()
                .filter(p -> p.getName().toLowerCase().contains(name.toLowerCase()))
                .collect(Collectors.toList());
    }

    @Override
    public List<Patient> findByAgeRange(int minAge, int maxAge) {

        return store.values()
                .stream()
                .filter(p -> p.getAge() >= minAge && p.getAge() <= maxAge)
                .collect(Collectors.toList());
    }
}