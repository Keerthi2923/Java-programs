import java.util.Scanner;
public class OctalToHexadecimal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Octal Number: ");
        int o = sc.nextInt();
        int d = 0;
        int p = 1;
        while (o > 0) {
            int r = o % 10;
            d = d + r * p;
            p = p * 8;
            o = o / 10;
        }
        String h = "";
        while (d > 0) {
            int r = d % 16;
            if (r < 10) {
                h = r + h;
            } else {
                h = (char)(r + 55) + h;
            }
            d = d / 16;
        }
        System.out.println("Hexadecimal Number: " + h);
        sc.close();
    }
}