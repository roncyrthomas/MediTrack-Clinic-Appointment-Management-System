package main.java.com.airtribe.meditrack.services;

import main.java.com.airtribe.meditrack.entity.Appointment;
import main.java.com.airtribe.meditrack.entity.Bill;
import main.java.com.airtribe.meditrack.entity.Doctor;
import main.java.com.airtribe.meditrack.entity.Patient;
import main.java.com.airtribe.meditrack.factory.BillFactory;
import main.java.com.airtribe.meditrack.repository.AppointmentRepository;
import main.java.com.airtribe.meditrack.repository.DoctorRepository;
import main.java.com.airtribe.meditrack.repository.PatientRepository;

import java.time.LocalDateTime;
import java.util.List;

public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final PatientRepository patientRepository;
    private final DoctorRepository doctorRepository;
    private final BillFactory billFactory;

    public AppointmentService(
            AppointmentRepository appointmentRepository,
            PatientRepository patientRepository,
            DoctorRepository doctorRepository,
            BillFactory billFactory) {

        this.appointmentRepository = appointmentRepository;
        this.patientRepository = patientRepository;
        this.doctorRepository = doctorRepository;
        this.billFactory = billFactory;
    }


    public Appointment createAppointment(
            String appointmentId,
            String patientId,
            String doctorId,
            LocalDateTime time) {

        Patient patient = patientRepository.findById(patientId);

        if (patient == null) {
            throw new RuntimeException("Patient not found");
        }

        Doctor doctor = doctorRepository.findById(doctorId);

        if (doctor == null) {
            throw new RuntimeException("Doctor not found");
        }

        Appointment appointment =
                new Appointment(appointmentId, patient, doctor, time);

        appointment.confirm();

        appointmentRepository.save(appointmentId, appointment);

        return appointment;
    }

    public void cancelAppointment(String appointmentId) {

        Appointment appointment = appointmentRepository.findById(appointmentId);

        if (appointment == null) {
            throw new RuntimeException("Appointment not found");
        }

        appointment.cancel();
    }


    public List<Appointment> getAllAppointments() {

        return appointmentRepository
                .findAll()
                .stream()
                .toList();
    }


    public List<Appointment> findAppointmentsByPatient(String patientId) {

        if (!patientRepository.exists(patientId)) {
            throw new RuntimeException("Patient not found");
        }

        return appointmentRepository.findByPatient(patientId);
    }


    public List<Appointment> findAppointmentsByDoctor(String doctorId) {

        if (!doctorRepository.exists(doctorId)) {
            throw new RuntimeException("Doctor not found");
        }

        return appointmentRepository.findByDoctor(doctorId);
    }


    public List<Appointment> getPatientHistory(String patientId) {

        return appointmentRepository.findByPatient(patientId);
    }

    public Bill generateBill(String appointmentId, BillFactory billFactory) {

        Appointment appointment = appointmentRepository.findById(appointmentId);

        if (appointment == null) {
            throw new RuntimeException("Appointment not found");
        }

        double baseAmount = appointment.getDoctor().getConsultationFee();

        String billId = "BILL-" + appointmentId;

        Bill bill = billFactory.createBill(
                billId,
                appointment,
                baseAmount
        );

        appointment.setBill(bill);

        return bill;
    }
}