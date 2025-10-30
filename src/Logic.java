import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class Logic implements ActionListener, KeyListener {

    // Atribut utama game
    private int frameWidth = 360;
    private int frameHeight = 640;

    private View view;
    private Player player;
    private ArrayList<Pipe> pipes;

    // Gambar
    private Image backgroundImage;
    private Image birdImage;
    private Image lowerPipeImage;
    private Image upperPipeImage;

    // Timer
    private Timer gameloop;
    private Timer pipesCooldown;

    // Fisika
    private int gravity = 1;
    private int pipeVelocityX = -2;

    // Status permainan
    private boolean isGameOver = false;
    private boolean isGameStarted = false;

    // Skor dan label skor
    private int score = 0;
    private ArrayList<Integer> passedPipes = new ArrayList<>();

    // Player
    private int playerStartPosX = frameWidth / 2;
    private int playerStartPosY = frameHeight / 2;
    private int playerWidth = 34;
    private int playerHeight = 24;

    // Pipa
    private int pipeStartPosX = frameWidth;
    private int pipeStartPosY = 0;
    private int pipeWidth = 64;
    private int pipeHeight = 512;

    // Font
    private Font flappyFont;

    // Konstruktor
    public Logic() {
        // Memuat gambar
        backgroundImage = new ImageIcon(getClass().getResource("assets/background.png")).getImage();
        birdImage = new ImageIcon(getClass().getResource("assets/bird.png")).getImage();
        lowerPipeImage = new ImageIcon(getClass().getResource("assets/lowerPipe.png")).getImage();
        upperPipeImage = new ImageIcon(getClass().getResource("assets/UpperPipe.png")).getImage();

        // Inisialisasi player & pipa
        player = new Player(playerStartPosX, playerStartPosY, playerWidth, playerHeight, birdImage);
        pipes = new ArrayList<>();


        // Timer spawn pipa
        pipesCooldown = new Timer(1500, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (!isGameOver && isGameStarted) {
                    placePipes();
                }
            }
        });

        // Timer utama (60 FPS)
        gameloop = new Timer(1000 / 60, this);
        gameloop.start();
    }
    
    // Memuat font kustom
    public Font loadFlappyFont(float size) {
        try {
            Font flappyFont = Font.createFont(
                    Font.TRUETYPE_FONT,
                    getClass().getResourceAsStream("assets/FlappyBirdy.ttf")
            );
            return flappyFont.deriveFont(Font.PLAIN, size);
        } catch (Exception e) {
            System.out.println("Gagal memuat font FlappyBirdy.ttf, gunakan font default.");
            return new Font("Arial", Font.BOLD, (int) size);
        }
    }

    // Getter dan setter
    public Player getPlayer() { return player; }
    public ArrayList<Pipe> getPipes() { return pipes; }
    public void setView(View view) { this.view = view; }
    public void setBackgroundImage(Image backgroundImage) { this.backgroundImage = backgroundImage; }
    public boolean isGameOver() { return isGameOver; }
    public boolean isGameStarted() { return isGameStarted; }
     public int getScore() { return score; }
    public Image getBackgroundImage() { return backgroundImage; }

    @Override
    public void actionPerformed(ActionEvent e) {
        move();
        if (view != null) view.repaint();
    }

    // Logika gerakan player dan pipa
    public void move() {
        if (isGameOver) return;

        if (isGameStarted) {
            player.setVelocityY(player.getVelocityY() + gravity);
            player.setPosY(player.getPosY() + player.getVelocityY());
            player.setPosY(Math.max(player.getPosY(), 0));
        }

        // Cek tabrakan tanah
        if (player.getPosY() + player.getHeight() >= frameHeight) {
            isGameOver = true;
            return;
        }

        if (isGameStarted) {
            for (int i = 0; i < pipes.size(); i += 2) {
                Pipe upperPipe = pipes.get(i);
                Pipe lowerPipe = pipes.get(i + 1);

                upperPipe.setPosX(upperPipe.getPosX() + pipeVelocityX);
                lowerPipe.setPosX(lowerPipe.getPosX() + pipeVelocityX);

                if (cekTabrakan(player, upperPipe) || cekTabrakan(player, lowerPipe)) {
                    isGameOver = true;
                    return;
                }

                // Tambah skor jika melewati pipa
                int pairIndex = i / 2;
                if (upperPipe.getPosX() + upperPipe.getWidth() < player.getPosX()
                        && passedPipes.size() > pairIndex
                        && passedPipes.get(pairIndex) == 0) {
                    score++;
                    passedPipes.set(pairIndex, 1);
                }
            }

            // Hapus pipa keluar frame
            for (int i = pipes.size() - 1; i >= 0; i--) {
                if (pipes.get(i).getPosX() + pipes.get(i).getWidth() < 0) {
                    pipes.remove(i);
                    if (i % 2 == 0 && i / 2 < passedPipes.size()) {
                        passedPipes.remove(i / 2);
                    }
                }
            }
        }
    }

    // Menambahkan pipa baru
    public void placePipes() {
        int randomPosY = (int) (pipeStartPosY - pipeHeight / 4 - Math.random() * (pipeHeight / 2));
        int openingSpace = frameHeight / 4;

        Pipe upperPipe = new Pipe(pipeStartPosX, randomPosY, pipeWidth, pipeHeight, upperPipeImage);
        pipes.add(upperPipe);

        Pipe lowerPipe = new Pipe(pipeStartPosX, randomPosY + openingSpace + pipeHeight, pipeWidth, pipeHeight, lowerPipeImage);
        pipes.add(lowerPipe);

        passedPipes.add(0);
    }

    // Cek tabrakan antara player dan pipa
    private boolean cekTabrakan(Player player, Pipe pipe) {
        Rectangle playerBounds = new Rectangle(player.getPosX(), player.getPosY(), player.getWidth(), player.getHeight());
        Rectangle pipeBounds = new Rectangle(pipe.getPosX(), pipe.getPosY(), pipe.getWidth(), pipe.getHeight());
        return playerBounds.intersects(pipeBounds);
    }

    // Reset permainan
    private void resetGame() {
        gameloop.stop();
        pipesCooldown.stop();

        player.setPosX(playerStartPosX);
        player.setPosY(playerStartPosY);
        player.setVelocityY(0);

        pipes.clear();
        passedPipes.clear();
        score = 0;
        isGameOver = false;
        isGameStarted = false;

        gameloop.start();
        pipesCooldown.start();
    }

    // Kembali ke menu
    public void returnToMenu() {
        JFrame topFrame = (JFrame) SwingUtilities.getWindowAncestor(view);
        topFrame.getContentPane().removeAll();
        Menu menu = new Menu(topFrame);
        topFrame.add(menu);
        topFrame.revalidate();
        topFrame.repaint();
    }

    // Input keyboard
    @Override
    public void keyTyped(KeyEvent e) {}

    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_SPACE) {
            if (!isGameStarted) {
                isGameStarted = true;
                pipesCooldown.start();
            }
            player.setVelocityY(-10);
        } else if (e.getKeyCode() == KeyEvent.VK_R) {
            resetGame();
        } else if (e.getKeyCode() == KeyEvent.VK_M) {
            returnToMenu();
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {}
}
