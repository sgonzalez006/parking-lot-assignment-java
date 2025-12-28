package parking;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ParkingSlot {

    private final int slotNumber;
    private final SlotSize size;
    private Vehicle vehicle;
    private LocalDateTime entryTime;
    private LocalDateTime exitTime;

    public ParkingSlot(int slotNumber, SlotSize size) {
        this.slotNumber = slotNumber;
        this.size = size;
    }

    public boolean isAvailable() {
        return vehicle == null;
    }

    public SlotSize getSize() {
        return size;
    }

    public boolean canFitVehicle(Vehicle vehicle) {
        return switch (vehicle.getType()) {
            case SMALL -> true;
            case LARGE -> size != SlotSize.SMALL;
            case OVERSIZE -> size == SlotSize.OVERSIZE;
        };
    }

    public void park(Vehicle vehicle) {
        this.vehicle = vehicle;
        this.entryTime = LocalDateTime.now();
        this.exitTime = null;
    }

    public void removeVehicle() {
        this.exitTime = LocalDateTime.now();
        this.vehicle = null;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public String toTableRow() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        String license = isAvailable() ? "-" : vehicle.getLicensePlate();

        return String.format(
                "%-6d %-10s %-12s %-15s %-20s %-20s",
                slotNumber,
                size,
                isAvailable() ? "Available" : "Occupied",
                license,
                entryTime == null ? "-" : entryTime.format(fmt),
                exitTime == null ? "-" : exitTime.format(fmt)
        );
    }
}
