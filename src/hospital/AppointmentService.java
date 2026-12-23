package hospital;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class AppointmentService {
    private final List<Appointment> appointments = new ArrayList<>();
    private final AtomicInteger nextId = new AtomicInteger(1);

    public Appointment book(Patient patient, Doctor doctor, LocalDateTime dateTime) {
        for (Appointment appointment : appointments) {
            if (!appointment.isCancelled()
                    && appointment.getDoctor().getId().equals(doctor.getId())
                    && appointment.getDateTime().equals(dateTime)) {
                throw new IllegalArgumentException("That doctor already has an appointment at this time.");
            }
        }
        Appointment appointment = new Appointment(
                String.format("A%03d", nextId.getAndIncrement()), patient, doctor, dateTime);
        appointments.add(appointment);
        return appointment;
    }

    public List<Appointment> getAll() { return new ArrayList<>(appointments); }

    public boolean cancel(String id) {
        for (Appointment appointment : appointments) {
            if (appointment.getId().equalsIgnoreCase(id.trim()) && !appointment.isCancelled()) {
                appointment.cancel();
                return true;
            }
        }
        return false;
    }
}
