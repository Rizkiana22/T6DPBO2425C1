import java.awt.*;
import java.io.*;

// Kelas untuk memuat font Flappy Bird dari resource
public class FontLoader {

    private Font loadFlappyFont() {
        try (InputStream is = getClass().getResourceAsStream("/assets/FlappyBirdy.ttf")) {
            if (is == null) {
                throw new IOException("Font file not found!");
            }
            Font font = Font.createFont(Font.TRUETYPE_FONT, is).deriveFont(36f);
            return font;
        } catch (Exception e) {
            e.printStackTrace();
            return new Font("Arial", Font.BOLD, 36); // fallback font
        }
    }
}
