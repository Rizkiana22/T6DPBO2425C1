import java.awt.*;

public class Player {
    private int posX;
    private int posY;
    private int width;
    private int height;
    private Image image;

    private int velocityY;

    public Player(int posX, int posY, int width, int height, Image image) {
        this.posX = posX;
        this.posY = posY;
        this.width = width;
        this.height = height;
        this.image = image;

        this.velocityY = -0; // default value yang diinisialisasi di awal
    }

    void setPosX(int posX) {
        this.posX = posX;
    }

    void setPosY(int posY) {
        this.posY = posY;
    }

    void setWidth(int width) {
        this.width = width;
    }

    void setHeight(int height) {
        this.height = height;
    }

    void setImage(Image image) {
        this.image = image;
    }

    void setVelocityY(int velocityY) {
        this.velocityY = velocityY;
    }

    int getPosX() {
        return posX;
    }

    int getPosY() {
        return posY;
    }

    int getWidth() {
        return width;
    }

    int getHeight() {
        return height;
    }

    Image getImage() {
        return image;
    }

    int getVelocityY() {
        return velocityY;
    }

}
