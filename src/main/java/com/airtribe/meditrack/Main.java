package main.java.com.airtribe.meditrack;

import main.java.com.airtribe.meditrack.entity.*;
import main.java.com.airtribe.meditrack.enums.Specialization;
import main.java.com.airtribe.meditrack.factory.BillFactory;
import main.java.com.airtribe.meditrack.factory.EmergencyBillFactory;
import main.java.com.airtribe.meditrack.factory.InsuranceBillFactory;
import main.java.com.airtribe.meditrack.factory.StandardBillFactory;
import main.java.com.airtribe.meditrack.repository.*;
import main.java.com.airtribe.meditrack.services.*;
import main.java.com.airtribe.meditrack.util.CSVUtil;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static boolean isDirty = false;

    private static PatientService patientService;
    private static DoctorService doctorService;
    private static AppointmentService appointmentService;

    private static PatientRepository patientRepository;
    private static DoctorRepository doctorRepository;
    private static AppointmentRepository appointmentRepository;

    public static void main(String[] args) {

        initializeSystem();

        while (true) {

            System.out.println("\n====== MAIN MENU ======");
            System.out.println("1. Patient Management");
            System.out.println("2. Doctor Management");
            System.out.println("3. Appointment Management");
            System.out.println("4. Billing");
            System.out.println("5. Search");
            System.out.println("6. Save Data");
            System.out.println("0. Exit");

            int choice = readInt();

            switch (choice) {

                case 1 -> patientMenu();
                case 2 -> doctorMenu();
                case 3 -> appointmentMenu();
                case 4 -> billingMenu();
                case 5 -> searchMenu();
                case 6 -> saveData();
                case 0 -> exitSystem();

                default -> System.out.println("Invalid option");
            }
        }
    }

    private static void initializeSystem() {

        patientRepository = new InMemoryPatientRepository();
        doctorRepository = new InMemoryDoctorRepository();
        appointmentRepository = new InMemoryAppointmentRepository();

        StandardBillFactory billFactory = new StandardBillFactory();

        patientService = new PatientService(patientRepository);
        doctorService = new DoctorService(doctorRepository);
        appointmentService =
                new AppointmentService(
                        appointmentRepository,
                        patientRepository,
                        doctorRepository,
                        billFactory
                );

        while (true) {

            System.out.println("====== MediTrack ======");
            System.out.println("1. Load saved data");
            System.out.println("2. Start new session");
            System.out.println("0. Exit");

            int choice = readInt();

            switch (choice) {

                case 1 -> {

                    boolean filesExist =
                            CSVUtil.filesExist();

                    if (!filesExist) {

                        System.out.println("No saved data found.");
                        System.out.println("Starting new session instead.");

                        return;
                    }

                    System.out.println("Loading saved data...");

                    CSVUtil.loadPatients(patientRepository);
                    CSVUtil.loadDoctors(doctorRepository);
                    CSVUtil.loadAppointments(
                            appointmentRepository,
                            patientRepository,
                            doctorRepository
                    );

                    return;
                }

                case 2 -> {
                    System.out.println("Starting new session...");
                    return;
                }

                case 0 -> {
                    System.out.println("Exiting MediTrack.");
                    System.exit(0);
                }

                default -> System.out.println("Invalid option.");
            }
        }
    }

    private static void patientMenu() {

        while (true) {

            System.out.println("\n--- PATIENT MANAGEMENT ---");
            System.out.println("1. Add Patient");
            System.out.println("2. View Patient");
            System.out.println("3. List All Patients");
            System.out.println("4. Search Patient by Name");
            System.out.println("5. Search Patient by Age Range");
            System.out.println("6. View Patient History");
            System.out.println("0. Back");

            int choice = readInt();

            switch (choice) {

                case 1 -> addPatient();
                case 2 -> viewPatient();
                case 3 -> listPatients();
                case 4 -> searchPatientByName();
                case 5 -> searchPatientByAge();
                case 6 -> patientHistory();
                case 0 -> { return; }

                default -> System.out.println("Invalid option");
            }
        }
    }

    private static void doctorMenu() {

        while (true) {

            System.out.println("\n--- DOCTOR MANAGEMENT ---");
            System.out.println("1. Add Doctor");
            System.out.println("2. View Doctor");
            System.out.println("3. List All Doctors");
            System.out.println("4. Search Doctor by Name");
            System.out.println("5. Search Doctor by Specialization");
            System.out.println("6. Update Consultation Fee");
            System.out.println("7. View Doctor Schedule");
            System.out.println("0. Back");

            int choice = readInt();

            switch (choice) {

                case 1 -> addDoctor();
                case 2 -> viewDoctor();
                case 3 -> listDoctors();
                case 4 -> searchDoctorByName();
                case 5 -> searchDoctorBySpecialization();
                case 6 -> updateDoctorFee();
                case 7 -> doctorSchedule();
                case 0 -> { return; }

                default -> System.out.println("Invalid option");
            }
        }
    }

    private static void appointmentMenu() {

        while (true) {

            System.out.println("\n--- APPOINTMENT MANAGEMENT ---");
            System.out.println("1. Book Appointment");
            System.out.println("2. Confirm Appointment");
            System.out.println("3. Cancel Appointment");
            System.out.println("4. View All Appointments");
            System.out.println("5. View Doctor Appointments");
            System.out.println("6. View Patient Appointments");
            System.out.println("0. Back");

            int choice = readInt();

            switch (choice) {

                case 1 -> bookAppointment();
                case 2 -> confirmAppointment();
                case 3 -> cancelAppointment();
                case 4 -> viewAppointments();
                case 5 -> doctorSchedule();
                case 6 -> patientHistory();
                case 0 -> { return; }

                default -> System.out.println("Invalid option");
            }
        }
    }

    private static void billingMenu() {

        while (true) {

            System.out.println("\n--- BILLING ---");
            System.out.println("1. Generate Bill");
            System.out.println("2. View Bill");
            System.out.println("0. Back");

            int choice = readInt();

            switch (choice) {

                case 1 -> generateBill();
                case 2 -> viewBill();
                case 0 -> { return; }

                default -> System.out.println("Invalid option");
            }
        }
    }

    private static void searchMenu() {

        while (true) {

            System.out.println("\n--- SEARCH ---");
            System.out.println("1. Search Patient by Name");
            System.out.println("2. Search Doctor by Name");
            System.out.println("3. Search Doctor by Specialization");
            System.out.println("0. Back");

            int choice = readInt();

            switch (choice) {

                case 1 -> searchPatientByName();
                case 2 -> searchDoctorByName();
                case 3 -> searchDoctorBySpecialization();
                case 0 -> { return; }

                default -> System.out.println("Invalid option");
            }
        }
    }

    private static void addPatient() {

        System.out.print("Patient ID: ");
        String id = scanner.nextLine();

        System.out.print("Name: ");
        String name = scanner.nextLine();

        System.out.print("Age: ");
        int age = readInt();

        Patient patient = new Patient(id, name, age);
        patientService.addPatient(patient);

        isDirty = true;

        System.out.println("Patient added.");
    }

    private static void addDoctor() {

        System.out.print("Doctor ID: ");
        String id = scanner.nextLine();

        System.out.print("Name: ");
        String name = scanner.nextLine();

        System.out.print("Age: ");
        int age = readInt();

        System.out.println("Specializations:");
        for (Specialization s : Specialization.values()) {
            System.out.println(s);
        }

        System.out.print("Specialization: ");
        Specialization specialization =
                Specialization.valueOf(scanner.nextLine());

        System.out.print("Consultation Fee: ");
        double fee = scanner.nextDouble();
        scanner.nextLine();

        Doctor doctor =
                new Doctor(id, name, age, specialization, fee);

        doctorService.addDoctor(doctor);

        isDirty = true;

        System.out.println("Doctor added.");
    }

    private static void bookAppointment() {

        System.out.print("Appointment ID: ");
        String id = scanner.nextLine();

        System.out.print("Patient ID: ");
        String patientId = scanner.nextLine();

        System.out.print("Doctor ID: ");
        String doctorId = scanner.nextLine();

        LocalDateTime time = LocalDateTime.now();

        Appointment appointment =
                appointmentService.createAppointment(
                        id,
                        patientId,
                        doctorId,
                        time
                );

        isDirty = true;

        System.out.println("Appointment created: " + appointment);
    }

    private static void confirmAppointment() {

        System.out.print("Appointment ID: ");
        String id = scanner.nextLine();

        Appointment a =
                appointmentRepository.findById(id);

        if (a != null) {
            a.confirm();
            isDirty = true;
            System.out.println("Appointment confirmed.");
        }
    }

    private static void cancelAppointment() {

        System.out.print("Appointment ID: ");
        String id = scanner.nextLine();

        appointmentService.cancelAppointment(id);

        isDirty = true;

        System.out.println("Appointment cancelled.");
    }

    private static void viewAppointments() {

        List<Appointment> list =
                appointmentService.getAllAppointments();

        list.forEach(System.out::println);
    }

    private static void generateBill() {

        System.out.print("Appointment ID: ");
        String id = scanner.nextLine();

        System.out.println("Billing Type:");
        System.out.println("1. Standard Billing");
        System.out.println("2. Emergency Billing");
        System.out.println("3. Insurance Billing");

        int choice = readInt();

        BillFactory factory;

        if (choice == 1) {
            factory = new StandardBillFactory();
        }
        else if (choice == 2) {
            factory = new EmergencyBillFactory();
        }
        else if (choice == 3) {
            factory = new InsuranceBillFactory();
        }
        else {
            System.out.println("Invalid billing type.");
            return;
        }

        Bill bill = appointmentService.generateBill(id, factory);

        System.out.println("Bill generated:");
        System.out.println(bill);
    }
    private static void viewBill() {

        System.out.print("Appointment ID: ");
        String id = scanner.nextLine();

        Appointment appointment =
                appointmentRepository.findById(id);

        if (appointment != null && appointment.getBill() != null) {
            System.out.println(appointment.getBill());
        } else {
            System.out.println("Bill not found.");
        }
    }

    private static void listPatients() {

        List<Patient> list =
                patientRepository.findAll().stream().toList();

        list.forEach(System.out::println);
    }

    private static void listDoctors() {

        List<Doctor> list =
                doctorRepository.findAll().stream().toList();

        list.forEach(System.out::println);
    }

    private static void viewPatient() {

        System.out.print("Patient ID: ");
        String id = scanner.nextLine();

        System.out.println(patientRepository.findById(id));
    }

    private static void viewDoctor() {

        System.out.print("Doctor ID: ");
        String id = scanner.nextLine();

        System.out.println(doctorRepository.findById(id));
    }

    private static void searchPatientByName() {

        System.out.print("Name: ");
        String name = scanner.nextLine();

        patientService.searchByName(name)
                .forEach(System.out::println);
    }

    private static void searchPatientByAge() {

        System.out.print("Min age: ");
        int min = readInt();

        System.out.print("Max age: ");
        int max = readInt();

        patientService.searchByAgeRange(min, max)
                .forEach(System.out::println);
    }

    private static void searchDoctorByName() {

        System.out.print("Name: ");
        String name = scanner.nextLine();

        doctorService.searchDoctorByName(name)
                .forEach(System.out::println);
    }

    private static void searchDoctorBySpecialization() {

        System.out.print("Specialization: ");
        Specialization s =
                Specialization.valueOf(scanner.nextLine());

        doctorService.searchBySpecialization(s)
                .forEach(System.out::println);
    }

    private static void updateDoctorFee() {

        while (true) {

            System.out.print("Enter Doctor ID: ");
            String id = scanner.nextLine();

            if (!doctorRepository.exists(id)) {

                System.out.println("Doctor not found.");

                System.out.print("Try again? (1 = Yes, 0 = No): ");
                int choice = scanner.nextInt();
                scanner.nextLine();

                if (choice == 0) {
                    return;
                }

                continue;
            }

            System.out.print("Enter new Consultation Fee: ");
            double fee = scanner.nextDouble();
            scanner.nextLine();

            doctorService.updateConsultationFee(id, fee);

            System.out.println("Consultation fee updated successfully.");

            return;
        }
    }

    private static void doctorSchedule() {

        System.out.print("Doctor ID: ");
        String id = scanner.nextLine();

        appointmentService.findAppointmentsByDoctor(id)
                .forEach(System.out::println);
    }

    private static void patientHistory() {

        System.out.print("Patient ID: ");
        String id = scanner.nextLine();

        appointmentService.getPatientHistory(id)
                .forEach(System.out::println);
    }

    private static void saveData() {

        System.out.println("Saving data...");

         CSVUtil.savePatients(patientRepository);
         CSVUtil.saveDoctors(doctorRepository);
         CSVUtil.saveAppointments(appointmentRepository);

        isDirty = false;

        System.out.println("Data saved.");
    }

    private static void exitSystem() {

        if (isDirty) {

            System.out.println("Unsaved changes detected.");
            System.out.println("Auto-saving before exit...");

            saveData();
        }

        System.out.println("Exiting MediTrack.");

        System.exit(0);
    }

    private static int readInt() {

        int value = scanner.nextInt();
        scanner.nextLine();
        return value;
    }
}