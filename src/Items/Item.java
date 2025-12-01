package Items;

import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.image.BufferedImage;
import java.util.ArrayList;

public abstract class Item {
    int x;
    int y;
    String name;
    int id;
    BufferedImage[] image;
    public boolean isVisible = false;
    Rectangle collisionRectangle;

    Item(String name, int id, int x, int y) {
        this.x = x;
        this.y = y;
        this.name=name;
        this.id = id;
    }

    public abstract void update();
    public abstract void draw(Graphics2D g2);
    public abstract void changePosition(int x, int y);
    public abstract BufferedImage getPNG();
    public abstract ArrayList<Rectangle> GetCollisionRectangle();
}
