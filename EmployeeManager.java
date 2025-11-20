// File Name: EmployeeManager.java
import java.io.*;
import java.util.*;

public class EmployeeManager {

    public static void main(String[] args) {

        // ---------------------------
        // Argument Count Check (Task #2)
        // ---------------------------
        if (args.length != 1) {
            System.out.println("Error: Exactly one argument is required.");
            System.out.println("Usage:");
            System.out.println("   l          → list employees");
            System.out.println("   s          → show one employee randomly");
            System.out.println("   +name      → add employee");
            System.out.println("   ?name      → search employee");
            System.out.println("   c          → count words");
            System.out.println("   uname      → update employee");
            System.out.println("   dname      → delete employee");
            return;
        }

        // ---------------------------
        // Main Command Processing
        // ---------------------------
        if (args[0].equals("l")) {

            System.out.println("Loading data ...");
            try {
                BufferedReader reader = new BufferedReader(
                        new InputStreamReader(new FileInputStream("employees.txt"))
                );

                String line = reader.readLine();
                String[] employees = line.split(",");

                for (String employee : employees) {
                    System.out.println(employee);
                }

            } catch (Exception e) {}
            System.out.println("Data Loaded.");

        } else if (args[0].equals("s")) {

            System.out.println("Loading data ...");
            try {
                BufferedReader reader = new BufferedReader(
                        new InputStreamReader(new FileInputStream("employees.txt"))
                );

                String line = reader.readLine();
                System.out.println(line);

                String[] employees = line.split(",");
                Random random = new Random();

                int randomIndex = random.nextInt(employees.length);
                System.out.println(employees[randomIndex]);

            } catch (Exception e) {}
            System.out.println("Data Loaded.");

        } else if (args[0].contains("+")) {

            System.out.println("Loading data ...");
            try {
                BufferedWriter writer = new BufferedWriter(
                        new FileWriter("employees.txt", true)
                );

                String nameToAdd = args[0].substring(1);
                writer.write(", " + nameToAdd);
                writer.close();

            } catch (Exception e) {}
            System.out.println("Data Loaded.");

        } else if (args[0].contains("?")) {

            System.out.println("Loading data ...");
            try {
                BufferedReader reader = new BufferedReader(
                        new InputStreamReader(new FileInputStream("employees.txt"))
                );

                String line = reader.readLine();
                String[] employees = line.split(",");

                boolean found = false;
                String searchKey = args[0].substring(1);

                for (int i = 0; i < employees.length && !found; i++) {
                    if (employees[i].equals(searchKey)) {
                        System.out.println("Employee found!");
                        found = true;
                    }
                }

            } catch (Exception e) {}
            System.out.println("Data Loaded.");

        } else if (args[0].contains("c")) {

            System.out.println("Loading data ...");
            try {
                BufferedReader reader = new BufferedReader(
                        new InputStreamReader(new FileInputStream("employees.txt"))
                );

                String line = reader.readLine();
                char[] characters = line.toCharArray();

                boolean inWord = false;
                int wordCount = 0;

                for (char character : characters) {
                    if (character == ' ') {
                        if (!inWord) {
                            wordCount++;
                            inWord = true;
                        } else {
                            inWord = false;
                        }
                    }
                }

                System.out.println(wordCount + " word(s) found " + characters.length);

            } catch (Exception e) {}
            System.out.println("Data Loaded.");

        } else if (args[0].contains("u")) {

            System.out.println("Loading data ...");
            try {
                BufferedReader reader = new BufferedReader(
                        new InputStreamReader(new FileInputStream("employees.txt"))
                );

                String line = reader.readLine();
                String[] employees = line.split(",");

                String nameToUpdate = args[0].substring(1);

                for (int i = 0; i < employees.length; i++) {
                    if (employees[i].equals(nameToUpdate)) {
                        employees[i] = "Updated";
                    }
                }

                BufferedWriter writer = new BufferedWriter(
                        new FileWriter("employees.txt")
                );
                writer.write(String.join(",", employees));
                writer.close();

            } catch (Exception e) {}
            System.out.println("Data Updated.");

        } else if (args[0].contains("d")) {

            System.out.println("Loading data ...");
            try {
                BufferedReader reader = new BufferedReader(
                        new InputStreamReader(new FileInputStream("employees.txt"))
                );

                String line = reader.readLine();
                String[] employees = line.split(",");

                String nameToDelete = args[0].substring(1);

                List<String> list = new ArrayList<>(Arrays.asList(employees));
                list.remove(nameToDelete);

                BufferedWriter writer = new BufferedWriter(
                        new FileWriter("employees.txt")
                );
                writer.write(String.join(",", list));
                writer.close();

            } catch (Exception e) {}
            System.out.println("Data Deleted.");
        }
    }
}
