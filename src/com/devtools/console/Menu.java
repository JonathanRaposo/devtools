package com.devtools.console;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

public class Menu {

    private final Scanner keyboard;
    private final List<String> options;

    public Menu(Scanner scanner) {
        this.keyboard = scanner;
        this.options = new ArrayList<>();
    }

    public void addOption(String txt) {
        options.add(txt);
    }

    public void display() {
        if (options.isEmpty()) {
            throw new IllegalStateException("Menu has no options.");
        }
        for (int i = 0; i < options.size(); i++) {
            System.out.println((i + 1) + ". " + options.get(i));
        }
    }

    public int getSelection() {

        if (options.isEmpty()) {
            throw new IllegalStateException("Menu has no options.");
        }
        while (true) {

            int option = Validator.getInt(keyboard, "Option: ");
            if (option >= 1 && option <= options.size()) {
                return option;
            }
            System.out.println("Invalid option. Choose between 1 and " + options.size());
        }
    }

}
