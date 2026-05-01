package lab11;

import java.util.Scanner;

public class t3 {

    static class Login<T> {
        private final T username;
        private final T password;

        Login(T username, T password) {
            this.username = username;
            this.password = password;
        }

        boolean validate(T enteredUsername, T enteredPassword) {
            return this.username.equals(enteredUsername) && this.password.equals(enteredPassword);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Login<String> account = new Login<>("admin", "1234");

        System.out.print("Enter Username: ");
        String enteredUsername = scanner.nextLine();

        System.out.print("Enter Password: ");
        String enteredPassword = scanner.nextLine();

        if (account.validate(enteredUsername, enteredPassword)) {
            System.out.println("\nLogin Successful! Welcome, " + enteredUsername + "!");
        } else {
            System.out.println("\nInvalid Username or Password. Terminating program...");
            System.exit(0);
        }

        scanner.close();
    }
}
