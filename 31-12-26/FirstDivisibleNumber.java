public class FirstDivisibleNumber {
    public static void main(String[] args) {
        for (int n = 100; n <= 999; n++) {
            if (n % 7 != 0 || n % 11 != 0) {
                continue;
            }
            System.out.println("Number: " + n);
            break;
        }
    }
}