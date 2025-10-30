import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.File;
import java.io.IOException;

public class Menu extends JPanel {

    private JButton startButton;
    private JButton quitButton;
    private JFrame parentFrame;
    private Image backgroundImage;
    private Font flappyFont;

    public Menu(JFrame frame) {
        this.parentFrame = frame;
        setLayout(null);

        // Background
        backgroundImage = new ImageIcon("src/assets/background.png").getImage();

        // Font
        flappyFont = loadFlappyFont("src/assets/FlappyBirdy.ttf", 36f);

        // Judul
        JLabel title = new JLabel("FLAPPY BIRD", SwingConstants.CENTER);
        title.setFont(flappyFont.deriveFont(Font.PLAIN, 72f));
        title.setForeground(new Color(255, 230, 0));
        title.setBounds(0, 120, 360, 80);
        add(title);

        // Tombol Start
        startButton = createRetroButton("START");
        startButton.setBounds(80, 300, 200, 60);
        startButton.addActionListener(e -> startGame());
        add(startButton);

        // Tombol Quit
        quitButton = createRetroButton("QUIT");
        quitButton.setBounds(80, 380, 200, 60);
        quitButton.addActionListener(e -> System.exit(0));
        add(quitButton);
    }

    /** Memuat font custom Flappy Bird */
    private Font loadFlappyFont(String path, float size) {
        try {
            File fontFile = new File(path);
            Font font = Font.createFont(Font.TRUETYPE_FONT, fontFile);
            GraphicsEnvironment.getLocalGraphicsEnvironment().registerFont(font);
            return font.deriveFont(size);
        } catch (FontFormatException | IOException e) {
            System.out.println("[WARN] Font gagal dimuat, gunakan Arial fallback.");
            return new Font("Arial", Font.BOLD, (int) size);
        }
    }

    /** Membuat tombol gaya retro seperti Flappy Bird */
    private JButton createRetroButton(String text) {
        JButton button = new JButton(text);
        button.setFont(flappyFont.deriveFont(Font.PLAIN, 32f));
        button.setFocusPainted(false);
        button.setBackground(new Color(255, 200, 0));
        button.setForeground(Color.WHITE);
        button.setBorder(BorderFactory.createLineBorder(new Color(255, 160, 0), 4));
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        button.setOpaque(true);

        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(new Color(255, 220, 60));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                button.setBackground(new Color(255, 200, 0));
            }
        });

        return button;
    }

    /** Menjalankan game */
    private void startGame() {
        parentFrame.getContentPane().removeAll();

        Logic logic = new Logic();
        View view = new View(logic);
        logic.setView(view);

        parentFrame.add(view);
        parentFrame.pack();
        view.requestFocus();
        parentFrame.revalidate();
        parentFrame.repaint();
    }

    /** Menggambar background */
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
    }
}
