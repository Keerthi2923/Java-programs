import java.util.Scanner;
public class NumberAnalyzer {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        System.out.println("1. Positive or Negative");
        System.out.println("2. Even or Odd");
        System.out.println("3. Divisible by 5");
        System.out.println("4. Palindrome");
        System.out.print("Enter choice: ");
        int ch = sc.nextInt();
        switch (ch) {
            case 1:
                if (n > 0) {
                    System.out.println("Positive Number");
                } else if (n < 0) {
                    System.out.println("Negative Number");
                } else {
                    System.out.println("Zero");
                }
                break;
            case 2:
                if (n % 2 == 0) {
                    System.out.println("Even Number");
                } else {
                    System.out.println("Odd Number");
                }
                break;
            case 3:
                if (n % 5 == 0) {
                    System.out.println("Divisible by 5");
                } else {
                    System.out.println("Not Divisible by 5");
                }
                break;
            case 4:
                int temp = n;
                int rev = 0;
                while (temp > 0) {
                    int r = temp % 10;
                    rev = rev * 10 + r;
                    temp = temp / 10;
                }
                if (n >= 0 && n == rev) {
                    System.out.println("Palindrome Number");
                } else {
                    System.out.println("Not a Palindrome");
                }
                break;
            default:
                System.out.println("Invalid Choice");
        }
        sc.close();
    }
}