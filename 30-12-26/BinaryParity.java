import java.util.Scanner;
public class BinaryParity {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a decimal number: ");
        int n = sc.nextInt();
        String b = "";
        int count = 0;
        if (n == 0) {
            b = "0";
        }
        while (n > 0) {
            int r = n % 2;
            b = r + b;
            if (r == 1) {
                count++;
            }
            n = n / 2;
        }
        System.out.println("Binary Number: " + b);
        System.out.println("Number of 1s: " + count);
        if (count % 2 == 0) {
            System.out.println("Number of 1s is Even");
        } else {
            System.out.println("Number of 1s is Odd");
        }
        sc.close();
    }
}