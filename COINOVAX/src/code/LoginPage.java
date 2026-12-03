package code;
import DAOS.*;
import model.*;
import exception.DatabaseException;

import java.util.Scanner;

public class LoginPage {
        private Scanner scanner;
        private UserDAO userDAO;
    private User currentUser;


    public void clear(){
        for(int i=0;i<30;i++) System.out.println();
    }

    private void login() {
        clear();
        System.out.println("╔══════════════════════════════════════════════════════╗");
        System.out.println("║                      🔐 LOGIN                         ║");
        System.out.println("╚══════════════════════════════════════════════════════╝");
        System.out.print("\n👤 Username: ");
        String username = scanner.nextLine().trim();
        System.out.print("🔑 Password: ");
        String password = scanner.nextLine().trim();

        try {
            User user = userDAO.loginUser(username, password);
            if (user != null) {
                currentUser = user;
                System.out.println("\n✅ Login successful! Welcome " + user.getFullName() + "!");
                pause();
            } else {
                System.out.println("\n❌ Invalid username or password!");
                pause();
            }
        } catch (DatabaseException e) {
            System.out.println("\n❌ Error: " + e.getMessage());
            pause();
        }
    }
    private void pause() {
        System.out.print("\nPress Enter to continue...");
        scanner.nextLine();
    }
}
