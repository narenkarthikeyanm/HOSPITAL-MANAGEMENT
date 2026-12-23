package hospital;

public class Patient extends Person {
    private int age;

    public Patient(String id, String name, String phone, int age) {
        super(id, name, phone);
        setAge(age);
    }

    public int getAge() { return age; }

    public void setAge(int age) {
        if (age < 0 || age > 130) {
            throw new IllegalArgumentException("Age must be between 0 and 130.");
        }
        this.age = age;
    }

    @Override
    public void displayDetails() {
        System.out.printf("Patient %s | %s | Age: %d | Phone: %s%n",
                getId(), getName(), age, getPhone());
    }
}
