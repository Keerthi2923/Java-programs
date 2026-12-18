
class Vehicle {

    protected void startEngine() {
        System.out.println("Vehicle engine started");
    }

    protected double calculateMileage() {
        return 0;
    }

    public void displayVehicleDetails() {
        System.out.println("Vehicle Details");
    }

    public final void serviceVehicle() {
        System.out.println("Vehicle servicing completed");
    }
}

class PetrolCar extends Vehicle {

    @Override
    public void startEngine() {
        System.out.println("Petrol engine ignition started");
    }

    @Override
    public double calculateMileage() {
        return 18.5;
    }

    @Override
    public void displayVehicleDetails() {
        System.out.println("Petrol Car");
    }
}

class ElectricCar extends Vehicle {

    @Override
    public void startEngine() {
        System.out.println("Electric motor activated");
    }

    @Override
    public double calculateMileage() {
        return 8.5;
    }

    @Override
    public void displayVehicleDetails() {
        System.out.println("Electric Car");
    }
}

class HybridCar extends Vehicle {

    @Override
    public void startEngine() {
        System.out.println("Petrol and Electric engines activated");
    }

    @Override
    public double calculateMileage() {
        return 25.0;
    }

    @Override
    public void displayVehicleDetails() {
        System.out.println("Hybrid Car");
    }
}

public class VehicleControlSystem {
    public static void main(String[] args) {

        Vehicle v;

        v = new PetrolCar();
        v.displayVehicleDetails();
        v.startEngine();
        System.out.println("Mileage: "
                + v.calculateMileage() + " km/litre");
        v.serviceVehicle();

        System.out.println();

        v = new ElectricCar();
        v.displayVehicleDetails();
        v.startEngine();
        System.out.println("Mileage: "
                + v.calculateMileage() + " km/kWh");
        v.serviceVehicle();

        System.out.println();

        v = new HybridCar();
        v.displayVehicleDetails();
        v.startEngine();
        System.out.println("Mileage: "
                + v.calculateMileage() + " km/unit");
        v.serviceVehicle();
    }
}
