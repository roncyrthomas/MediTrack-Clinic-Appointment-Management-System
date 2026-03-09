package main.java.com.airtribe.meditrack.services;



import main.java.com.airtribe.meditrack.entity.Doctor;
import main.java.com.airtribe.meditrack.enums.Specialization;
import main.java.com.airtribe.meditrack.repository.DoctorRepository;

import java.util.List;

public class DoctorService {

    private final DoctorRepository doctorRepository;

    public DoctorService(DoctorRepository doctorRepository) {
        this.doctorRepository = doctorRepository;
    }


    public void addDoctor(Doctor doctor) {

        if (doctorRepository.exists(doctor.getId())) {
            throw new RuntimeException("Doctor already exists");
        }

        doctorRepository.save(doctor.getId(), doctor);
    }

    public void updateConsultationFee(String id, double consultationFee) {

        Doctor doctor = doctorRepository.findById(id);

        if (doctor == null) {
            throw new RuntimeException("Doctor not found");
        }

        doctor.setConsultationFee(consultationFee);
    }


    public Doctor getDoctorById(String id) {
        return doctorRepository.findById(id);
    }


    public void deleteDoctor(String id) {

        if (!doctorRepository.exists(id)) {
            throw new RuntimeException("Doctor not found");
        }

        doctorRepository.delete(id);
    }


    public List<Doctor> searchDoctorByName(String name) {
        return doctorRepository.findByName(name);
    }


    public List<Doctor> searchBySpecialization(Specialization specialization) {
        return doctorRepository.findBySpecialization(specialization);
    }

    public List<Doctor> getAllDoctors() {
        return doctorRepository.findAll().stream().toList();
    }
}