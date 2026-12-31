import java.util.Scanner;
public class ConsecutiveOnes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a decimal number: ");
        int n = sc.nextInt();
        String b = "";
        if (n == 0) {
            b = "0";
        }
        while (n > 0) {
            int r = n % 2;
            b = r + b;
            n = n / 2;
        }
        int count = 0;
        int max = 0;
        for (int i = 0; i < b.length(); i++) {
            if (b.charAt(i) == '1') {
                count++;
                if (count > max) {
                    max = count;
                }
            } else {
                count = 0;
            }
        }
        System.out.println("Binary Number: " + b);
        System.out.println("Maximum Consecutive 1s: " + max);
        sc.close();
    }
}