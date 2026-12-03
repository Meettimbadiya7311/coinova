package code;

import DAOS.UserDAO;
import exception.DatabaseException;
import exception.ValidationException;
import model.User;
import java.util.Scanner;

public class RegistrationPage {
    private Scanner scanner;
    private UserDAO userDAO;
    private void register() {
        clear();
        System.out.println("╔══════════════════════════════════════════════════════╗");
        System.out.println("║                     📝 REGISTER                       ║");
        System.out.println("╚══════════════════════════════════════════════════════╝");
        try {
            System.out.print("\n👤 Username: ");
            String username = scanner.nextLine().trim();
            Validation.validateUsername(username);

            System.out.print("🔑 Password: ");
            String password = scanner.nextLine().trim();
            Validation.validatePassword(password);

            System.out.print("📧 Email: ");
            String email = scanner.nextLine().trim();
            Validation.validateEmail(email);

            System.out.print("👤 Full Name: ");
            String fullName = scanner.nextLine().trim();
            Validation.validateFullName(fullName);

            System.out.print("❓ Security Question: ");
            String securityQuestion = scanner.nextLine().trim();

            System.out.print("🔑 Security Answer: ");
            String securityAnswer = scanner.nextLine().trim();

            User user = new User(username, password, email, fullName, securityQuestion, securityAnswer, "USER");
            userDAO.registerUser(user);
            System.out.println("\n✅ Registration successful! Please login.");
            pause();
        } catch (ValidationException | DatabaseException e) {
            System.out.println("\n❌ Error: " + e.getMessage());
            pause();
        }
    }
    public void clear(){
        for(int i=0;i<30;i++) System.out.println();
    }
    private void pause() {
        System.out.print("\nPress Enter to continue...");
        scanner.nextLine();
    }

}
