class Vehicle {
    static {
        System.out.println("Vehicle static block");
    }
    {
        System.out.println("Vehicle instance block");
    }
    Vehicle(String name) {
        System.out.println("Vehicle constructor");
        describe();
    }
    void describe() {
        System.out.println("Vehicle description");
    }
}
class Car extends Vehicle {
    int wheels;
    static {
        System.out.println("Car static block");
    }
    {
        System.out.println("Car instance block");
    }
    Car() {
        this(4);
        System.out.println("Car no-arg constructor");
    }
    Car(int wheels) {
        super("Generic");
        this.wheels = wheels;
        System.out.println("Car parameterized constructor");
    }
    @Override
    void describe() {
        System.out.println("Car description, wheels = " + wheels);
    }
}
public class InitializationDemo {
    public static void main(String[] args) {
        System.out.println("First Object:");
        Car c1 = new Car();
        System.out.println("\nSecond Object:");
        Car c2 = new Car();
    }
}
