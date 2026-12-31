import java.util.Scanner;
public class BinarySubtraction {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first binary number: ");
        String a = sc.next();
        System.out.print("Enter second binary number: ");
        String b = sc.next();
        int n = Math.max(a.length(), b.length());
        while (a.length() < n) {
            a = "0" + a;
        }
        while (b.length() < n) {
            b = "0" + b;
        }
        String comp = "";
        for (int i = 0; i < n; i++) {
            if (b.charAt(i) == '0') {
                comp = comp + "1";
            } else {
                comp = comp + "0";
            }
        }
        String result = "";
        int c = 1;
        for (int i = n - 1; i >= 0; i--) {
            int x = comp.charAt(i) - '0';
            int s = x + c;
            result = (s % 2) + result;
            c = s / 2;
        }
        String ans = "";
        c = 0;
        for (int i = n - 1; i >= 0; i--) {
            int x = a.charAt(i) - '0';
            int y = result.charAt(i) - '0';
            int s = x + y + c;
            ans = (s % 2) + ans;
            c = s / 2;
        }
        if (c == 1) {
            System.out.println("Binary Difference: " + ans);
        } else {
            System.out.println("Result is negative.");
            System.out.println("2's Complement: " + ans);
        }
        sc.close();
    }
}