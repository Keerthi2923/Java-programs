import java.util.Scanner;
public class BinaryOverflow {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter bit size: ");
        int n = sc.nextInt();
        System.out.print("Enter first binary number: ");
        String a = sc.next();
        System.out.print("Enter second binary number: ");
        String b = sc.next();
        while (a.length() < n) {
            a = "0" + a;
        }
        while (b.length() < n) {
            b = "0" + b;
        }
        int c = 0;
        String sum = "";
        for (int i = n - 1; i >= 0; i--) {
            int x = a.charAt(i) - '0';
            int y = b.charAt(i) - '0';
            int s = x + y + c;
            sum = (s % 2) + sum;
            c = s / 2;
        }
        System.out.println("Binary Sum: " + sum);
        if (c == 1) {
            System.out.println("Overflow Occurred");
        } else {
            System.out.println("No Overflow");
        }
        sc.close();
    }
}