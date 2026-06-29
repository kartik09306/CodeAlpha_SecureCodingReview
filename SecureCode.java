import java.util.Scanner;

public class SecureCode {

    private static final String CORRECT_PASSWORD = "StrongPassword@123";

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int attempts = 3;

        while (attempts > 0) {

            System.out.print("Enter Password: ");
            String password = sc.nextLine();

            if (password.equals(CORRECT_PASSWORD)) {
                System.out.println("Login Successful");
                break;
            }

            attempts--;

            if (attempts > 0) {
                System.out.println("Invalid Password. Attempts left: " + attempts);
            } else {
                System.out.println("Account Locked.");
            }
        }

        sc.close();
    }
}