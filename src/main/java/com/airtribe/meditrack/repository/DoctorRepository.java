package main.java.com.airtribe.meditrack.repository;

import main.java.com.airtribe.meditrack.entity.Doctor;
import main.java.com.airtribe.meditrack.enums.Specialization;

import java.util.List;

public interface DoctorRepository extends Repository<Doctor> {

    List<Doctor> findByName(String name);

    List<Doctor> findBySpecialization(Specialization specialization);

}