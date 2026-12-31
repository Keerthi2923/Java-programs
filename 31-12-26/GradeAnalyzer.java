import java.util.Scanner;
public class GradeAnalyzer {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Grade (A/B/C/D/F): ");
        char g = Character.toUpperCase(sc.next().charAt(0));
        switch (g) {
            case 'A':
                System.out.println("Excellent Performance");
                System.out.println("Keep up the good work");
                break;
            case 'B':
                System.out.println("Very Good Performance");
                System.out.println("Keep improving");
                break;
            case 'C':
                System.out.println("Good Performance");
                System.out.println("Practice more");
                break;
            case 'D':
                System.out.println("Average Performance");
                System.out.println("Work harder");
                break;
            case 'F':
                System.out.println("Failed");
                System.out.println("Try again");
                break;
            default:
                System.out.println("Invalid Grade");
        }
        sc.close();
    }
}