abstract class Vehicle {
    final String registrationNumber;
    double rentalRate;

    Vehicle(String registrationNumber, double rentalRate) {
        this.registrationNumber = registrationNumber;
        this.rentalRate = rentalRate;
    }

    abstract double calculateRental(int days);

    void display() {
        System.out.println("Registration Number: " + registrationNumber);
        System.out.println("Rental Amount: Rs. " + calculateRental(3));
    }
}

class Car extends Vehicle {
    Car(String registrationNumber, double rentalRate) {
        super(registrationNumber, rentalRate);
    }

    double calculateRental(int days) {
        return rentalRate * days + 500;
    }
}

class Bike extends Vehicle {
    Bike(String registrationNumber, double rentalRate) {
        super(registrationNumber, rentalRate);
    }

    double calculateRental(int days) {
        return rentalRate * days;
    }
}

public class VehicleRentalApplication {
    public static void main(String[] args) {
        Vehicle v1 = new Car("TN01AB1234", 2000);
        Vehicle v2 = new Bike("TN02CD5678", 500);

        v1.display();
        System.out.println();
        v2.display();
    }
}