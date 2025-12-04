package Rooms;

import Collision.Collidable;
import Entity.Player;
import Items.Inventory;
import Items.Item;
import Main.KeyHandler;
import Main.Settings;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.ArrayList;

public abstract class Room implements Collidable {
    protected String id;
    protected BufferedImage image;
    protected ArrayList<BufferedImage> overlays = new ArrayList<BufferedImage>();
    Inventory<Item> items;
    protected ArrayList<Rectangle> collisionRectangles = new ArrayList<Rectangle>();
    protected int nextRoom;
    protected int[] startPosition = new int[2];
    protected String hint = "No hint available.";


    public abstract void update(Player player, KeyHandler keyHandler);
    public abstract void draw(Graphics2D g2);
    public abstract void addItem(Item item);
    public abstract void removeItem(Item item);

    public String getHint() {
        return hint;
    }

    public ArrayList<Item> getItems() {
        return items.getItems();
    }

    public int getNextRoomID(){
        return nextRoom;
    }

    public void setNextRoomID(int nextRoomID){
        nextRoom = nextRoomID;
    }

    public int[] getStartPosition(){
        return startPosition;
    }

    public void Hitbox(Graphics2D g2) {
        if (Settings.getShowHitBoxes()) {
            g2.setColor(Color.RED);
            for (Rectangle rectangle : collisionRectangles) {
                g2.draw(rectangle);
            }

            g2.setColor(Color.BLUE);
            for (Item item : items.getItems()) {
                if (item.isVisible && item.getCollisionRectangles() != null) {  // ADD NULL CHECK
                    for (Rectangle rectangle : item.getCollisionRectangles()) {
                        g2.draw(rectangle);
                    }
                }
            }
        }
    }
}