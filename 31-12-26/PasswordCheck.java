import java.util.Scanner;
public class PasswordCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String password = "java123";
        for (int i = 1; i <= 3; i++) {
            System.out.print("Enter password: ");
            String p = sc.next();
            if (p.equals(password)) {
                System.out.println("Login Successful");
                break;
            } else {
                System.out.println("Wrong Password");
            }
            if (i == 3) {
                System.out.println("Maximum Attempts Reached");
            }
        }
        sc.close();
    }
}