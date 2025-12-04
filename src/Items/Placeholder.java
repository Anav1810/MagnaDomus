package Items;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.ArrayList;

public class Placeholder extends Item {

    Placeholder(String name, int id, int x, int y) {
        super(name, id, x, y);
    }

    @Override
    public void update() {

    }

    @Override
    public void draw(Graphics2D g2) {

    }

    @Override
    public void changePosition(int x, int y) {

    }

    @Override
    public BufferedImage getPNG() {
        return null;
    }

    @Override
    public ArrayList<Rectangle> getCollisionRectangles() {
        return null;
    }
}
