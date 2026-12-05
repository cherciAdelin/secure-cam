package securecam;

import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;

@RestController
public class StreamController {

    private final CameraService cameraService;

    public StreamController(CameraService cameraService) {
        this.cameraService = cameraService;
    }

    @GetMapping("/stream")
    public void streamVideo(HttpServletResponse response) throws IOException {
        response.setContentType("multipart/x-mixed-replace; boundary=frame");
        OutputStream out = response.getOutputStream();

        try {
            while (!Thread.currentThread().isInterrupted()) {
                BufferedImage frame = cameraService.getFrame();
                ByteArrayOutputStream baos = new ByteArrayOutputStream();
                ImageIO.write(frame, "jpg", baos);
                byte[] imageBytes = baos.toByteArray();

                String header = "--frame\r\n"
                        + "Content-Type: image/jpeg\r\n"
                        + "Content-Length: " + imageBytes.length + "\r\n\r\n";

                out.write(header.getBytes(StandardCharsets.UTF_8));
                out.write(imageBytes);
                out.write("\r\n".getBytes(StandardCharsets.UTF_8));
                out.flush();

                Thread.sleep(100);
            }
        } catch (IOException ignored) {
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}