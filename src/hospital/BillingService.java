package hospital;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class BillingService {
    private final List<Bill> bills = new ArrayList<>();
    private final AtomicInteger nextId = new AtomicInteger(1);
    private static final double CONSULTATION_FEE = 50.00;
    private static final double ROOM_RATE_PER_DAY = 120.00;

    public Bill generate(Patient patient, Admission admission, double medicineCharge) {
        double roomCharge = admission == null ? 0
                : admission.getBillableDays() * ROOM_RATE_PER_DAY;
        Bill bill = new Bill(String.format("B%03d", nextId.getAndIncrement()),
                patient, CONSULTATION_FEE, roomCharge, medicineCharge);
        bills.add(bill);
        return bill;
    }
}
