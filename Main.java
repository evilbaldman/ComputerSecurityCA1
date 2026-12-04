package org.example;
import java.io.File;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        menu();
    }

    public static void menu() {
        Scanner keyboard = new Scanner(System.in);

        String inputString = "";
        int choice;
        boolean isActive = true;

        while (isActive) {
            System.out.println("Encryption menu \n 1. Encrypt \n 2. Decrypt \n 3. Exit");
            choice = keyboard.nextInt();
            keyboard.nextLine();

            if (choice == 1) {
                System.out.println("You have chosen encryption.");

            } else if (choice == 2) {
                System.out.println("You have chosen decryption. Type what you want to be decrypted");
                inputString = keyboard.nextLine();

            } else if (choice == 3) {
                System.out.println("Exiting...");
                isActive = false;
            } else {
                System.out.println("\nInvalid input.\n");
            }
        }
    }
}







