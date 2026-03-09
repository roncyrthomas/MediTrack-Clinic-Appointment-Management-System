package main.java.com.airtribe.meditrack.entity;

import main.java.com.airtribe.meditrack.enums.AppointmentStatus;

import java.time.LocalDateTime;

public class Appointment implements Cloneable {

    private String appointmentId;
    private Patient patient;
    private Doctor doctor;
    private LocalDateTime appointmentTime;
    private AppointmentStatus status;
    private Bill bill;

    public Appointment(String appointmentId,
                       Patient patient,
                       Doctor doctor,
                       LocalDateTime appointmentTime) {

        this.appointmentId = appointmentId;
        this.patient = patient;
        this.doctor = doctor;
        this.appointmentTime = appointmentTime;
        this.status = AppointmentStatus.PENDING;
    }

    public String getAppointmentId() {
        return appointmentId;
    }

    public Patient getPatient() {
        return patient;
    }

    public Doctor getDoctor() {
        return doctor;
    }

    public LocalDateTime getAppointmentTime() {
        return appointmentTime;
    }

    public AppointmentStatus getStatus() {
        return status;
    }

    public Bill getBill() {
        return bill;
    }

    public void confirm() {
        this.status = AppointmentStatus.CONFIRMED;
    }

    public void cancel() {
        this.status = AppointmentStatus.CANCELLED;
    }

    public void setBill(Bill bill) {
        this.bill = bill;
    }

    @Override
    public Appointment clone() {

        try {

            Appointment cloned = (Appointment) super.clone();

            // deep clone patient
            cloned.patient = this.patient.clone();

            return cloned;

        } catch (CloneNotSupportedException e) {
            throw new RuntimeException("Cloning appointment failed");
        }
    }

    @Override
    public String toString() {
        return "Appointment{" +
                "appointmentId='" + appointmentId + '\'' +
                ", patient=" + patient.getName() +
                ", doctor=" + doctor.getName() +
                ", appointmentTime=" + appointmentTime +
                ", status=" + status +
                '}';
    }
}