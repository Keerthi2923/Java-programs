abstract class Employee {
    final String policyCode;
    String name;
    int absentDays;
    double salary;

    Employee(String policyCode, String name, int absentDays, double salary) {
        this.policyCode = policyCode;
        this.name = name;
        this.absentDays = absentDays;
        this.salary = salary;
    }

    void recordAttendance() {
        System.out.println("Employee: " + name);
        System.out.println("Absent Days: " + absentDays);
    }

    abstract double calculateDeduction();

    void generateReport() {
        recordAttendance();
        System.out.println("Policy Code: " + policyCode);
        System.out.println("Salary Deduction: Rs. " + calculateDeduction());
        System.out.println("Remaining Salary: Rs. " + (salary - calculateDeduction()));
    }
}

class PermanentEmployee extends Employee {
    PermanentEmployee(String code, String name, int absentDays, double salary) {
        super(code, name, absentDays, salary);
    }

    double calculateDeduction() {
        return absentDays * (salary / 30);
    }
}

class ContractEmployee extends Employee {
    ContractEmployee(String code, String name, int absentDays, double salary) {
        super(code, name, absentDays, salary);
    }

    double calculateDeduction() {
        return absentDays * 500;
    }
}

public class EmployeeAttendanceSystem {
    public static void main(String[] args) {
        Employee e1 = new PermanentEmployee("P101", "Arun", 2, 30000);
        Employee e2 = new ContractEmployee("C102", "Priya", 3, 20000);

        e1.generateReport();

        System.out.println();

        e2.generateReport();
    }
}