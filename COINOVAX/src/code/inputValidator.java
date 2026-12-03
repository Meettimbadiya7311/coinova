package code;

import java.util.Scanner;
// this is for input only btween renge
// if reqirment is string and not enterd string use to velidet it.
class inputValidator {

     int getValidatedChoice( int min, int max) {
        Scanner sc=new Scanner(System.in);
        String input;
        int choice;
        boolean isValid;

        while (true) {

            input = sc.nextLine();
            isValid = true;

            // Step 1: Check empty input
            if (input.length() == 0)  {  //
                System.out.print("✖ Invalid Input cannot be empty. Enter again: ");
                continue;
            }

            // Step 2: Check each character is digit
            for (int i = 0; i < input.length(); i++) {
                char ch = input.charAt(i);
                if (ch < '0' || ch > '9') {
                    isValid = false;
                    break;
                }
            }

            if (!isValid) {
                System.out.print("✖ Invalid Input. Enter numbers only: ");
                continue;
            }

            // Step 3: Convert String to int manually
            choice = 0;
            for (int i = 0; i < input.length(); i++) {
                choice = choice * 10 + (input.charAt(i) - '0');
            }

            // Step 4: Range validation
            if (choice >= min && choice <= max) {
                return choice;
            } else {
                System.out.print("Enter a number between " + min + " and " + max + ": ");

            }
        }
    }
    String getValidatedString() {
        Scanner sc=new Scanner(System.in);
        String input;
        boolean isValid;

        while (true) {

            input = sc.nextLine();
            isValid = true;

            // Step 1: Check empty input
            if (input.length() == 0) {
                System.out.print("✖ Invalid Input cannot be empty. Enter again: ");
                continue;
            }

            // Step 2: Check only alphabets and space
            for (int i = 0; i < input.length(); i++) {
                char ch = input.charAt(i);

                if (!( (ch >= 'A' && ch <= 'Z') ||
                        (ch >= 'a' && ch <= 'z') ||
                        ch == ' '||(ch >= '0' && ch <= '9'))) {
                    isValid = false;
                    break;
                }
            }

            if (!isValid) {
                System.out.print("✖ Invalid Input. Enter alphabets and number only: ");
                continue;
            }

            // Step 3: Valid string
            return input.trim();
        }
    }
}
