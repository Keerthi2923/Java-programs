import java.util.Scanner;
public class HexadecimalEvenOdd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a hexadecimal number: ");
        String h = sc.next();
        char last = h.charAt(h.length() - 1);
        if (last == '0' || last == '2' || last == '4' || last == '6' || last == '8' || last == 'A' || last == 'C' || last == 'E' || last == 'a' || last == 'c' || last == 'e') {
            System.out.println("Even Number");
        } else {
            System.out.println("Odd Number");
        }
        sc.close();
    }
}