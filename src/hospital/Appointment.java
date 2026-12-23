package hospital;

import java.time.LocalDateTime;

public class Appointment {
    private final String id;
    private final Patient patient;
    private final Doctor doctor;
    private final LocalDateTime dateTime;
    private boolean cancelled;

    public Appointment(String id, Patient patient, Doctor doctor, LocalDateTime dateTime) {
        this.id = id;
        this.patient = patient;
        this.doctor = doctor;
        this.dateTime = dateTime;
    }

    public String getId() { return id; }
    public Patient getPatient() { return patient; }
    public Doctor getDoctor() { return doctor; }
    public LocalDateTime getDateTime() { return dateTime; }
    public boolean isCancelled() { return cancelled; }
    public void cancel() { cancelled = true; }

    public void displayDetails() {
        System.out.printf("%s | Patient: %s (%s) | Doctor: %s (%s) | %s | %s%n",
                id, patient.getName(), patient.getId(), doctor.getName(), doctor.getId(),
                dateTime, cancelled ? "CANCELLED" : "BOOKED");
    }
}
