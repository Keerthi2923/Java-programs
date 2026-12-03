public class Student1 {
    int rollNo;
    String name;
    String course;
    double fees;
    String email;
    Student1(int rollNo, String name) {
        this(rollNo, name, "General");
    }
    Student1(int rollNo, String name, String course) {
        this(rollNo, name, course, 50000.0);
    }
    Student1(int rollNo, String name, String course, double fees) {
        this(rollNo, name, course, fees,
             name.toLowerCase().replace(" ", "") +
             rollNo + "@student.com");
    }
    Student1(int rollNo, String name, String course,
            double fees, String email) {
        this.rollNo = rollNo;
        this.name = name;
        this.course = course;
        this.fees = fees;
        this.email = email;
    }
    Student1(Student1 s) {
        this(s.rollNo, s.name, s.course, s.fees, s.email);
    }
    void setName(String name) {
        this.name = name;
    }
    void display() {
        System.out.println("\nRoll Number: " + rollNo);
        System.out.println("Name: " + name);
        System.out.println("Course: " + course);
        System.out.println("Fees: " + fees);
        System.out.println("Email: " + email);
    }
    public static void main(String[] args) {
        Student1 s1 = new Student1(101, "Arun");
        Student1 s2 = new Student1(102, "Bala", "Java");
        Student1 s3 = new Student1(103, "Charan",
                                 "Python", 60000);
        Student1 s4 = new Student1(104, "David",
                                 "AI", 70000,
                                 "david@gmail.com");
        Student1 s5 = new Student1(s3);
        System.out.println("Original Student:");
        s3.display();
        System.out.println("\nCopied Student:");
        s5.display();
        s3.setName("Kumar");
        System.out.println("\nAfter changing original:");
        s3.display();
        System.out.println("\nCopied student remains unchanged:");
        s5.display();
    }
}
