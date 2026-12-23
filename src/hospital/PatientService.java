package hospital;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class PatientService {
    private final List<Patient> patients = new ArrayList<>();
    private final AtomicInteger nextId = new AtomicInteger(1);

    public Patient add(String name, String phone, int age) {
        Patient patient = new Patient(String.format("P%03d", nextId.getAndIncrement()),
                name, phone, age);
        patients.add(patient);
        return patient;
    }

    public List<Patient> getAll() { return new ArrayList<>(patients); }

    public Patient findById(String id) {
        for (Patient patient : patients) {
            if (patient.getId().equalsIgnoreCase(id.trim())) return patient;
        }
        return null;
    }

    // Overloaded search: by name or by age.
    public List<Patient> search(String name) {
        List<Patient> matches = new ArrayList<>();
        for (Patient patient : patients) {
            if (patient.getName().toLowerCase().contains(name.trim().toLowerCase())) {
                matches.add(patient);
            }
        }
        return matches;
    }

    public List<Patient> search(int age) {
        List<Patient> matches = new ArrayList<>();
        for (Patient patient : patients) if (patient.getAge() == age) matches.add(patient);
        return matches;
    }

    public boolean delete(String id) {
        Patient patient = findById(id);
        return patient != null && patients.remove(patient);
    }
}
