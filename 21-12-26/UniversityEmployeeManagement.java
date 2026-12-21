abstract class Employee {
    final int employeeId;
    final String name;

    Employee(int employeeId, String name) {
        this.employeeId = employeeId;
        this.name = name;
    }

    abstract double calculateSalary();

    void display() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Name: " + name);
        System.out.println("Salary: Rs. " + calculateSalary());
    }
}

class TeachingStaff extends Employee {
    double basicSalary;
    double allowance;

    TeachingStaff(int id, String name, double basicSalary, double allowance) {
        super(id, name);
        this.basicSalary = basicSalary;
        this.allowance = allowance;
    }

    double calculateSalary() {
        return basicSalary + allowance;
    }
}

class AdministrativeStaff extends Employee {
    double basicSalary;
    double overtimePay;

    AdministrativeStaff(int id, String name, double basicSalary, double overtimePay) {
        super(id, name);
        this.basicSalary = basicSalary;
        this.overtimePay = overtimePay;
    }

    double calculateSalary() {
        return basicSalary + overtimePay;
    }
}

public class UniversityEmployeeManagement {
    public static void main(String[] args) {
        Employee e1 = new TeachingStaff(101, "Arun", 30000, 5000);
        Employee e2 = new AdministrativeStaff(102, "Priya", 25000, 3000);

        e1.display();
        System.out.println();
        e2.display();
    }
}