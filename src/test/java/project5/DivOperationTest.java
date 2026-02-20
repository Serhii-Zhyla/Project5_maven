package project5;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.io.IOException;
import static org.mockito.Mockito.*;


    public class DivOperationTest {

        private KeyValueManager manager;
        private DivOperation divOperation;

        @BeforeEach
        public void setUp() {
            manager = mock(KeyValueManager.class);
            divOperation = new DivOperation();
        }

        @Test
        public void testDivByZero() throws IOException, KeyNotFoundException {
            when(manager.read("key1")).thenReturn(10);
            when(manager.read("key2")).thenReturn(0);

            divOperation.apply(manager, "key1", "key2", "resultKey");

            verify(manager, never()).writeWithConfirmation(anyString(), anyInt());
        }

        @Test
        public void testDivOperationKeyNotFound() throws IOException {
            try {
                when(manager.read("key1")).thenThrow(new KeyNotFoundException("Key not found: key1"));
            } catch (KeyNotFoundException e) {
                throw new RuntimeException(e);
            }

            divOperation.apply(manager, "key1", "key2", "resultKey");

            verify(manager, never()).writeWithConfirmation(anyString(), anyInt());
        }
    }

