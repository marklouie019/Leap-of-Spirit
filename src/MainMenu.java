import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.net.URL;

public class MainMenu extends JPanel {

    Image bg;
    URL url;
    JLabel lblBg;
    JLabel lblPlay;
    JLabel lblQuit;
    JLabel lblTitle;
    LeapOfSpiritsGame lGame;
    CardLayout lmCard;
    JPanel startPanel; 
    GameView leapOfSpirits;
    Audio bgMusic, sfxYuji;
    
    public MainMenu(LeapOfSpiritsGame lGame) {

        lmCard = new CardLayout();
        startPanel = new JPanel();
        startPanel.setLayout(null);
        leapOfSpirits = new GameView(this);
        leapOfSpirits.setFocusable(true);
        lblBg = new JLabel();

        // BG MUSIC
        bgMusic = new Audio("/assets/audio/jjk_bg.wav");
        sfxYuji = new Audio("/assets/audio/yuji_vo1.wav");
        bgMusic.start();

        this.lGame = lGame;
        this.setLayout(lmCard);

        // BACKGROUND IMAGE
        url = MainMenu.class.getResource("/assets/gui/main_menu_bg.png");
        lblBg = new JLabel(new ImageIcon(url));
        lblBg.setBounds(0, 0, 1080, 720);

        // TITLE LABEL
        url = MainMenu.class.getResource("/assets/gui/title.png");
        lblTitle = new JLabel(new ImageIcon(url));
        lblTitle.setBounds(257, 103, 630, 118);

        // PLAY BUTTON
        url = MainMenu.class.getResource("/assets/gui/play_btn.png");
        lblPlay = new JLabel(new ImageIcon(url));
        lblPlay.setBounds(397, 280, 285, 72);

        // QUIT BUTTON
        url = MainMenu.class.getResource("/assets/gui/quit_btn.png");
        lblQuit = new JLabel(new ImageIcon(url));
        lblQuit.setBounds(397, 369, 285, 72);

        startPanel.add(lblTitle);
        startPanel.add(lblPlay);
        startPanel.add(lblQuit);
        startPanel.add(lblBg);

        this.add(startPanel, "MAIN MENU");
        this.add(leapOfSpirits, "GAME VIEW");

        lblPlay.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                startGame();
               
            }
        });

        lblQuit.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                bgMusic.stop();
                lGame.dispose();
                lGame.baseFrame.setVisible(true);
               
            }
        });

    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(bg, 0, 0, getWidth(), getHeight(), startPanel);
    }

    public void startGame(){
        lmCard.show(this, "GAME VIEW");
        leapOfSpirits.requestFocusInWindow();
        bgMusic.stop();
        sfxYuji.start();
        
    }

    public void exitToGame(){
        lmCard.show(this, "MAIN MENU");
        bgMusic.start();
    }
}
