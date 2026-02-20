package project5;

import java.io.IOException;

public class ModOperation extends Operation {

    @Override
    public void apply(KeyValueManager manager, String... keys) throws IOException {
        if (keys.length != 3) {
            System.out.println("Error: mod command requires 3 keys");
            return;
        }
        String key1 = keys[0];
        String key2 = keys[1];
        String key3 = keys[2];

        try {
            int value1 = manager.read(key1);
            int value2 = manager.read(key2);

            if (value2 == 0) {
                System.out.println("Error: division by zero");
                return;
            }

            int result = value1 % value2;

            System.out.println("The result of mod: " + result);
            manager.writeWithConfirmation(key3, result);
        } catch (KeyNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }
}
