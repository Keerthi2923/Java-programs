import java.util.Scanner;
public class DecimalToHexadecimal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a Decimal Number: ");
        int decimal = sc.nextInt();
        String hexadecimal = "";
        if (decimal == 0) {
            hexadecimal = "0";
        } else {
            while (decimal > 0) {
                int remainder = decimal % 16;

                if (remainder < 10) {
                    hexadecimal = remainder + hexadecimal;
                } else {
                    hexadecimal = (char) ('A' + remainder - 10) + hexadecimal;
                }
                decimal = decimal / 16;
            }
        }
        System.out.println("Hexadecimal Number: " + hexadecimal);
        sc.close();
    }
}