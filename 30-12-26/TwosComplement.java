import java.util.Scanner;
public class TwosComplement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a binary number: ");
        String b = sc.next();
        String comp = "";
        for (int i = 0; i < b.length(); i++) {
            if (b.charAt(i) == '0') {
                comp = comp + "1";
            } else {
                comp = comp + "0";
            }
        }
        String ans = "";
        int c = 1;
        for (int i = comp.length() - 1; i >= 0; i--) {
            int r = (comp.charAt(i) - '0') + c;
            ans = (r % 2) + ans;
            c = r / 2;
        }
        System.out.println("2's Complement: " + ans);
        
        String sum = "";
        c = 0;
        for (int i = b.length() - 1; i >= 0; i--) {
            int x = b.charAt(i) - '0';
            int y = ans.charAt(i) - '0';
            int r = x + y + c;
            sum = (r % 2) + sum;
            c = r / 2;
        }
        System.out.println("After Adding: " + sum);
        if (sum.equals("0".repeat(b.length()))) {
            System.out.println("Verified Successfully");
        }
        sc.close();
    }
}