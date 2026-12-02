package org.example;
import java.util.Scanner;

public class Main {
    public static void main (String [] args) {
        }

        public static void menu () {
            boolean isActive = true;
            Scanner keyboard = new Scanner(System.in);

            while (isActive) {
                System.out.println("Welcome to the AES Java Encryption Software!");
                System.out.println(" Encryption menu \n 1. Encrypt a file \n 2. Decrypt a file \n 3. Exit");

                int userInput = keyboard.nextInt();
                keyboard.nextLine();

                switch (userInput){
                case 1:
                    System.out.println("You have chosen Encryption - ");
                    System.out.println("Please enter the text you wish to encrypt below:");
                    String textInput = keyboard.nextLine();

                    case 2:
                    System.out.println("You have chosen Decryption - ");
                    System.out.println("Please enter the text you wish to decrypt below:");
                    String textInput = keyboard.nextLine();
                }

            }

        }


    }

