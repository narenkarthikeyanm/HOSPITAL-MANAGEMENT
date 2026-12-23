package hospital;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

public class AdmissionService {
    private final List<Admission> admissions = new ArrayList<>();
    private final Set<String> rooms = new LinkedHashSet<>(Arrays.asList(
            "101", "102", "103", "104", "105"));
    private final AtomicInteger nextId = new AtomicInteger(1);

    public Admission admit(Patient patient) {
        for (Admission admission : admissions) {
            if (admission.isActive() && admission.getPatient().getId().equals(patient.getId())) {
                throw new IllegalArgumentException("This patient is already admitted.");
            }
        }
        String room = null;
        for (String available : rooms) {
            if (isRoomAvailable(available)) {
                room = available;
                break;
            }
        }
        if (room == null) throw new IllegalStateException("No rooms are currently available.");

        Admission admission = new Admission(
                String.format("I%03d", nextId.getAndIncrement()), patient, room);
        admissions.add(admission);
        return admission;
    }

    public List<Admission> getAll() { return new ArrayList<>(admissions); }

    public List<String> getAvailableRooms() {
        List<String> available = new ArrayList<>();
        for (String room : rooms) if (isRoomAvailable(room)) available.add(room);
        return available;
    }

    private boolean isRoomAvailable(String room) {
        for (Admission admission : admissions) {
            if (admission.isActive() && admission.getRoomNumber().equals(room)) return false;
        }
        return true;
    }

    public boolean discharge(String admissionId) {
        for (Admission admission : admissions) {
            if (admission.getId().equalsIgnoreCase(admissionId.trim()) && admission.isActive()) {
                admission.discharge();
                return true;
            }
        }
        return false;
    }

    public Admission findActiveByPatient(String patientId) {
        for (Admission admission : admissions) {
            if (admission.isActive()
                    && admission.getPatient().getId().equalsIgnoreCase(patientId.trim())) {
                return admission;
            }
        }
        return null;
    }
}
