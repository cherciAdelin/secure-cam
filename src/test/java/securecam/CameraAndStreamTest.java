package securecam;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class CameraAndStreamTest {

    @Test
    void applicationClassLoads() {
        assertNotNull(MainApp.class);
    }
}