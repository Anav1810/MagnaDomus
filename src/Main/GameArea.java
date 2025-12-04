package Main;

import Collision.CollisionManager;
import Entity.Player;
import Rooms.RoomManager;
import com.sun.tools.javac.Main;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class GameArea extends JPanel implements Runnable {
    //TODO: REMOVE REMOVE
    private boolean collisionToolEnabled = false;
    private Point rectStart;
    private Rectangle dragRect;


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
//    MainMenu mainMenu;

    int FPS = 60;

    GameArea() {
        addMouseListener(new MouseAdapter() {
            public void mousePressed(MouseEvent e) {
                if (collisionToolEnabled) {
                    rectStart = e.getPoint();
                    dragRect = new Rectangle();
                }
            }
            public void mouseReleased(MouseEvent e) {
                if (collisionToolEnabled && dragRect != null) {
                    System.out.println("new Rectangle(" +
                            dragRect.x + ", " + dragRect.y + ", " +
                            dragRect.width + ", " + dragRect.height + "),");
                }
                rectStart = null;
                dragRect = null;
            }
        });

        addMouseMotionListener(new MouseAdapter() {
            public void mouseDragged(MouseEvent e) {
                if (collisionToolEnabled && rectStart != null) {
                    int x = Math.min(rectStart.x, e.getX());
                    int y = Math.min(rectStart.y, e.getY());
                    int w = Math.abs(e.getX() - rectStart.x);
                    int h = Math.abs(e.getY() - rectStart.y);
                    dragRect.setBounds(x, y, w, h);
                    repaint();
                }
            }
        });

        setPreferredSize(new Dimension(width, height));
        setDoubleBuffered(true);
        setBackground(Color.lightGray);

        keyHandler = new KeyHandler();
        addKeyListener(keyHandler);
        setFocusable(true);

//        mainMenu = new MainMenu(this);
        CollisionManager collisionManager = new CollisionManager();

        room = new RoomManager();
        player = new Player(1400, 700, new Rectangle(1455, 750, 15, 40), 3, this, keyHandler, collisionManager, room);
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
//                mainMenu.updateButtonStates();
                main = true;
                update();
                repaint();
            }
            else {
//                mainMenu.updateButtonStates();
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

//    public void update(){
//        room.update();
//        player.update();
//    }
    public void update(){
        room.update(player, keyHandler);
        player.update();

        // Toggle collision tool with F1
        if (keyHandler.f1) {  // Add public boolean f1 = false; to KeyHandler
            collisionToolEnabled = !collisionToolEnabled;
            System.out.println("Collision Tool: " + (collisionToolEnabled ? "ON" : "OFF"));
        }
    }


    public void update_main(){
        System.out.println("Updating Main Menu");
    }


    @Override
    public void paintComponent(Graphics g){
        super.paintComponent(g);
        Graphics2D g2 =  (Graphics2D) g;

        if(main) {
//            mainMenu.draw(g2);
        }
        else {
            room.draw(g2);
            player.draw(g2);

            if (collisionToolEnabled) {
                g2.setColor(Color.RED);
                g2.setStroke(new BasicStroke(3));
                if (dragRect != null) {
                    g2.draw(dragRect);
                    g2.drawString("X:" + dragRect.x + " Y:" + dragRect.y +
                                    " W:" + dragRect.width + " H:" + dragRect.height,
                            dragRect.x, dragRect.y - 5);
                }
                g2.setColor(Color.WHITE);
                g2.drawString("COLLISION TOOL ACTIVE (F1 to toggle)", 10, 30);
            }
        }
    }
}
