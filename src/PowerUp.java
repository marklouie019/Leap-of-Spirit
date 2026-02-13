import javax.swing.*;
import java.awt.*;
import java.net.*;

public class PowerUp {
    int x, y, w, h;
    Image powerUpImg;
    URL url;
    boolean collected = false;
    boolean stopMoving = false;

    String powerUpPath = "/assets/items/sukuna_finger.png";

    public PowerUp(int x, int y) {
        this.x = x;
        this.y = y;
        this.w = 50;
        this.h = 50;

        url = getClass().getResource(powerUpPath);
        if (url != null) {
            powerUpImg = new ImageIcon(url).getImage();
        }
    }

    public void drawPowerUp(Graphics g) {
        if (!collected) {
            g.drawImage(powerUpImg, x, y, null);
        }
    }

    public void move(int dx) {

        if(!stopMoving){
            x -= dx;
        }
    }

    public Rectangle getBounds() {
        return new Rectangle(x, y, w, h);
    }
}
