abstract class Device {
    final int deviceId;
    boolean isOn;

    Device(int deviceId) {
        this.deviceId = deviceId;
        isOn = false;
    }

    void switchOff() {
        isOn = false;
        System.out.println("Device Switched OFF");
    }

    abstract void switchOn();
}

class Light extends Device {
    Light(int id) {
        super(id);
    }

    void switchOn() {
        isOn = true;
        System.out.println("Light Switched ON");
    }
}

class Fan extends Device {
    Fan(int id) {
        super(id);
    }

    void switchOn() {
        isOn = true;
        System.out.println("Fan Switched ON at Normal Speed");
    }
}

class AirConditioner extends Device {
    AirConditioner(int id) {
        super(id);
    }

    void switchOn() {
        isOn = true;
        System.out.println("Air Conditioner Switched ON at 24 Degrees");
    }
}

public class SmartHomeAutomation {
    public static void main(String[] args) {
        Device d1 = new Light(101);
        Device d2 = new Fan(102);
        Device d3 = new AirConditioner(103);

        System.out.println("Device ID: " + d1.deviceId);
        d1.switchOn();
        d1.switchOff();

        System.out.println();

        System.out.println("Device ID: " + d2.deviceId);
        d2.switchOn();
        d2.switchOff();

        System.out.println();

        System.out.println("Device ID: " + d3.deviceId);
        d3.switchOn();
        d3.switchOff();
    }
}