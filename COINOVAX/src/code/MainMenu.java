package code;
import model.User;

import java.util.Scanner;

public class MainMenu {
    private Scanner scanner;
    private User currentUser;
    private inputValidator inputvalidator;
    private Deshbord  deshbord;
    public MainMenu(){
        this.scanner = new Scanner(System.in);

    }


    // to start app
    public void start() {
        while (true) {
            if (curruntUser == null)
                showmenu();
            else
                deshbord.showDashboard();
        }
    }
    public void clear(){
        for(int i=0;i<30;i++) System.out.println();
    }

    public void showmenu(){
     clear();

        System.out.println("╔══════════════════════════════════════════════════════╗");
        System.out.println("║            💰COINOVAX YOUR FINANCE MANAGER           ║");
        System.out.println("╠══════════════════════════════════════════════════════╣");
        System.out.println("║                                                      ║");
        System.out.println("║               Welcome! Please select:                ║");
        System.out.println("║                                                      ║");
        System.out.println("║  [1] 🔐 Login                                        ║");
        System.out.println("║  [2] 📝 Register                                     ║");
        System.out.println("║  [3] 🔑 Forgot Password                              ║");
        System.out.println("║  [4] 🚪 Exit                                         ║");
        System.out.println("║                                                      ║");
        System.out.println("╚══════════════════════════════════════════════════════╝");
        System.out.print("\n➜ Select Option: ");
        int choice = getIntInput(1,4);
        switch (choice) {
            case 1:
                // login
                break;
            case 2:
                // regoister
                break;
            case 3:
                //forgotPassword();
                break;
            default:
                System.out.println("\nThank you for using CoinovaX! Goodbye! 👋");
                System.exit(0);
                break;
        }
        }

    private void pause() {
        System.out.print("\nPress Enter to continue...");
        scanner.nextLine();
    }
    private int getIntInput(int min, int max) {
        while (true) {
            try {
                return inputvalidator.getValidatedChoice(min,max);
            } catch (NumberFormatException e) {
                System.out.print("❌ Invalid number! Please enter again: ");
                pause();
            }
        }
    }
}
