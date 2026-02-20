package project5;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.io.IOException;
import static org.mockito.Mockito.*;


    class ModOperationTest {
        private KeyValueManager manager;
        private ModOperation modOperation;

        @BeforeEach
        void setUp() {
            manager = mock(KeyValueManager.class);
            modOperation = new ModOperation();
        }

        @Test
        void testModOperationSuccessful() throws IOException, KeyNotFoundException {
            when(manager.read("key1")).thenReturn(10);
            when(manager.read("key2")).thenReturn(3);

            modOperation.apply(manager, "key1", "key2", "result");

            verify(manager).writeWithConfirmation("result", 1);
        }

        @Test
        void testModOperationDivisionByZero() throws IOException, KeyNotFoundException {
            try {
                when(manager.read("key1")).thenReturn(10);
            } catch (KeyNotFoundException e) {
                throw new RuntimeException(e);
            }
            when(manager.read("key2")).thenReturn(0);

            modOperation.apply(manager, "key1", "key2", "result");

            verify(manager, never()).writeWithConfirmation(anyString(), anyInt());
        }

        @Test
        void testModOperationKeyNotFound() throws IOException, KeyNotFoundException {
            try {
                when(manager.read("key1")).thenReturn(10);
            } catch (KeyNotFoundException e) {
                throw new RuntimeException(e);
            }
            when(manager.read("key2")).thenThrow(new KeyNotFoundException("Ключ key2 не найден."));

            modOperation.apply(manager, "key1", "key2", "result");

            verify(manager, never()).writeWithConfirmation(anyString(), anyInt());
        }

        @Test
        void testModOperationInvalidNumberOfKeys() throws IOException {
            modOperation.apply(manager, "key1", "key2");

            verify(manager, never()).writeWithConfirmation(anyString(), anyInt());
        }

        @Test
        void testModOperationWithNegativeNumbers() throws IOException, KeyNotFoundException {
            when(manager.read("key1")).thenReturn(-10);
            when(manager.read("key2")).thenReturn(3);

            modOperation.apply(manager, "key1", "key2", "result");

            verify(manager).writeWithConfirmation("result", -10 % 3);
        }
    }