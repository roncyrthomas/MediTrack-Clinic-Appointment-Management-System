package main.java.com.airtribe.meditrack.util;

import main.java.com.airtribe.meditrack.entity.Appointment;
import main.java.com.airtribe.meditrack.entity.Doctor;
import main.java.com.airtribe.meditrack.entity.Patient;
import main.java.com.airtribe.meditrack.enums.AppointmentStatus;
import main.java.com.airtribe.meditrack.enums.Specialization;
import main.java.com.airtribe.meditrack.repository.AppointmentRepository;
import main.java.com.airtribe.meditrack.repository.DoctorRepository;
import main.java.com.airtribe.meditrack.repository.PatientRepository;

import java.io.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class CSVUtil {

   private static final String PATIENT_FILE = "patients.csv";
        private static final String DOCTOR_FILE = "doctors.csv";
        private static final String APPOINTMENT_FILE = "appointments.csv";



        public static void loadPatients(PatientRepository repo) {

            try (BufferedReader br = new BufferedReader(new FileReader(PATIENT_FILE))) {

                String line;

                while ((line = br.readLine()) != null) {

                    String[] data = line.split(",");

                    String id = data[0];
                    String name = data[1];
                    int age = Integer.parseInt(data[2]);

                    Patient patient = new Patient(id, name, age);

                    repo.save(id, patient);
                }

            } catch (IOException e) {
                System.out.println("No patient data found.");
            }
        }

        public static void loadDoctors(DoctorRepository repo) {

            try (BufferedReader br = new BufferedReader(new FileReader(DOCTOR_FILE))) {

                String line;

                while ((line = br.readLine()) != null) {

                    String[] data = line.split(",");

                    String id = data[0];
                    String name = data[1];
                    int age = Integer.parseInt(data[2]);
                    Specialization specialization =
                            Specialization.valueOf(data[3]);
                    double fee = Double.parseDouble(data[4]);

                    Doctor doctor =
                            new Doctor(id, name, age, specialization, fee);

                    repo.save(id, doctor);
                }

            } catch (IOException e) {
                System.out.println("No doctor data found.");
            }
        }

        public static void loadAppointments(
                AppointmentRepository repo,
                PatientRepository patientRepo,
                DoctorRepository doctorRepo) {

            try (BufferedReader br =
                         new BufferedReader(new FileReader(APPOINTMENT_FILE))) {

                String line;

                while ((line = br.readLine()) != null) {

                    String[] data = line.split(",");

                    String id = data[0];
                    String patientId = data[1];
                    String doctorId = data[2];
                    LocalDateTime time = LocalDateTime.parse(data[3]);
                    AppointmentStatus status =
                            AppointmentStatus.valueOf(data[4]);

                    Patient patient = patientRepo.findById(patientId);
                    Doctor doctor = doctorRepo.findById(doctorId);

                    Appointment appointment =
                            new Appointment(id, patient, doctor, time);

                    if (status == AppointmentStatus.CONFIRMED)
                        appointment.confirm();

                    if (status == AppointmentStatus.CANCELLED)
                        appointment.cancel();

                    repo.save(id, appointment);
                }

            } catch (IOException e) {
                System.out.println("No appointment data found.");
            }
        }


    public static void writeCSV(String filePath, List<String[]> rows) {

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {

            for (String[] row : rows) {

                String line = String.join(",", row);

                writer.write(line);
                writer.newLine();
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    public static boolean filesExist() {

        File patients = new File("patients.csv");
        File doctors = new File("doctors.csv");
        File appointments = new File("appointments.csv");

        return patients.exists() &&
                doctors.exists() &&
                appointments.exists();
    }
    public static void savePatients(PatientRepository repo) {

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(PATIENT_FILE))) {

            for (Patient p : repo.findAll()) {

                bw.write(
                        p.getId() + "," +
                                p.getName() + "," +
                                p.getAge()
                );

                bw.newLine();
            }

        } catch (IOException e) {
            System.out.println("Error saving patients.");
        }
    }

    public static void saveDoctors(DoctorRepository repo) {

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(DOCTOR_FILE))) {

            for (Doctor d : repo.findAll()) {

                bw.write(
                        d.getId() + "," +
                                d.getName() + "," +
                                d.getAge() + "," +
                                d.getSpecialization() + "," +
                                d.getConsultationFee()
                );

                bw.newLine();
            }

        } catch (IOException e) {
            System.out.println("Error saving doctors.");
        }
    }

    public static void saveAppointments(AppointmentRepository repo) {

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(APPOINTMENT_FILE))) {

            for (Appointment a : repo.findAll()) {

                bw.write(
                        a.getAppointmentId() + "," +
                                a.getPatient().getId() + "," +
                                a.getDoctor().getId() + "," +
                                a.getAppointmentTime() + "," +
                                a.getStatus()
                );

                bw.newLine();
            }

        } catch (IOException e) {
            System.out.println("Error saving appointments.");
        }
    }

}