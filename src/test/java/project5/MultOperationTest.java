package project5;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.io.IOException;
import static org.mockito.Mockito.*;


    public class MultOperationTest {

        private KeyValueManager manager;
        private MultOperation multOperation;

        @BeforeEach
        public void setUp() {
            manager = mock(KeyValueManager.class);
            multOperation = new MultOperation();
        }

        @Test
        public void testMultOperationSuccess() throws IOException, KeyNotFoundException {
            when(manager.read("key1")).thenReturn(5);
            when(manager.read("key2")).thenReturn(4);

            multOperation.apply(manager, "key1", "key2", "resultKey");

            verify(manager).writeWithConfirmation("resultKey", 20);
        }

        @Test
        public void testMultOperationKeyNotFound() throws IOException {
            try {
                when(manager.read("key1")).thenThrow(new KeyNotFoundException("Key not found: key1"));
            } catch (KeyNotFoundException e) {
                throw new RuntimeException(e);
            }

            multOperation.apply(manager, "key1", "key2", "resultKey");

            verify(manager, never()).writeWithConfirmation(anyString(), anyInt());
        }
    }

