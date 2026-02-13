import javax.swing.*;
import java.awt.*;
import java.net.*;
import java.awt.event.*;

public class GameView extends JPanel {

    Timer t;
    Image land;
    Image mountain, mid, near;
    URL url;

    JPanel pnlPause;
    JLabel lblPause;

    JPanel pnlGameOver;
    JLabel lblGameOver;
    JLabel lblPlayAgain;
    JLabel lblMainMenu2;

    JLabel lblContinue;
    JLabel lblRestart;
    JLabel lblMainMenu;

    JLabel lblScore;
    JLabel lblScoreBoard;
    JLabel lblInvincible;

    int score;
    String strScore = "";

    Player player;
    Enemy cursedSpirit;
    Terrain platform1, platform2;
    PowerUp powerUp;

    JLabel runLabel, punchLabel, throwLabel, deadLabel, jumpLabel;

    String playerDirection = "right";
    String enemyDirection = "left";

    int xPlayer = 36;
    int yPlayer = 364;

    int xEnemy = 1600;
    int yEnemy = 364;

    int xPlatform = 0;
    int yPlatform = 484;

    int xPlatform2 = xPlatform + 1078;
    int yPlatform2 = yPlatform;

    int platformCount = 1;
    int platformSpeed = 10;
    int maxPlatformSpeed = 20;

    int screenWidth = 1080;
    int screenHeight = 720;
    int middleX = (screenWidth - 50) / 2;

    String landPath = "/assets/environment/platform/land_seamless.png";
    String mountPath = "/assets/environment/background/mountain.png";
    String rockyPath = "/assets/environment/background/middle_rocky.png";
    String nearPath = "/assets/environment/background/near_rocky.png";

    boolean platformIsMoving = true;
    boolean powerUpPresent = false;
    boolean playerIsDead = false;
    boolean allowKeys = true;
    boolean isGamePaused = false;
    boolean invincibleActive = false;

    Timer flickerTimer;
    Timer hideTimer;
    Audio bgMusic;
    Audio sfxRunning, sfxJump, bgGameOver;
    Audio sfxYuji, sfxPowerUp;

    // CONSTRUCTOR
    GameView(MainMenu mainMenu) {

        // MUSIC
        sfxJump = new Audio("/assets/audio/jump_sfx.wav");
        sfxYuji = new Audio("/assets/audio/yuji_vo1.wav");
        bgGameOver = new Audio("/assets/audio/gameover_sfx.wav");
        sfxPowerUp = new Audio("/assets/audio/powerup_sfx.wav");

        // TIMER
        t = new Timer(1000 / 60, e -> animateScene());
        t.start();
        this.setLayout(null);

        // PLAYER
        player = new Player(xPlayer, yPlayer);
        player.setState("run");

        // GIF LABELS
        runLabel = createGifLabel("/assets/sprites/player/run.gif");
        punchLabel = createGifLabel("/assets/sprites/player/punch.gif");
        throwLabel = createGifLabel("/assets/sprites/player/throw.gif");
        deadLabel = createGifLabel("/assets/sprites/player/death/death.gif");
        jumpLabel = createGifLabel("/assets/sprites/player/jump.gif");

        // ENEMY
        cursedSpirit = new Enemy(xEnemy, yEnemy);

        // PLATFORM
        url = GameView.class.getResource(landPath);
        land = new ImageIcon(url).getImage();
        platform1 = new Terrain(xPlatform, yPlatform, 1078, 200);
        platform2 = new Terrain(xPlatform2, yPlatform2, 1078, 200);

        // BACKGROUND
        url = getClass().getResource(mountPath);
        mountain = new ImageIcon(url).getImage();
        url = getClass().getResource(rockyPath);
        mid = new ImageIcon(url).getImage();
        url = getClass().getResource(nearPath);
        near = new ImageIcon(url).getImage();

        // SCOREBOARD
        url = GameView.class.getResource("/assets/gui/score_board.png");
        lblScoreBoard = new JLabel(new ImageIcon(url));
        lblScoreBoard.setBounds(40, 33, 279, 70);

        // SCORE
        lblScore = new JLabel(strScore);
        lblScore.setBounds(158, 36, 138, 100);
        lblScore.setFont(new Font("MinimalPixel2", Font.PLAIN, 32));
        lblScore.setHorizontalAlignment(JLabel.RIGHT);

        // INVINCIBLE
        url = GameView.class.getResource("/assets/gui/invincible.png");
        lblInvincible = new JLabel(new ImageIcon(url));
        lblInvincible.setBounds(768, 33, 279, 65);
        lblInvincible.setVisible(false);

        // GAMEOVER SCREEN

        url = GameView.class.getResource("/assets/gui/game_over.png");
        lblGameOver = new JLabel(new ImageIcon(url));
        lblGameOver.setBounds(226, 89, 629, 157);

        url = GameView.class.getResource("/assets/gui/play_again_btn.png");
        lblPlayAgain = new JLabel(new ImageIcon(url));
        lblPlayAgain.setBounds(397, 280, 285, 72);

        url = GameView.class.getResource("/assets/gui/main_menu_btn.png");
        lblMainMenu2 = new JLabel(new ImageIcon(url));
        lblMainMenu2.setBounds(397, 369, 285, 72);

        // OVERLAY
        url = GameView.class.getResource("/assets/gui/overlay.png");
        lblPause = new JLabel(new ImageIcon(url));
        lblPause.setBounds(0, 0, 1080, 720);

        // BUTTONS
        url = GameView.class.getResource("/assets/gui/continue_btn.png");
        lblContinue = new JLabel(new ImageIcon(url));
        lblContinue.setBounds(397, 235, 285, 72);

        url = GameView.class.getResource("/assets/gui/restart_btn.png");
        lblRestart = new JLabel(new ImageIcon(url));
        lblRestart.setBounds(397, 324, 285, 72);

        url = GameView.class.getResource("/assets/gui/main_menu_btn.png");
        lblMainMenu = new JLabel(new ImageIcon(url));
        lblMainMenu.setBounds(397, 413, 285, 72);

        // PANEL
        pnlPause = new JPanel();
        pnlPause.setLayout(null);
        pnlPause.setBounds(0, 0, 1080, 720);
        pnlPause.setOpaque(false);
        pnlPause.setVisible(false);
        pnlPause.add(lblContinue);
        pnlPause.add(lblRestart);
        pnlPause.add(lblMainMenu);
        pnlPause.add(lblPause);

        pnlGameOver = new JPanel();
        pnlGameOver.setLayout(null);
        pnlGameOver.setBounds(0, 0, 1080, 720);
        pnlGameOver.setOpaque(false);
        pnlGameOver.setVisible(false);
        pnlGameOver.add(lblGameOver);
        pnlGameOver.add(lblPlayAgain);
        pnlGameOver.add(lblMainMenu2);

        this.add(pnlGameOver);
        this.add(pnlPause);
        this.add(lblScoreBoard);
        this.add(lblScore);
        this.add(lblInvincible);

        if(powerUpPresent){
            if (player.getState().equals("jump")) {
                sfxJump.start();
                sfxJump.rewind();
            }
        }

       
        // EVENTS

        lblContinue.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                t.start();
                isGamePaused = false;
                pnlPause.setVisible(false);

            }
        });

        lblRestart.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                restartGame();

            }
        });

        lblMainMenu.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                mainMenu.bgMusic.start();
                isGamePaused = false;
                pnlPause.setVisible(false);
                mainMenu.exitToGame();
                restartGame();

            }
        });

        lblMainMenu2.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                mainMenu.bgMusic.start();
                isGamePaused = false;
                pnlPause.setVisible(false);
                mainMenu.exitToGame();
                restartGame();
                player.state = "run";

            }
        });

        lblPlayAgain.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                restartGame();
                player.state = "run";
                lblInvincible.setVisible(false);

            }
        });

        // KEY LISTENERS
        setFocusable(true);
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {

                if (allowKeys) {

                    switch (e.getKeyCode()) {
                        case KeyEvent.VK_SPACE:
                            player.jump();
                            player.setState("jump");
                            sfxJump.start();
                            sfxJump.rewind();

                            break;
                        case KeyEvent.VK_Q:
                            if (invincibleActive) {
                                player.attack("punch");
                                player.setState("punch");
                            }
                            break;
                        case KeyEvent.VK_W:
                            if (invincibleActive) {
                                player.attack("throw");
                                player.setState("throw");
                            }
                            break;
                        case KeyEvent.VK_ESCAPE:
                            if (isGamePaused) {
                                t.start();
                                pnlPause.setVisible(false);
                                isGamePaused = false;
                            } else {

                                t.stop();
                                gamePaused();
                                isGamePaused = true;
                            }

                            break;
                    }

                }

            }

            @Override
            public void keyReleased(KeyEvent e) {

                if (allowKeys) {
                    if (e.getKeyCode() == KeyEvent.VK_Q || e.getKeyCode() == KeyEvent.VK_W) {
                        player.setState("run");
                        sfxJump.close();
                    }

                }

            }
        });
    }

    JLabel createGifLabel(String gifPath) {
        ImageIcon gifIcon = new ImageIcon(getClass().getResource(gifPath));
        JLabel gifLabel = new JLabel(gifIcon);
        gifLabel.setBounds(xPlayer, yPlayer, gifIcon.getIconWidth(), gifIcon.getIconHeight());
        gifLabel.setVisible(false);
        add(gifLabel);
        return gifLabel;
    }

    void updateGifVisibility() {
        runLabel.setVisible(player.state.equals("run"));
        punchLabel.setVisible(player.state.equals("punch"));
        throwLabel.setVisible(player.state.equals("throw"));
        deadLabel.setVisible(player.state.equals("dead"));
        jumpLabel.setVisible(player.state.equals("jump"));

        updateGifPositions();
    }

    void updateGifPositions() {
        runLabel.setBounds(player.getX(), player.getY(), runLabel.getWidth(), runLabel.getHeight());
        punchLabel.setBounds(player.getX(), player.getY(), punchLabel.getWidth(), punchLabel.getHeight());
        throwLabel.setBounds(player.getX(), player.getY(), throwLabel.getWidth(), throwLabel.getHeight());
        deadLabel.setBounds(player.getX(), player.getY(), deadLabel.getWidth(), deadLabel.getHeight());
        jumpLabel.setBounds(player.getX(), player.getY(), jumpLabel.getWidth(), jumpLabel.getHeight());
    }

    // ANIMATION METHOD
    void animateScene() {

        if (!playerIsDead) {
            score += 1;
            lblScore.setText(strScore + score);
        }

        if (platformCount % 5 == 0 && platformSpeed < maxPlatformSpeed) {
            platformSpeed += 1;
        }

        // PLAYER AND PLATFORM ANIMATION
        if (platformIsMoving) {
            xPlatform -= platformSpeed;
            xPlatform2 -= platformSpeed;
        }

        player.setX(middleX - 400);

        // ENEMY ANIMATION
        if (cursedSpirit.getX() >= 0) {
            cursedSpirit.move(platformSpeed);
        } else {
            cursedSpirit.setX(screenWidth);
            cursedSpirit.randomizeEnemy();
        }

        if (cursedSpirit.getX() <= 0 && cursedSpirit.getX() > -cursedSpirit.getWidth()) {
            xEnemy = 1110;
            cursedSpirit.move(platformSpeed);
            cursedSpirit.randomizeEnemy();
        }

        if (player.getX() >= cursedSpirit.getX()) {
            enemyDirection = "right";
            cursedSpirit.direction = "right";
        } else {
            enemyDirection = "left";
            cursedSpirit.direction = "left";
        }

        // LOOP THE PLATFORM ANIMATION
        if (xPlatform + platform1.getW() < 0) {
            xPlatform = xPlatform2 + platform2.getW();
            platformCount += 1;
            if (platformCount % 4 == 0) {
                spawnPowerUp();
            }
        }

        if (xPlatform2 + platform2.getW() < 0) {
            xPlatform2 = xPlatform + platform1.getW();
            platformCount += 1;
            if (platformCount % 4 == 0) {
                spawnPowerUp();
            }
        }

        // APPLY GRAVITY AND COLLISION DETECTION
        player.applyGravity();
        player.checkCollisionWithTerrain(platform1);
        player.checkCollisionWithTerrain(platform2);

        // POWERUP ANIMATION
        if (powerUpPresent && !playerIsDead) {

            powerUp.move(platformSpeed);
            checkPowerUpCollection();
            
        }

        // ENEMY AND PLAYER COLLISION DETECTION
        checkPlayerEnemyCollision();
        updateGifVisibility();

        repaint();
    }

    // CHECK PLAYER AND ENEMY COLLISION
    void checkPlayerEnemyCollision() {
        int collisionDistance = 90;

        int dx = player.getX() - cursedSpirit.getX();
        int dy = player.getY() - cursedSpirit.getY();
        double distance = Math.sqrt(dx * dx + dy * dy);

        if (distance < collisionDistance && player.getBounds().intersects(cursedSpirit.getBounds())) {
            if (!player.isInvincible()) {
                player.state = "dead";

                gameOver();
            } else {
                cursedSpirit.setX(screenWidth);
                cursedSpirit.randomizeEnemy();
            }
        }
    }

    // SPAWN POWERUP
    void spawnPowerUp() {
        if (!powerUpPresent) {
            int xPowerUp = screenWidth + (int) (Math.random() * 200);
            int yPowerUp = 204;
            powerUp = new PowerUp(xPowerUp, yPowerUp);
            powerUpPresent = true;
        }
    }

    // CHECK POWERUP COLLECTION
    void checkPowerUpCollection() {
        if (player.getBounds().intersects(powerUp.getBounds())) {
            powerUp.collected = true;
            powerUpPresent = false;
            score += 100;
            lblInvincible.setVisible(true);
            player.collectPowerUp();
            invincibleActive = true;
            sfxPowerUp.start();
            sfxPowerUp.rewind();

            flickerTimer = new Timer(200, new ActionListener() {
                boolean visible = true;

                @Override
                public void actionPerformed(ActionEvent e) {
                    lblInvincible.setVisible(visible);
                    visible = !visible;
                }
            });
            flickerTimer.setRepeats(true);
            flickerTimer.start();

            Timer hideTimer = new Timer(5000, e -> {
                flickerTimer.stop();
                lblInvincible.setVisible(false);
            });
            hideTimer.setRepeats(false);
            hideTimer.start();
        }
    }

    // GAME OVER METHOD
    void gameOver() {

        playerIsDead = true;
        platformIsMoving = false;
        allowKeys = false;
        pnlGameOver.setVisible(true);

        if (flickerTimer != null) {
            flickerTimer.stop();
        }

        if (hideTimer != null) {
            hideTimer.stop();
        }

        lblInvincible.setVisible(false);
        bgGameOver.start();

    }

    void gamePaused() {

        pnlPause.setVisible(true);
        runLabel.setVisible(false);
        punchLabel.setVisible(false);
        throwLabel.setVisible(false);
        deadLabel.setVisible(false);
        jumpLabel.setVisible(false);
    }

    // PAINT METHOD
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // BACKGROUND
        g.drawImage(mountain, 0, 0, this);
        g.drawImage(mid, 2, -16, this);
        g.drawImage(near, 367, 132, this);

        // PLATFORM
        g.drawImage(land, xPlatform, yPlatform, this);
        g.drawImage(land, xPlatform2, yPlatform2, this);

        player.drawPlayer(g);

        // ENEMY
        if (platformCount >= 1) {
            cursedSpirit.drawEnemy(g);
        }

        // POWERUP
        if (powerUpPresent) {
            powerUp.drawPowerUp(g);
        }
    }

    private void restartGame() {

        lblInvincible.setVisible(false);
        playerIsDead = false;
        platformIsMoving = true;
        allowKeys = true;
        pnlPause.setVisible(false);
        pnlGameOver.setVisible(false);

        platformCount = 1;
        platformSpeed = 10;

        score = 0;
        lblScore.setText(strScore + score);
        player.setX(xPlayer);
        player.setY(yPlayer);
        cursedSpirit.setX(xEnemy);
        cursedSpirit.setY(yEnemy);

        platform1.setPosition(xPlatform, yPlatform);
        platform2.setPosition(xPlatform2, yPlatform2);

        powerUpPresent = false;
        powerUp = null;
        invincibleActive = false;

        if (bgGameOver != null) {
            bgGameOver.stop();
            bgGameOver.close();
        }

        bgGameOver = new Audio("/assets/audio/gameover_sfx.wav");

        t.restart();

    }

    public static void main(String[] args) {
        JFrame frm = new JFrame();
        frm.setSize(1080, 720);
        frm.setVisible(true);
        frm.setLocationRelativeTo(null);
        frm.setLayout(null);

        JButton btnLaunch = new JButton("PLAY");
        btnLaunch.setBounds(412, 321, 256, 77);

        frm.add(btnLaunch);

        btnLaunch.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                frm.dispose();
                LeapOfSpiritsGame deGame = new LeapOfSpiritsGame(frm);
            }
        });
    }
}
