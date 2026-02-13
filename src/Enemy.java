import javax.swing.*;
import java.awt.*;
import java.net.URL;
import java.util.Random;

public class Enemy {
    int x, y, w = 50, h = 151;

    URL url;
    String path;
    String direction = "left";
    int counter = 1;
    boolean isMoving = true;
    Image cursedSpirit;
    String[][][] enemySpritesSets = {
            {
                    {"/assets/sprites/cursed_spirits/left_1.png",
                    "/assets/sprites/cursed_spirits/left_2.png",
                    "/assets/sprites/cursed_spirits/left_3.png",
                    "/assets/sprites/cursed_spirits/left_4.png"}
            },
            {
                    {"/assets/sprites/cursed_spirits/ghost_left1.png",
                    "/assets/sprites/cursed_spirits/ghost_left2.png",
                    "/assets/sprites/cursed_spirits/ghost_left3.png",
                    "/assets/sprites/cursed_spirits/ghost_left4.png"}
            },
            {
                    {"/assets/sprites/cursed_spirits/fly_left1.png",
                    "/assets/sprites/cursed_spirits/fly_left2.png",
                    "/assets/sprites/cursed_spirits/fly_left3.png",
                    "/assets/sprites/cursed_spirits/fly_left4.png"}
            },
            {
                    {"/assets/sprites/cursed_spirits/greenCS_left1.png",
                    "/assets/sprites/cursed_spirits/greenCS_left2.png",
                    "/assets/sprites/cursed_spirits/greenCS_left3.png",
                    "/assets/sprites/cursed_spirits/greenCS_left4.png"}
            }
    };
    
    String[] currentSprites;

    public Enemy(int x, int y) {
        this.x = x;
        this.y = y;
        randomizeEnemy();
        Timer t = new Timer(1000 / 4, e -> updatePath());
        t.start();
    }

    void updatePath() {
        path = currentSprites[(counter - 1) % 4];
        updateEnemyImg(path);
        counter = (counter % 4) + 1;
    }

    void updateEnemyImg(String imgPath) {
        url = getClass().getResource(imgPath);
        if (url != null)
            cursedSpirit = new ImageIcon(url).getImage();
    }

    public void drawEnemy(Graphics g) {
        g.drawImage(cursedSpirit, x, y, null);
    }

    public void move(int dx) {
        if (isMoving) {
            x -= dx;
        }
    }

    public void stop() {
        isMoving = false;
    }

    public int getX() {
        return this.x;
    }

    public int getY() {
        return this.y;
    }

    public int getWidth() {
        return this.w;
    }

    public int getHeight() {
        return this.h;
    }

    public Rectangle getBounds() {
        return new Rectangle(x, y, w, h);
    }

    public void setDirection(String direction) {
        this.direction = direction;
    }

    public void setX(int x) {
        this.x = x;
    }

    public void setY(int y){
        this.y = y;
    }

    public void randomizeEnemy() {
        Random rand = new Random();
        int randomSetIndex = rand.nextInt(enemySpritesSets.length);
        currentSprites = enemySpritesSets[randomSetIndex][0];
    }


}
