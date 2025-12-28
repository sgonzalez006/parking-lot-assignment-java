package parking;

import java.util.Scanner;

public class ParkingLotApp {

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {

            System.out.println("===== Parking Lot Setup =====");
            System.out.print("Total number of slots: ");
            int total = sc.nextInt();

            System.out.print("Small slots percentage: ");
            int smallPct = sc.nextInt();

            System.out.print("Large slots percentage: ");
            int largePct = sc.nextInt();

            System.out.print("Oversize slots percentage: ");
            int oversizePct = sc.nextInt();
            sc.nextLine();

            ParkingLot lot = new ParkingLot(total, smallPct, largePct, oversizePct);

            while (true) {
                System.out.println("\n========== MENU ==========");
                System.out.println("1. Park Vehicle");
                System.out.println("2. Remove Vehicle");
                System.out.println("3. Display Parking Lot Information");
                System.out.println("4. Slot Availability");
                System.out.println("5. Exit");
                System.out.print("Select option: ");

                String choice = sc.nextLine();

                switch (choice) {
                    case "1":
                        System.out.print("License Plate: ");
                        String plate = sc.nextLine();

                        System.out.print("Vehicle Type (SMALL/LARGE/OVERSIZE): ");
                        VehicleType type =
                                VehicleType.valueOf(sc.nextLine().toUpperCase());

                        System.out.println(
                                lot.parkVehicle(new Vehicle(plate, type))
                                        ? "✅ Vehicle parked successfully."
                                        : "❌ No available slot."
                        );
                        break;

                    case "2":
                        System.out.print("License Plate: ");
                        System.out.println(
                                lot.removeVehicle(sc.nextLine())
                                        ? "✅ Vehicle exited."
                                        : "❌ Vehicle not found."
                        );
                        break;

                    case "3":
                        lot.displayStatus();
                        break;

                    case "4":
                        lot.displaySummary();
                        break;

                    case "5":
                        System.out.println("Exiting system...");
                        return;

                    default:
                        System.out.println("Invalid selection.");
                }
            }
        }
    }
}
