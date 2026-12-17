
package test;

import com.devtools.serialization.JsonConverter;
import tools.jackson.core.JacksonException;
import com.devtools.console.*;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner keyboard = new Scanner(System.in);

        Menu menu = new Menu(keyboard);
        menu.addOption("Add user.");
        menu.addOption("Update user.");
        menu.addOption("Delete user.");
        menu.addOption("Exit.");
        menu.display();
        int option = Validator.getInt(keyboard, "Option: ");
        System.out.println(option);

    }
}