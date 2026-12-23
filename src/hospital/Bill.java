package hospital;

public class Bill implements Billable {
    private final String id;
    private final Patient patient;
    private final double consultationCharge;
    private final double roomCharge;
    private final double medicineCharge;

    public Bill(String id, Patient patient, double consultationCharge,
                double roomCharge, double medicineCharge) {
        this.id = id;
        this.patient = patient;
        this.consultationCharge = requireAmount(consultationCharge);
        this.roomCharge = requireAmount(roomCharge);
        this.medicineCharge = requireAmount(medicineCharge);
    }

    private static double requireAmount(double amount) {
        if (!Double.isFinite(amount) || amount < 0) {
            throw new IllegalArgumentException("Charges must be non-negative numbers.");
        }
        return amount;
    }

    public String getId() { return id; }
    public Patient getPatient() { return patient; }

    @Override
    public double calculateTotal() {
        return consultationCharge + roomCharge + medicineCharge;
    }

    public void displayDetails() {
        System.out.printf("%nBill %s for %s (%s)%nConsultation: %.2f%nRoom: %.2f%n"
                        + "Medicine: %.2f%nTOTAL: %.2f%n",
                id, patient.getName(), patient.getId(), consultationCharge,
                roomCharge, medicineCharge, calculateTotal());
    }
}
