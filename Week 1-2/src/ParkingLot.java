import java.util.*;

class ParkingSpot {
    String license;
    long entryTime;
    String status;

    ParkingSpot() {
        status = "EMPTY";
    }
}

public class ParkingLot {

    ParkingSpot[] table;
    int size = 500;
    int occupied = 0;

    ParkingLot() {
        table = new ParkingSpot[size];
        for (int i = 0; i < size; i++) {
            table[i] = new ParkingSpot();
        }
    }

    int hash(String plate) {
        return Math.abs(plate.hashCode()) % size;
    }

    void parkVehicle(String plate) {
        int index = hash(plate);
        int probes = 0;

        while (table[index].status.equals("OCCUPIED")) {
            index = (index + 1) % size;
            probes++;
        }

        table[index].license = plate;
        table[index].entryTime = System.currentTimeMillis();
        table[index].status = "OCCUPIED";
        occupied++;

        System.out.println("Assigned spot #" + index + " (" + probes + " probes)");
    }

    void exitVehicle(String plate) {
        int index = hash(plate);

        while (!table[index].status.equals("EMPTY")) {
            if (plate.equals(table[index].license)) {

                long duration = (System.currentTimeMillis() - table[index].entryTime) / 60000;
                double fee = duration * 0.1;

                table[index].status = "DELETED";
                occupied--;

                System.out.println("Spot #" + index + " freed, Duration: " + duration + " mins, Fee: $" + fee);
                return;
            }
            index = (index + 1) % size;
        }

        System.out.println("Vehicle not found");
    }

    void getStatistics() {
        double occupancy = (occupied * 100.0) / size;
        System.out.println("Occupancy: " + occupancy + "%");
    }

    public static void main(String[] args) {

        ParkingLot lot = new ParkingLot();

        lot.parkVehicle("ABC-1234");
        lot.parkVehicle("ABC-1235");
        lot.parkVehicle("XYZ-9999");

        lot.exitVehicle("ABC-1234");

        lot.getStatistics();
    }
}