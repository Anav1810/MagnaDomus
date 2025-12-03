package Main;

import javax.swing.*;
import java.awt.*;


public class GUI {
    public int height;
    public int width;
    JFrame frame;

    GUI(int height, int width) {
        frame = new JFrame();
        this.height = height;
        this.width = width;
    }

    GUI(){
        frame = new JFrame();
        this.height = (int) Toolkit.getDefaultToolkit().getScreenSize().getHeight() - 100;
        this.width = (int) Toolkit.getDefaultToolkit().getScreenSize().getWidth() - 50;
    }

    void start() {
        GameArea game = new GameArea();
        game.setLayout(null);

        frame.setSize(width, height);
        frame.setTitle("Magna Domus");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Make sure the window closes when the cross is pressed
        frame.setResizable(false);
        frame.setLocationRelativeTo(null); // Centre the screen
        frame.add(game);
        frame.setVisible(true);

        game.StartThread();
    }
}
