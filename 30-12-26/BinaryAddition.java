import java.util.Scanner;
public class BinaryAddition {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first binary number: ");
        String a = sc.next();
        System.out.print("Enter second binary number: ");
        String b = sc.next();
        int i = a.length() - 1;
        int j = b.length() - 1;
        int c = 0;
        String sum = "";
        while (i >= 0 || j >= 0 || c > 0) {
            int x = 0;
            int y = 0;
            if (i >= 0) {
                x = a.charAt(i) - '0';
                i--;
            }
            if (j >= 0) {
                y = b.charAt(j) - '0';
                j--;
            }
            int s = x + y + c;
            int r = s % 2;
            c = s / 2;
            sum = r + sum;
        }
        System.out.println("Binary Sum: " + sum);
        sc.close();
    }
}