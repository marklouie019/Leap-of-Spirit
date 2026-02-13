import java.awt.event.*;
import javax.swing.*;

public class LeapOfSpiritsGame extends JFrame {
    
    JFrame baseFrame;
    MainMenu mainMenu;
    
    public LeapOfSpiritsGame(JFrame baseFrame) {

        mainMenu = new MainMenu(this);

        this.baseFrame = baseFrame;
        this.setTitle("Leap of Spirits");
        this.setSize(1080, 720);
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        this.setVisible(true);
        this.add(mainMenu);
       
        this.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                baseFrame.setVisible(true); 
                mainMenu.bgMusic.stop();
            }
            
        });

    }

}
