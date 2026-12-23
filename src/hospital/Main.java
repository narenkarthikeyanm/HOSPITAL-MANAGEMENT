package hospital;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner INPUT = new Scanner(System.in);
    private static final DateTimeFormatter DATE_TIME_FORMAT =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
    private static final PatientService PATIENTS = new PatientService();
    private static final DoctorService DOCTORS = new DoctorService();
    private static final AppointmentService APPOINTMENTS = new AppointmentService();
    private static final AdmissionService ADMISSIONS = new AdmissionService();
    private static final BillingService BILLING = new BillingService();

    public static void main(String[] args) {
        System.out.println("=== Hospital Management System ===");
        boolean running = true;
        while (running) {
            System.out.println("\n1. Patient management\n2. Doctor management"
                    + "\n3. Appointments\n4. Admissions\n5. Billing\n6. Exit");
            switch (readInt("Choose an option: ", 1, 6)) {
                case 1: patientMenu(); break;
                case 2: doctorMenu(); break;
                case 3: appointmentMenu(); break;
                case 4: admissionMenu(); break;
                case 5: createBill(); break;
                case 6: running = false; break;
                default: break;
            }
        }
        System.out.println("Thank you for using the Hospital Management System.");
    }

    private static void patientMenu() {
        while (true) {
            System.out.println("\n-- Patient Management --"
                    + "\n1. Add  2. View all  3. Search  4. Update  5. Delete  6. Back");
            int choice = readInt("Choose an option: ", 1, 6);
            if (choice == 6) return;
            switch (choice) {
                case 1:
                    Patient added = PATIENTS.add(readText("Name: "), readText("Phone: "),
                            readInt("Age: ", 0, 130));
                    System.out.println("Added patient: " + added.getId());
                    break;
                case 2: displayPeople(PATIENTS.getAll()); break;
                case 3:
                    System.out.println("1. Search by name  2. Search by age");
                    if (readInt("Search option: ", 1, 2) == 1) {
                        displayPeople(PATIENTS.search(readText("Name contains: ")));
                    } else {
                        displayPeople(PATIENTS.search(readInt("Age: ", 0, 130)));
                    }
                    break;
                case 4: updatePatient(); break;
                case 5:
                    if (PATIENTS.delete(readText("Patient ID: "))) System.out.println("Patient deleted.");
                    else System.out.println("Patient not found.");
                    break;
                default: break;
            }
        }
    }

    private static void updatePatient() {
        Patient patient = PATIENTS.findById(readText("Patient ID: "));
        if (patient == null) {
            System.out.println("Patient not found.");
            return;
        }
        patient.setName(readText("New name: "));
        patient.setPhone(readText("New phone: "));
        patient.setAge(readInt("New age: ", 0, 130));
        System.out.println("Patient updated.");
    }

    private static void doctorMenu() {
        while (true) {
            System.out.println("\n-- Doctor Management --\n1. Add  2. View all"
                    + "  3. Search by specialization  4. Back");
            int choice = readInt("Choose an option: ", 1, 4);
            if (choice == 4) return;
            switch (choice) {
                case 1:
                    Doctor doctor = DOCTORS.add(readText("Name: "), readText("Phone: "),
                            readText("Specialization: "));
                    System.out.println("Added doctor: " + doctor.getId());
                    break;
                case 2: displayPeople(DOCTORS.getAll()); break;
                case 3:
                    displayPeople(DOCTORS.searchBySpecialization(
                            readText("Specialization contains: ")));
                    break;
                default: break;
            }
        }
    }

    private static void appointmentMenu() {
        while (true) {
            System.out.println("\n-- Appointments --\n1. Book  2. View all  3. Cancel  4. Back");
            int choice = readInt("Choose an option: ", 1, 4);
            if (choice == 4) return;
            switch (choice) {
                case 1:
                    Patient patient = PATIENTS.findById(readText("Patient ID: "));
                    Doctor doctor = DOCTORS.findById(readText("Doctor ID: "));
                    if (patient == null || doctor == null) {
                        System.out.println("Patient or doctor not found.");
                        break;
                    }
                    try {
                        Appointment appointment = APPOINTMENTS.book(patient, doctor, readDateTime());
                        System.out.println("Appointment booked: " + appointment.getId());
                    } catch (IllegalArgumentException exception) {
                        System.out.println(exception.getMessage());
                    }
                    break;
                case 2:
                    if (APPOINTMENTS.getAll().isEmpty()) System.out.println("No appointments.");
                    for (Appointment item : APPOINTMENTS.getAll()) item.displayDetails();
                    break;
                case 3:
                    if (APPOINTMENTS.cancel(readText("Appointment ID: "))) {
                        System.out.println("Appointment cancelled.");
                    } else System.out.println("Active appointment not found.");
                    break;
                default: break;
            }
        }
    }

    private static void admissionMenu() {
        while (true) {
            System.out.println("\n-- Admissions --\n1. Admit patient  2. View admissions"
                    + "  3. Discharge  4. Available rooms  5. Back");
            int choice = readInt("Choose an option: ", 1, 5);
            if (choice == 5) return;
            switch (choice) {
                case 1:
                    Patient patient = PATIENTS.findById(readText("Patient ID: "));
                    if (patient == null) {
                        System.out.println("Patient not found.");
                        break;
                    }
                    try {
                        Admission admission = ADMISSIONS.admit(patient);
                        System.out.println("Admitted as " + admission.getId()
                                + " in room " + admission.getRoomNumber());
                    } catch (IllegalArgumentException | IllegalStateException exception) {
                        System.out.println(exception.getMessage());
                    }
                    break;
                case 2:
                    if (ADMISSIONS.getAll().isEmpty()) System.out.println("No admissions.");
                    for (Admission item : ADMISSIONS.getAll()) {
                        System.out.printf("%s | %s (%s) | Room %s | %s | Days: %d%n",
                                item.getId(), item.getPatient().getName(), item.getPatient().getId(),
                                item.getRoomNumber(), item.isActive() ? "ACTIVE" : "DISCHARGED",
                                item.getBillableDays());
                    }
                    break;
                case 3:
                    if (ADMISSIONS.discharge(readText("Admission ID: "))) {
                        System.out.println("Patient discharged.");
                    } else System.out.println("Active admission not found.");
                    break;
                case 4: System.out.println("Available rooms: " + ADMISSIONS.getAvailableRooms()); break;
                default: break;
            }
        }
    }

    private static void createBill() {
        Patient patient = PATIENTS.findById(readText("Patient ID: "));
        if (patient == null) {
            System.out.println("Patient not found.");
            return;
        }
        double medicineCharge = readDouble("Medicine charges: ");
        Admission admission = ADMISSIONS.findActiveByPatient(patient.getId());
        Bill bill = BILLING.generate(patient, admission, medicineCharge);
        bill.displayDetails();
    }

    private static void displayPeople(List<? extends Person> people) {
        if (people.isEmpty()) System.out.println("No matching records.");
        for (Person person : people) person.displayDetails();
    }

    private static String readText(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = INPUT.nextLine().trim();
            if (!value.isEmpty()) return value;
            System.out.println("Input cannot be empty. Try again.");
        }
    }

    private static int readInt(String prompt, int minimum, int maximum) {
        while (true) {
            System.out.print(prompt);
            try {
                int value = Integer.parseInt(INPUT.nextLine().trim());
                if (value >= minimum && value <= maximum) return value;
            } catch (NumberFormatException ignored) {
                // Reprompt on invalid numeric input.
            }
            System.out.printf("Enter a whole number from %d to %d.%n", minimum, maximum);
        }
    }

    private static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                double value = Double.parseDouble(INPUT.nextLine().trim());
                if (Double.isFinite(value) && value >= 0) return value;
            } catch (NumberFormatException ignored) {
                // Reprompt on invalid numeric input.
            }
            System.out.println("Enter a non-negative number.");
        }
    }

    private static LocalDateTime readDateTime() {
        while (true) {
            System.out.print("Date and time (yyyy-MM-dd HH:mm): ");
            try {
                return LocalDateTime.parse(INPUT.nextLine().trim(), DATE_TIME_FORMAT);
            } catch (DateTimeParseException exception) {
                System.out.println("Invalid date/time. Example: 2026-08-15 14:30");
            }
        }
    }
}
