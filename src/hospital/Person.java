package hospital;

public abstract class Person {
    private final String id;
    private String name;
    private String phone;

    protected Person(String id, String name, String phone) {
        this.id = requireText(id, "ID");
        setName(name);
        setPhone(phone);
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getPhone() { return phone; }

    public void setName(String name) { this.name = requireText(name, "Name"); }
    public void setPhone(String phone) { this.phone = requireText(phone, "Phone"); }

    protected static String requireText(String value, String field) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(field + " cannot be empty.");
        }
        return value.trim();
    }

    public abstract void displayDetails();
}
