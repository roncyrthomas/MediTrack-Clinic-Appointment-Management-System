package main.java.com.airtribe.meditrack.repository;


import main.java.com.airtribe.meditrack.entity.Appointment;

import java.util.List;

public interface AppointmentRepository extends Repository<Appointment> {

    List<Appointment> findByDoctor(String doctorId);

    List<Appointment> findByPatient(String patientId);

}