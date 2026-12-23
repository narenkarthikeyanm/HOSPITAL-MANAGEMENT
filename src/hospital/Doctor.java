package hospital;

public class Doctor extends Person {
    private String specialization;

    public Doctor(String id, String name, String phone, String specialization) {
        super(id, name, phone);
        setSpecialization(specialization);
    }

    public String getSpecialization() { return specialization; }

    public void setSpecialization(String specialization) {
        this.specialization = requireText(specialization, "Specialization");
    }

    @Override
    public void displayDetails() {
        System.out.printf("Doctor %s | %s | %s | Phone: %s%n",
                getId(), getName(), specialization, getPhone());
    }
}
