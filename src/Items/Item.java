package Items;

import java.awt.*;
import java.awt.image.BufferedImage;

public abstract class Item {
    int x, y;
    String name;
    int id;
    BufferedImage[] image;
    public boolean isVisible = false;

    Item(String name, int id, int x, int y) {
        this.x = x;
        this.y = y;
        this.name=name;
        this.id = id;
    }

    public abstract void update();
    public abstract void draw(Graphics2D g2);
    public abstract BufferedImage getPNG();
}
