import java.awt.*;
import java.awt.event.KeyListener;
import java.awt.event.KeyEvent;

public class Player extends Character{
    GameArea gameArea;
    KeyHandler keyHandler;

    Player(int x, int y, int speed, GameArea gameArea, KeyHandler keyHandler) {
        super(x, y, speed);
        this.gameArea = gameArea;
        this.keyHandler = keyHandler;
    }

    public void update(){
        if (keyHandler.up)    y -= speed;
        if (keyHandler.down)  y += speed;

        if (keyHandler.left)  x -= speed;
        if (keyHandler.right) x += speed;
    }

    public void draw(Graphics2D g2){
        g2.setColor(Color.white);
        g2.fillRect(x, y, gameArea.finalSize, gameArea.finalSize);
    }
}
