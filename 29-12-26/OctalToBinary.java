import java.util.Scanner;
public class OctalToBinary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an Octal Number: ");
        int octal = sc.nextInt();
        int decimal = 0;
        int power = 1;
        while (octal > 0) {
            int remainder = octal % 10;
            decimal += remainder * power;
            power *= 8;
            octal /= 10;
        }
        String binary = "";
        if (decimal == 0) {
            binary = "0";
        } else {
            while (decimal > 0) {
                int remainder = decimal % 2;
                binary = remainder + binary;
                decimal /= 2;
            }
        }
        System.out.println("Binary Number: " + binary);
        sc.close();
    }
}