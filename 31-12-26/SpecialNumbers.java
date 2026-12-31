public class SpecialNumbers {
    public static void main(String[] args) {
        int count = 0;
        for (int n = 1; n <= 1000; n++) {
            int temp = n;
            int sum = 0;
            while (temp > 0) {
                int r = temp % 10;
                sum = sum + r;
                temp = temp / 10;
            }
            if (sum % 5 != 0) {
                continue;
            }
            System.out.println(n);
            count++;
            if (count == 5) {
                break;
            }
        }
    }
}