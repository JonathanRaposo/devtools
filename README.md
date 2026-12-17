# DevKit

A lightweight Java utility library designed to provide reusable methods and tools for Java applications.

## Features

### Console Utilities (`com.devkit.console`)

**Printer**

- Provides reusable console output functionality.

**Validator**

- `getInt(Scanner scanner, String prompt)` – Validates user input and returns an integer.

**Menu**

- `addOption(String option)` – Adds an option to the menu.
- `display()` – Displays all available menu options.
- `getSelection()` – Prompts the user to select an option and validates the selection.

### Serialization (`com.devkit.serialization`)

**JsonConverter**

- `toJson(Object object)` – Converts a Java object into a JSON string.

Jackson dependencies are bundled inside the DevKit JAR, so separate Jackson libraries are not required.

## Installation

Download the latest `devkit-x.x.x.jar` file from the [Releases](../../releases) section.

Add the downloaded JAR to your Java project's classpath.

## Usage

### Text Utilities

Import the class:

```java
import com.devkit.utils.TextHelper;
```

Example:

```java
public class Main {

    public static void main(String[] args) {

        String name = "jonathan";

        String result = TextHelper.capitalize(name);

        System.out.println(result);
    }
}
```

Output:

```text
Jonathan
```

### Console Utilities

Create an interactive menu:

```java
import java.util.Scanner;
import com.devkit.console.Menu;

public class Main {

    public static void main(String[] args) {

        Scanner keyboard = new Scanner(System.in);

        Menu menu = new Menu(keyboard);

        menu.addOption("Create Account");
        menu.addOption("View Accounts");
        menu.addOption("Exit");

        menu.display();

        int selection = menu.getSelection();

        System.out.println("You selected option: " + selection);

        keyboard.close();
    }
}
```

### Serialization

Convert a Java object into JSON:

```java
import com.devkit.serialization.JsonConverter;

public class Main {

    public static void main(String[] args) {

        User user = new User("John", "Doe");

        String json = JsonConverter.toJson(user);

        System.out.println(json);
    }
}
```

Output:

```json
{
  "firstName": "John",
  "lastName": "Doe"
}
```

## Requirements

- Java Development Kit (JDK) 24 or later.

## Project Structure

```text
DevKit/
├── src/
│   └── com/
│       └── devkit/
│           ├── console/
│           │   ├── Menu.java
│           │   ├── Printer.java
│           │   └── Validator.java
│           ├── serialization/
│           │   └── JsonConverter.java
│           └── utils/
│               └── TextHelper.java
├── test/
├── lib/
├── build/
├── README.md
├── LICENSE
└── .gitignore
```

## License

DevKit is licensed under the MIT License.

See the [LICENSE](LICENSE) file for details.
