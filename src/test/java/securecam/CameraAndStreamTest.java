package securecam;

import org.junit.jupiter.api.Test;
import java.awt.image.BufferedImage;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class CameraAndStreamTest {

    @Test
    void simulatedCameraReturnsValidFrame() throws Exception {
        CameraService camera = new CameraService();
        BufferedImage frame = camera.getFrame();
        assertNotNull(frame);
        assertEquals(640, frame.getWidth());
        assertEquals(480, frame.getHeight());
    }
}