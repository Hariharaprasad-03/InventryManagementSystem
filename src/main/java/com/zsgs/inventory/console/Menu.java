package com.zsgs.inventory.console;

import java.util.Scanner;

public class Menu {
    private static Scanner scanner = new Scanner(System.in);

    public static int showMenu(String title, String[] options) {
        System.out.println("\n--- " + title + " ---");
        for (int i = 0; i < options.length; i++) {
            System.out.println((i + 1) + ". " + options[i]);
        }
        
        while (true) {
            try {
                return readInt("Enter your choice: ");
            } catch (com.zsgs.inventory.exception.InvalidInputException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public static String readString(String prompt) {
        System.out.print(prompt);
        return scanner.next();
    }

    public static double readDouble(String prompt) throws com.zsgs.inventory.exception.InvalidInputException {
        System.out.print(prompt);
        if (!scanner.hasNextDouble()) {
            scanner.next(); // consume invalid input
            throw new com.zsgs.inventory.exception.InvalidInputException("Invalid input. Please enter a valid number.");
        }
        return scanner.nextDouble();
    }

    public static int readInt(String prompt) throws com.zsgs.inventory.exception.InvalidInputException {
        System.out.print(prompt);
        if (!scanner.hasNextInt()) {
            scanner.next(); // consume invalid input
            throw new com.zsgs.inventory.exception.InvalidInputException("Invalid input. Please enter a valid integer.");
        }
        return scanner.nextInt();
    }
}
