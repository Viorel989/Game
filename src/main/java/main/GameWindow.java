package main;

import javax.swing.*;
import java.awt.event.WindowEvent;
import java.awt.event.WindowFocusListener;

public class GameWindow {

    private final JFrame jframe;

    public GameWindow(GamePanel gamePanel) {
        // new JFrame window:
        jframe = new JFrame();

        // set to close on exit
        jframe.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // add a panel
        jframe.add(gamePanel);
        // set location
        //jframe.setLocationRelativeTo(null);
        jframe.setResizable(false);
        jframe.pack();
        jframe.setLocationRelativeTo(null);
        // set the window as visible
        jframe.setVisible(true);

        jframe.addWindowFocusListener(new WindowFocusListener() {
            @Override
            public void windowGainedFocus(WindowEvent e) {
            }

            @Override
            public void windowLostFocus(WindowEvent e) {
                gamePanel.getGame().windowFocusLost();
            }
        });
    }
}
