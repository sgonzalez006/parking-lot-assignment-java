package parking;

public class ParkingLot {

    private final ParkingSlot[] slots;

    public ParkingLot(int totalSlots, int smallPct, int largePct, int oversizePct) {
        slots = new ParkingSlot[totalSlots];

        int smallCount = totalSlots * smallPct / 100;
        int largeCount = totalSlots * largePct / 100;
        int oversizeCount = totalSlots - smallCount - largeCount;

        int index = 0;
        for (int i = 0; i < smallCount; i++)
            slots[index] = new ParkingSlot(++index, SlotSize.SMALL);

        for (int i = 0; i < largeCount; i++)
            slots[index] = new ParkingSlot(++index, SlotSize.LARGE);

        for (int i = 0; i < oversizeCount; i++)
            slots[index] = new ParkingSlot(++index, SlotSize.OVERSIZE);
    }

    public boolean parkVehicle(Vehicle vehicle) {
        for (ParkingSlot slot : slots) {
            if (slot.isAvailable() && slot.canFitVehicle(vehicle)) {
                slot.park(vehicle);
                return true;
            }
        }
        return false;
    }

    public boolean removeVehicle(String licensePlate) {
        for (ParkingSlot slot : slots) {
            if (!slot.isAvailable()
                    && slot.getVehicle().getLicensePlate().equalsIgnoreCase(licensePlate)) {
                slot.removeVehicle();
                return true;
            }
        }
        return false;
    }

    public void displayStatus() {
        System.out.println("\n================ PARKING LOT STATUS ================");
        System.out.printf("%-6s %-10s %-12s %-15s %-20s %-20s%n",
                "Slot", "Size", "Status", "License Plate", "Entry Time", "Exit Time");

        for (ParkingSlot slot : slots) {
            System.out.println(slot.toTableRow());
        }
        System.out.println("===================================================");
    }

    // ✅ NEW: Summary Feature
    public void displaySummary() {
        int small = 0, large = 0, oversize = 0;

        for (ParkingSlot slot : slots) {
            if (slot.isAvailable()) {
                switch (slot.getSize()) {
                    case SMALL -> small++;
                    case LARGE -> large++;
                    case OVERSIZE -> oversize++;
                }
            }
        }

        System.out.println("\n========== PARKING LOT SUMMARY ==========");
        System.out.println("Available SMALL slots:    " + small);
        System.out.println("Available LARGE slots:    " + large);
        System.out.println("Available OVERSIZE slots: " + oversize);
        System.out.println("----------------------------------------");
        System.out.println("Total available slots:    " + (small + large + oversize));
        System.out.println("========================================");
    }
}
