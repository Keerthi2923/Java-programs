import java.util.Scanner;
public class PrimeSearch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter starting number: ");
        int a = sc.nextInt();
        System.out.print("Enter ending number: ");
        int b = sc.nextInt();
        for (int n = a; n <= b; n++) {
            if (n < 2) {
                continue;
            }
            int count = 0;
            for (int i = 2; i <= n / 2; i++) {
                if (n % i == 0) {
                    count++;
                    break;
                }
            }
            if (count > 0) {
                continue;
            }
            System.out.print(n + " ");
            if (n == b) {
                break;
            }
        }
        sc.close();
    }
}