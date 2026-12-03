public class GradeProcessor {
    static void processStudent(String name, int m1, int m2,
                               int m3, double w1,
                               double w2, double w3) {
        double average = (m1 * w1 + m2 * w2 + m3 * w3)
                         / (w1 + w2 + w3);
        String grade = average >= 90 ? "A" :
                       average >= 75 ? "B" :
                       average >= 60 ? "C" : "F";
        boolean pass = average >= 40 &&
                ((m1 >= 35 && m2 >= 35) ||
                 (m1 >= 35 && m3 >= 35) ||
                 (m2 >= 35 && m3 >= 35));
        System.out.println("\nStudent: " + name);
        System.out.println("Average: " + average);
        System.out.println("Grade: " + grade);
        System.out.println("Result: " + (pass ? "PASS" : "FAIL"));
    }
    public static void main(String[] args) {
        double w1 = 1.0;
        double w2 = 1.0;
        double w3 = 1.0;
        processStudent("Arun", 95, 92, 90, w1, w2, w3);
        processStudent("Bala", 80, 78, 75, w1, w2, w3);
        processStudent("Charan", 60, 65, 55, w1, w2, w3);
        processStudent("David", 90, 20, 30, w1, w2, w3);
    }
}
