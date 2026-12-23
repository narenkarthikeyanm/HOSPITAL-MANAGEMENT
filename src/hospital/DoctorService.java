package hospital;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class DoctorService {
    private final List<Doctor> doctors = new ArrayList<>();
    private final AtomicInteger nextId = new AtomicInteger(1);

    public Doctor add(String name, String phone, String specialization) {
        Doctor doctor = new Doctor(String.format("D%03d", nextId.getAndIncrement()),
                name, phone, specialization);
        doctors.add(doctor);
        return doctor;
    }

    public List<Doctor> getAll() { return new ArrayList<>(doctors); }

    public Doctor findById(String id) {
        for (Doctor doctor : doctors) {
            if (doctor.getId().equalsIgnoreCase(id.trim())) return doctor;
        }
        return null;
    }

    public List<Doctor> searchBySpecialization(String specialization) {
        List<Doctor> matches = new ArrayList<>();
        for (Doctor doctor : doctors) {
            if (doctor.getSpecialization().toLowerCase()
                    .contains(specialization.trim().toLowerCase())) matches.add(doctor);
        }
        return matches;
    }
}
