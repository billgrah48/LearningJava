package org.example.launcher;

import references.*;

import demos.*;

import java.util.Scanner;

public class MainToolbox {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("=== Java Toolbox ===");
            System.out.println("1. BasicsReference");
            System.out.println("2. ControlFlowReference");
            System.out.println("3. OOPReference");
            System.out.println("4. ArrayReference");
            System.out.println("5. ExceptionReference");
            System.out.println("6. FileReference");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();
            System.out.println();

            switch (choice) {
                case 1 -> BasicsReference.main(new String[]{});
                case 2 -> ControlFlowReference.main(new String[]{});
                case 3 -> OOPReference.main(new String[]{});
                case 4 -> ArrayReference.main(new String[]{});
                case 5 -> ExceptionReference.main(new String[]{});
                case 6 -> FileReference.main(new String[]{});
                case 0 -> {
                    System.out.println("Goodbye!");
                    scanner.close();
                    return;
                }
                default -> System.out.println("Invalid option.");
            }

            System.out.println();
        }
    }
}