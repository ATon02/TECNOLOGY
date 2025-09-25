package co.com.backend.reactive.usecase.tecnology.enums;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class TecnologyErrorTest {
    @Test
    void messagesAreNotBlank() {
        for (TecnologyError e : TecnologyError.values()) {
            assertNotNull(e.getMessage());
            assertFalse(e.getMessage().isBlank());
        }
    }
}
