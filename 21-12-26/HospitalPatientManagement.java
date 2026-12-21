abstract class Patient {
    final int patientId;
    String name;

    Patient(int patientId, String name) {
        this.patientId = patientId;
        this.name = name;
    }

    abstract double calculateTreatmentCharge();

    void display() {
        System.out.println("Patient ID: " + patientId);
        System.out.println("Patient Name: " + name);
        System.out.println("Treatment Charge: Rs. " + calculateTreatmentCharge());
    }
}

class Inpatient extends Patient {
    int days;
    double dailyCharge;

    Inpatient(int id, String name, int days, double dailyCharge) {
        super(id, name);
        this.days = days;
        this.dailyCharge = dailyCharge;
    }

    double calculateTreatmentCharge() {
        return days * dailyCharge;
    }
}

class Outpatient extends Patient {
    double consultationFee;
    double medicineCharge;

    Outpatient(int id, String name, double consultationFee, double medicineCharge) {
        super(id, name);
        this.consultationFee = consultationFee;
        this.medicineCharge = medicineCharge;
    }

    double calculateTreatmentCharge() {
        return consultationFee + medicineCharge;
    }
}

public class HospitalPatientManagement {
    public static void main(String[] args) {
        Patient p1 = new Inpatient(101, "Arun", 5, 2000);
        Patient p2 = new Outpatient(102, "Priya", 500, 1000);

        p1.display();
        System.out.println();
        p2.display();
    }
}