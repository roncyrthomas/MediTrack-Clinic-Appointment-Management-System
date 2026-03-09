package main.java.com.airtribe.meditrack.repository;
import main.java.com.airtribe.meditrack.entity.Patient;

import java.util.List;

public interface PatientRepository extends Repository<Patient> {

    List<Patient> findByName(String name);

    List<Patient> findByAgeRange(int minAge, int maxAge);

}