import java.util.Scanner;
public class BinaryToDecimal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a binary number: ");
        String b = sc.next();
        int d = 0;
        int p = 1;
        for (int i = b.length() - 1; i >= 0; i--) {
            int r = b.charAt(i) - '0';
            d = d + r * p;
            p = p * 2;
        }
        System.out.println("Decimal Number: " + d);
        sc.close();
    }
}