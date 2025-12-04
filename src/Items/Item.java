package Items;

import Collision.Collidable;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.ArrayList;

public abstract class Item implements Collidable {
    int x;
    int y;
    public String name;
    public int id;
    BufferedImage[] image;
    public boolean isVisible = false;
    Rectangle collisionRectangle;
    ArrayList<Rectangle> collisionRectangles = new ArrayList<>();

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
}
