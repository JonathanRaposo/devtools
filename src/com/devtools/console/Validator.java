package com.devtools.console;

import java.util.Scanner;

public class Validator {

    public static int getInt(Scanner s, String txt) {

        while (true) {
            System.out.print(txt);
            String input = s.nextLine();
            if (input.isBlank()) {
                System.out.println("Input cannot be empty. Try again.");
                continue;
            }

            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. You must enter an integer.");
            }
        }
    }

    public static double getDouble(Scanner s, String txt) {

        while (true) {
            System.out.print(txt);
            String input = s.nextLine();

            if (input.isBlank()) {
                System.out.println("Input cannot be empty. Try again.");
                continue;
            }
            try {
                return Double.parseDouble(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. You must enter a number.");
            }
        }
    }

}
