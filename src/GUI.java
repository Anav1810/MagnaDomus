import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyListener;
import java.awt.event.KeyEvent;

class GameArea extends JPanel implements Runnable {
    final int actualSize = 16; // actual resolution of the sprites
    final int scale = 4; // scale them in order to make them actually visible

    final int finalSize = actualSize * scale;
    final int height = 1080;
    final int width = 1536;

    Thread gamethread;
    boolean end = false;

    boolean up, down, left, right;
    int playerx = 100, playery = 100;
    int playerSpeed = 3;

    KeyHandler keyHandler;
    Player player;

    int FPS = 60;

    GameArea() {
        setPreferredSize(new Dimension(width, height));
        setDoubleBuffered(true);
        setBackground(Color.black);

        keyHandler = new KeyHandler();
        addKeyListener(keyHandler);
        setFocusable(true);

        player = new Player(100, 100, 4, this, keyHandler);

    }

    public void StartThread(){
        gamethread = new Thread(this);
        gamethread.start();
    }
    @Override
    public void run() {
        double timeperframe = 1000.0/FPS;
        while(!end){
            long startTime = System.currentTimeMillis();

            update();
            repaint();

            long frameTime = System.currentTimeMillis() - startTime;

            long sleepTime = (long)(timeperframe - frameTime);
            if (sleepTime < 0) sleepTime = 0; // avoid negative sleep

            try {
                Thread.sleep(sleepTime);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

        }
    }

    public void update(){
        player.update();
    }

    @Override
    public void paintComponent(Graphics g){
        super.paintComponent(g);
        Graphics2D g2 =  (Graphics2D) g;

        player.draw(g2);
    }
}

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
        GameArea game = new GameArea();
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
