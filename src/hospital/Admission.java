package hospital;

import java.time.LocalDate;

public class Admission {
    private final String id;
    private final Patient patient;
    private final String roomNumber;
    private final LocalDate admissionDate;
    private LocalDate dischargeDate;

    public Admission(String id, Patient patient, String roomNumber) {
        this.id = id;
        this.patient = patient;
        this.roomNumber = roomNumber;
        this.admissionDate = LocalDate.now();
    }

    public String getId() { return id; }
    public Patient getPatient() { return patient; }
    public String getRoomNumber() { return roomNumber; }
    public LocalDate getAdmissionDate() { return admissionDate; }
    public boolean isActive() { return dischargeDate == null; }
    public LocalDate getDischargeDate() { return dischargeDate; }

    public void discharge() {
        if (!isActive()) throw new IllegalStateException("Admission is already discharged.");
        dischargeDate = LocalDate.now();
    }

    public long getBillableDays() {
        long days = java.time.temporal.ChronoUnit.DAYS.between(admissionDate,
                isActive() ? LocalDate.now() : dischargeDate);
        return Math.max(1, days + 1);
    }
}
