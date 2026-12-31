import java.util.Scanner;
public class StudentMarks {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int sum = 0;
        int count = 0;
        for (int i = 1; i <= 10; i++) {
            System.out.print("Enter mark of student " + i + ": ");
            int m = sc.nextInt();
            if (m == -1) {
                break;
            }
            if (m < 0 || m > 100) {
                System.out.println("Invalid Mark");
                continue;
            }
            sum = sum + m;
            count++;
        }
        if (count > 0) {
            System.out.println("Average: " + (sum / (double)count));
        } else {
            System.out.println("No valid marks entered");
        }
        sc.close();
    }
}