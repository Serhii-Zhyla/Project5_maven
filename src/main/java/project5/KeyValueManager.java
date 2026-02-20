package project5;

import java.io.*;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;


    public class KeyValueManager {

        Map<String, Integer> keyValueMap = new HashMap<>();
        private final String fileName;


        // Конструктор, который считывает данные из файла и заполняет карту
        public KeyValueManager(String fileName) throws IOException {
            this.fileName = fileName;
            loadFromFile();
        }

        // Загрузка данных из файла
        private void loadFromFile() throws IOException {
            try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {

                String line;
                while ((line = reader.readLine()) != null) {
                    String[] parts = line.split(":");
                    if (parts.length == 2) {
                        String key = parts[0].trim();
                        int value = Integer.parseInt(parts[1].trim());
                        keyValueMap.put(key, value);

                    } else {
                        System.out.println("Uncorrect line 1" + line);
                    }
                }
            }
        }

        // Сохранение данных в файл
        private void saveToFile() throws IOException {
            try (BufferedWriter bf = new BufferedWriter(new FileWriter(fileName, false))) {
                ;
                for (Map.Entry<String, Integer> entry : keyValueMap.entrySet()) {
                    bf.write(entry.getKey() + ":" + entry.getValue());
                    bf.newLine();
                }
            }
        }

        // Чтение значения по ключу
        public int read(String key) throws KeyNotFoundException {
            Integer value = keyValueMap.get(key);
            if (value == null) {
                throw new KeyNotFoundException("Key not found: " + key);
            }
            return value;
        }


        public void writeWithConfirmation(String key, int value) throws IOException {
            if (keyValueMap.containsKey(key)) {
                System.out.println("Attention: key " + key + " already used in pairs with the value " + keyValueMap.get(key));
                System.out.print("Do you want overwrite the value?  yes/no: ");
                Scanner scanner = new Scanner(System.in);
                String answer = scanner.nextLine().trim().toLowerCase();
                if (answer.equals("no")) {
                    System.out.println("The value not changed");
                    return;
                } else if (answer.equals("yes")) {
                    keyValueMap.put(key, value);
                    saveToFile();
                    System.out.println("The pair " + key + ":" + value + " added/updated");
                } else {
                    System.out.println("Make a choice, please, YES or NO");
                }
            } else {
                keyValueMap.put(key, value);
                saveToFile();
                System.out.println("The pair " + key + ":" + value + " added/updated");
            }
        }

        // Удаление пары
            public void delete (String key) throws IOException {
                if (keyValueMap.containsKey(key)) {
                    keyValueMap.remove(key);
                    saveToFile();
                    System.out.println("The pair " + key + " has been removed from the file");
                }
            }
        }
