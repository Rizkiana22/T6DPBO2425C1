import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class View extends JPanel {

    private Logic logic;
    private final int width = 360;
    private final int height = 640;
    private JLabel scoreLabel;

    public View(Logic logic) {
        this.logic = logic;

        setPreferredSize(new Dimension(width, height));
        logic.setBackgroundImage(new ImageIcon(getClass().getResource("assets/background.png")).getImage());

        // Tambahkan label skor di tengah atas
        scoreLabel = new JLabel("Score: 0", SwingConstants.CENTER);
        scoreLabel.setFont(logic.loadFlappyFont(32f)); // pakai font FlappyBird
        scoreLabel.setForeground(Color.WHITE);

        // Gunakan layout null agar bisa atur posisi manual
        setLayout(null);

        // Hitung posisi agar label ada di tengah
        int labelWidth = 200;
        int labelHeight = 40;
        int labelX = (width - labelWidth) / 2;
        int labelY = 20;

        scoreLabel.setBounds(labelX, labelY, labelWidth, labelHeight);
        add(scoreLabel);

        setFocusable(true);
        addKeyListener(logic);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        draw(g);
        scoreLabel.setText("Score: " + logic.getScore());
    }

    /** Menggambar seluruh elemen game */
    private void draw(Graphics g) {
        drawBackground(g);
        drawPlayer(g);
        drawPipes(g);
        drawText(g);
    }

    /** Menggambar latar belakang */
    private void drawBackground(Graphics g) {
        Image bg = logic.getBackgroundImage();
        if (bg != null) {
            g.drawImage(bg, 0, 0, width, height, null);
        }
    }

    /** Menggambar burung (player) */
    private void drawPlayer(Graphics g) {
        Player player = logic.getPlayer();
        if (player != null) {
            g.drawImage(
                player.getImage(),
                player.getPosX(),
                player.getPosY(),
                player.getWidth(),
                player.getHeight(),
                null
            );
        }
    }

    /** Menggambar pipa */
    private void drawPipes(Graphics g) {
        ArrayList<Pipe> pipes = logic.getPipes();
        if (pipes != null) {
            for (Pipe pipe : pipes) {
                g.drawImage(
                    pipe.getImage(),
                    pipe.getPosX(),
                    pipe.getPosY(),
                    pipe.getWidth(),
                    pipe.getHeight(),
                    null
                );
            }
        }
    }

    /** Menentukan teks yang akan tampil sesuai status game */
    private void drawText(Graphics g) {
        if (!logic.isGameStarted()) {
            drawCenteredText(g, "Press SPACE to Start", 32f, Color.WHITE, height / 2);
        }else if (logic.isGameOver()) {
            drawGameOverOverlay(g);
        }
    }

    /** Menggambar overlay saat Game Over */
    private void drawGameOverOverlay(Graphics g) {
        int boxWidth = 300;
        int boxHeight = 200;
        int boxX = (width - boxWidth) / 2;
        int boxY = (height - boxHeight) / 2 - 50;

        // kotak semi-transparan
        g.setColor(new Color(50, 50, 50, 200));
        g.fillRoundRect(boxX, boxY, boxWidth, boxHeight, 20, 20);

        // teks utama
        drawCenteredText(g, "GAME OVER", 64f, new Color(255, 225, 25), boxY + boxHeight / 2 - 20);
        drawCenteredText(g, "Press R to Restart", 24f, Color.WHITE, boxY + boxHeight / 2 + 20);
        drawCenteredText(g, "Score: " + logic.getScore(), 24f, Color.WHITE, boxY + boxHeight / 2 + 50);
    }

    /** Menggambar teks di tengah secara horizontal */
    private void drawCenteredText(Graphics g, String text, float fontSize, Color color, int y) {
        g.setFont(logic.loadFlappyFont(fontSize));
        g.setColor(color);
        int textWidth = g.getFontMetrics().stringWidth(text);
        g.drawString(text, (width - textWidth) / 2, y);
    }
}
