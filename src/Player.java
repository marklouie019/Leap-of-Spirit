import javax.swing.*;
import java.awt.*;
import java.net.*;

public class Player {
    int x, y, w, h;
    int hp = 100;
    int velocityY = 0;
    boolean onGround = true;
    String direction = "right";
    String state = "stand";
    int counter = 0;
    Rectangle playerRect;
    String path;
    URL url;
    Image playerImg;

    int powerUpCount = 0;
    boolean hasPowerUp = false;
    boolean isAttacking = false;

    public Player(int x, int y) {
        this.x = x;
        this.y = y;
        this.w = 134;
        this.h = 134;

        // RECTANGLE BOUNDS
        playerRect = new Rectangle(this.x, this.y, this.w, this.h);
    
    }
    public void drawPlayer(Graphics g) {
       
        g.drawImage(null, x, y, null);

    }

    public void move(int dx) {

        x = (dx < 0 && x + dx < 0) ? 0 : x + dx;
        state = "run";
    }

    public void jump() {
        if (onGround) {
            velocityY = -40;
            onGround = false;
            setState("jump");
        }
    }

    public boolean isJumping() {

        if(onGround){
            return false;
        }

       return true;
    }
    

    public void applyGravity() {
        if (!onGround) {
            velocityY += 3;
            y += velocityY;
        } else {
            if (state.equals("jump")) {
                setState("run");
            }
        }
    }

    public void collectPowerUp() {
        hasPowerUp = true;
        powerUpCount = 5000000;
    }

    public void attack(String type) {
        if (hasPowerUp) {
            isAttacking = true;
            state = type.equals("punch") ? "punch" : "throw";
            Timer attackTimer = new Timer(5000, e -> isAttacking = false); 
            attackTimer.setRepeats(false);
            attackTimer.start();
        }
    }

    public boolean isInvincible() {
        return isAttacking;
    }

    public void checkCollisionWithTerrain(Terrain terrain) {
        int offset = 17;
        if (y + h >= terrain.getY() && x + w >= terrain.getX() && x <= terrain.getX() + terrain.getW()) {
            y = terrain.getY() - h + offset;
            onGround = true;
            velocityY = 0;
        } else if (y + h < terrain.getY()) {
            onGround = false;
        }
    }

    public void setState(String state) {
        this.state = state;
    }

    public void setDirection(String direction) {
        this.direction = direction;
    }

    public void setX(int x){
        this.x = x;
    }

    public void setY(int y){
        this.y = y;
    }

    public String getState() {
        return state;
    }

    public String getDirection() {
        return direction;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getW() {
        return w;
    }

    public int getH() {
        return h;
    }

    public Rectangle getBounds() {
        return new Rectangle(x, y, w, h);
    }
}
