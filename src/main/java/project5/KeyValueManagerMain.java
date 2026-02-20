package project5;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class KeyValueManagerMain {

    public static void main(String[] args) {
        String fileName = "C:\\Users\\Family\\Documents\\ab.txt";
        try (Scanner scanner = new Scanner(System.in)) {


            KeyValueManager manager = new KeyValueManager(fileName);

            Map<String, Operation> operations = new HashMap<>();
            operations.put("sum", new SumOperation());
            operations.put("sub", new SubOperation());
            operations.put("mult", new MultOperation());
            operations.put("div", new DivOperation());
            operations.put("mod", new ModOperation());

            System.out.println("Available commands: sum, sub, mult, div, mod, write key:value, read key, delete key.");

            while (true) {
                System.out.print("Enter the command: ");
                String input = scanner.nextLine().trim();

                if (input.startsWith("read ")) {
                    String key = input.substring(5).trim();
                    try {
                        int value = manager.read(key);
                        System.out.println("The value: " + value);
                    } catch (KeyNotFoundException e) {
                        System.out.println(e.getMessage());
                    }
                } else if (input.startsWith("write ")) {
                    String pair = input.substring(6).trim();
                    String[] parts = pair.split(":");
                    if (parts.length == 2) {
                        String key = parts[0].trim();
                        try {
                            int value = Integer.parseInt(parts[1].trim());
                            manager.writeWithConfirmation(key, value);
                        } catch (NumberFormatException e) {
                            System.out.println("Value must be a number");
                        } catch (IOException e) {
                            throw new RuntimeException(e);
                        }
                    } else {
                        System.out.println("Invalid format. Use write key:value");
                    }
                } else if (input.startsWith("delete ")) {
                    String key = input.substring(7).trim();
                    manager.delete(key);
                } else {
                    String[] parts = input.split(" ");
                    if (operations.containsKey(parts[0])) {
                        Operation operation = operations.get(parts[0]);
                        operation.apply(manager, parts[1], parts[2], parts[3]);
                    } else {
                        System.out.println("Unknown command");
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
