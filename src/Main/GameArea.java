package Main;

import Collision.CollisionManager;
import Entity.Player;
import Rooms.RoomManager;
import com.sun.tools.javac.Main;

import javax.swing.*;
import java.awt.*;

public class GameArea extends JPanel implements Runnable {
    final int actualSize = 64; // actual resolution of the sprites
    final int scale = 2; // scale them in order to make them actually visible

    public final int finalSize = actualSize * scale;
    final int height = 1080;
    final int width = 1920;

    Thread gamethread;
    boolean end = false;
    boolean main = false;

    KeyHandler keyHandler;
    Player player;
    RoomManager room;
    MainMenu mainMenu;

    int FPS = 60;

    GameArea() {
        setPreferredSize(new Dimension(width, height));
        setDoubleBuffered(true);
        setBackground(Color.lightGray);

        keyHandler = new KeyHandler();
        addKeyListener(keyHandler);
        setFocusable(true);

        mainMenu = new MainMenu(this);
        CollisionManager collisionManager = new CollisionManager();

        room = new RoomManager();
        player = new Player(100, 100, new Rectangle(155, 150, 15, 40), 3, this, keyHandler, collisionManager, room);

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

            if(keyHandler.escape == true){
                main = true;
                update_main();
                repaint();
            }
            else {
                update();
                repaint();
            }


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
        room.update();
        player.update();
    }

    public void update_main(){
        System.out.println("Updating Main Menu");
    }


    @Override
    public void paintComponent(Graphics g){
        super.paintComponent(g);
        Graphics2D g2 =  (Graphics2D) g;

        if(main) {
            mainMenu.draw(g2);
        }
        else{
            room.draw(g2);
            player.draw(g2);
        }

    }
}
