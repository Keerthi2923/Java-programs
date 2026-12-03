class Vehicle {
    String plate;
    String type;
    String ownerName;
    Vehicle(String plate) {
        this(plate, "Car");
    }
    Vehicle(String plate, String type) {
        this(plate, type, "Unknown");
    }
    Vehicle(String plate, String type, String ownerName) {
        this.plate = plate;
        this.type = type;
        this.ownerName = ownerName;
    }
    Vehicle(Vehicle v) {
        this(v.plate, v.type, v.ownerName);
    }
    void display() {
        System.out.println(plate + " | " +
                type + " | " + ownerName);
    }
}
class ParkingTicket {
    static final int VALET = 1;
    static final int COVERED = 2;
    static final int EV_CHARGING = 4;
    Vehicle vehicle;
    int extras;
    long parkingMinutes;
    ParkingTicket(Vehicle vehicle, int extras) {
        this.vehicle = vehicle;
        this.extras = extras;
    }
    int getRate() {
        return vehicle.type.equalsIgnoreCase("Bike") ? 10 :
               vehicle.type.equalsIgnoreCase("EV") ? 15 : 20;
    }
    long calculate(long minutes) {
        if (minutes < 0) {
            throw new IllegalArgumentException(
                    "Invalid parking duration");
        }
        parkingMinutes = minutes;
        long hours = minutes / 60 +
                (minutes % 60 == 0 ? 0 : 1);
        long fee = hours * getRate();
        if ((extras & VALET) != 0) {
            fee += 50;
        }
        if ((extras & COVERED) != 0) {
            fee += 30;
        }
        if ((extras & EV_CHARGING) != 0) {
            fee += 40;
        }
        return fee;
    }
    long calculateFee(int hours) {
        return calculate((long) hours * 60);
    }
    long calculateFee(long minutes) {
        return calculate(minutes);
    }
    long calculateFee(long entry, long exit) {
        if (exit < entry) {
            throw new IllegalArgumentException(
                    "Exit time cannot be earlier than entry time");
        }
        long milliseconds = exit - entry;
        long minutes = milliseconds / 60000 +
                (milliseconds % 60000 == 0 ? 0 : 1);
        return calculateFee(minutes);
    }
    long calculateFee(String code) {
        long fee = calculate(parkingMinutes);
        if ("STUDENT".equalsIgnoreCase(code)) {
            fee = fee * 90 / 100;
        }
        return fee;
    }
}
public class ParkingDemo {
    public static void main(String[] args) {
        Vehicle v1 = new Vehicle("TN01AB1234");
        Vehicle v2 = new Vehicle("TN02CD5678", "Bike");
        Vehicle v3 = new Vehicle("TN03EF9012", "EV", "Arun");
        Vehicle v4 = new Vehicle("TN04GH3456", "Car", "Bala");
        Vehicle v5 = new Vehicle(v3);
        Vehicle[] vehicles = {v1, v2, v3, v4, v5};
        System.out.println("Vehicle Details:");
        for (Vehicle v : vehicles) {
            v.display();
        }
        ParkingTicket t1 = new ParkingTicket(v1, 0);
        ParkingTicket t2 = new ParkingTicket(v2, ParkingTicket.VALET);
        ParkingTicket t3 = new ParkingTicket(v3,
                ParkingTicket.EV_CHARGING);
        ParkingTicket t4 = new ParkingTicket(v4,
                ParkingTicket.COVERED);
        ParkingTicket t5 = new ParkingTicket(v5, 0);
        System.out.println("\nParking Fees:");
        System.out.println("Car: Rs. " + t1.calculateFee(2));
        System.out.println("Bike: Rs. " + t2.calculateFee(90L));
        System.out.println("EV: Rs. " + t3.calculateFee(120L));
        System.out.println("Car: Rs. " + t4.calculateFee(3));
        long entry = 1000000L;
        long exit = entry + 2L * 60 * 60 * 1000;
        System.out.println("EV: Rs. " +
                t5.calculateFee(entry, exit));
        System.out.println("Discounted EV: Rs. " +
                t5.calculateFee("STUDENT"));
    }
}
