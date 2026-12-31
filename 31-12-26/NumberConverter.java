import java.util.Scanner;
public class NumberConverter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Decimal Number: ");
        int n = sc.nextInt();
        System.out.println("1. Binary");
        System.out.println("2. Octal");
        System.out.println("3. Hexadecimal");
        System.out.print("Enter your choice: ");
        int ch = sc.nextInt();
        String s = "";
        int base = 0;
        switch (ch) {
            case 1:
                base = 2;
                break;
            case 2:
                base = 8;
                break;
            case 3:
                base = 16;
                break;
            default:
                System.out.println("Invalid Choice");
        }
        if (base != 0) {
            if (n == 0) {
                s = "0";
            }
            while (n > 0) {
                int r = n % base;
                if (r < 10) {
                    s = r + s;
                } else {
                    s = (char)(r + 55) + s;
                }
                n = n / base;
            }
            System.out.println("Result: " + s);
        }
        sc.close();
    }
}