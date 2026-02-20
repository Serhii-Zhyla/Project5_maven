package project5;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.io.File;
import java.io.IOException;
import static org.junit.jupiter.api.Assertions.*;

public class KeyValueManagerTest {

    private File tempFile;
    private KeyValueManager manager;

    @BeforeEach
    public void setUp() throws IOException {
        tempFile = File.createTempFile("test", ".txt");
        try {
            manager = new KeyValueManager(tempFile.getAbsolutePath());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @AfterEach
    public void tearDown() {
        if (tempFile.exists()) {
            boolean deleted = tempFile.delete();
        }
    }

    @Test
    public void testReadAndWrite() throws IOException  {
        manager.writeWithConfirmation("key1", 10);
        int value = 0;
        try {
            value = manager.read("key1");
        } catch (KeyNotFoundException e) {
            throw new RuntimeException(e);
        }

        assertEquals(10, value, "Значение должно быть 10.");
    }

    @Test
    public void testDeleteKey() throws IOException {
        manager.writeWithConfirmation("key1", 10);
        manager.delete("key1");

        assertThrows(KeyNotFoundException.class, () -> manager.read("key1"));
    }

    @Test
    public void testFileExists() throws IOException {
          KeyValueManager manager = new KeyValueManager("C:\\Users\\Family\\Documents\\ab.txt");
          assertNotNull(manager);
    }
}
