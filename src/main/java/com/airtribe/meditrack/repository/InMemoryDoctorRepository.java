package main.java.com.airtribe.meditrack.repository;

import main.java.com.airtribe.meditrack.entity.Doctor;
import main.java.com.airtribe.meditrack.enums.Specialization;

import java.util.List;
import java.util.stream.Collectors;

public class InMemoryDoctorRepository
        extends InMemoryRepository<Doctor>
        implements DoctorRepository {

    @Override
    public List<Doctor> findByName(String name) {

        return store.values()
                .stream()
                .filter(d -> d.getName().toLowerCase().contains(name.toLowerCase()))
                .collect(Collectors.toList());
    }



    @Override
    public List<Doctor> findBySpecialization(Specialization specialization) {

        return store.values()
                .stream()
                .filter(d -> d.getSpecialization() == specialization)
                .collect(Collectors.toList());
    }
}