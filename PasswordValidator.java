import java.util.Scanner;

public class PasswordValidator {

    static String checkPassword(String pwd) {
        if (pwd.length() < 8) {
            return "Too short. Password must be at least 8 characters.";
        }

        boolean upperFound = false;
        boolean digitFound = false;

        for (int idx = 0; idx < pwd.length(); idx++) {
            char c = pwd.charAt(idx);
            if (Character.isUpperCase(c)) upperFound = true;
            if (Character.isDigit(c)) digitFound = true;
        }

        if (!upperFound && !digitFound) {
            return "Need at least one uppercase letter and one digit.";
        } else if (!upperFound) {
            return "Need at least one uppercase letter.";
        } else if (!digitFound) {
            return "Need at least one digit.";
        }

        return "ok";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String pwd;

        System.out.println("SafeLog - Password Strength Checker");
        System.out.println("Rules: min 8 characters, one uppercase, one digit");

        while (true) {
            System.out.print("\nEnter your password: ");
            pwd = sc.nextLine();

            String msg = checkPassword(pwd);
            if (msg.equals("ok")) {
                System.out.println("Password accepted. You're good to go!");
                break;
            } else {
                System.out.println(msg);
            }
        }
    }
}
