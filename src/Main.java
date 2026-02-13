import javax.swing.*;
import java.awt.event.*;

public class Main {

    public static void main(String[] args){
        
        JFrame frm = new JFrame("LAUNCHER");
        frm.setSize(1440, 720);
        frm.setLocationRelativeTo(null);
        frm.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frm.setLayout(null);

        JButton btnLaunch = new JButton("PLAY");
        btnLaunch.setBounds(412, 321, 256, 77);
        frm.add(btnLaunch);

        btnLaunch.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                
                frm.setVisible(false); 
                new LeapOfSpiritsGame(frm); 
            }
        });

        frm.setVisible(true);
    }
}
