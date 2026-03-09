package main.java.com.airtribe.meditrack.repository;

import main.java.com.airtribe.meditrack.entity.Appointment;

import java.util.List;
import java.util.stream.Collectors;

public class InMemoryAppointmentRepository
        extends InMemoryRepository<Appointment>
        implements AppointmentRepository {

    @Override
    public List<Appointment> findByDoctor(String doctorId) {

        return store.values()
                .stream()
                .filter(a -> a.getDoctor().getId().equals(doctorId))
                .collect(Collectors.toList());
    }

    @Override
    public List<Appointment> findByPatient(String patientId) {

        return store.values()
                .stream()
                .filter(a -> a.getPatient().getId().equals(patientId))
                .collect(Collectors.toList());
    }
}