package Rooms;

import Collision.Collidable;
import Items.Inventory;
import Items.Item;
import Main.Settings;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.ArrayList;

public abstract class Room implements Collidable {
    protected String id;
    protected BufferedImage image;
    protected Inventory items;
    protected ArrayList<Rectangle> collisionRectangles;

    public abstract void update();
    public abstract void draw(Graphics2D g2);

    public ArrayList<Item> getItems() {
        return items.getItems();
    }

    public void Hitbox(Graphics2D g2) {
        if (Settings.getShowHitBoxes()) {
            g2.setColor(Color.RED);
            for (Rectangle rectangle : collisionRectangles) {
                g2.draw(rectangle);
            }

            g2.setColor(Color.BLUE);
            for (Item item : items.getItems()) {
                if (item.isVisible) {
                    for (Rectangle rectangle : item.GetCollisionRectangle()) {
                        g2.draw(rectangle);
                    }
                }
            }
        }
    }
}