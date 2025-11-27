import javax.swing.*;
import java.awt.*;

public class GUI {
    int height;
    int width;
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
        frame.setSize(width, height);
        frame.setTitle("Magna Domus");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        frame.setVisible(true);
    }
}
