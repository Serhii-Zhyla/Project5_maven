package project5;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.io.IOException;
import static org.mockito.Mockito.*;

public class SumOperationTest {

    private KeyValueManager manager;
    private SumOperation sumOperation;

    @BeforeEach
    public void setUp() {
        manager = mock(KeyValueManager.class);
        sumOperation = new SumOperation();
    }

    @Test
    public void testSumOperationSuccess() throws IOException, KeyNotFoundException {
        when(manager.read("key1")).thenReturn(10);
        when(manager.read("key2")).thenReturn(20);

        sumOperation.apply(manager, "key1", "key2", "resultKey");

        verify(manager).writeWithConfirmation("resultKey", 30);
    }

    @Test
    public void testSumOperationKeyNotFound() throws IOException {
        try {
            when(manager.read("key1")).thenThrow(new KeyNotFoundException("Key not found: key1"));
        } catch (KeyNotFoundException e) {
            throw new RuntimeException(e);
        }

        sumOperation.apply(manager, "key1", "key2", "resultKey");

        verify(manager, never()).writeWithConfirmation(anyString(), anyInt());
    }
}
