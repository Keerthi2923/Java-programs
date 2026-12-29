import java.util.Scanner;
public class DecimalToOctal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a Decimal Number: ");
        int decimal = sc.nextInt();
        String octal = "";
        if (decimal == 0) {
            octal = "0";
        } else {
            while (decimal > 0) {
                int remainder = decimal % 8;
                octal = remainder + octal;
                decimal = decimal / 8;
            }
        }
        System.out.println("Octal Number: " + octal);
        sc.close();
    }
}