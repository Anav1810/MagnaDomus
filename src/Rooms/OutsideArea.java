package Rooms;

import Items.Inventory;
import Items.Key;
import Items.Item;
import Main.Main;

import javax.imageio.ImageIO;
import java.awt.*;
import java.util.ArrayList;

public class OutsideArea extends Room {
    Key white_key;
    Key white_key1;
    Key white_key2;
    Key white_key3;

    public OutsideArea() {
        id = "OutsideArea";

        collisionRectangles = new ArrayList<>();
        collisionRectangles.add(new Rectangle(500,500,150, 160));

        white_key = new Key("Outside_key", 123, 100, 100, "white");
        white_key.isVisible = true;

        white_key1 = new Key("Outside_key", 123, 300, 350, "white");
        white_key1.isVisible = true;

        white_key2 = new Key("Outside_key", 123, 400, 100, "white");
        white_key2.isVisible = true;

        white_key3 = new Key("Outside_key", 123, 100, 500, "white");
        white_key3.isVisible = true;

        // adding items
        items = new Inventory();
        items.addItem(white_key);
        items.addItem(white_key1);
        items.addItem(white_key2);
        items.addItem(white_key3);

        try {
            image = ImageIO.read(getClass().getResource("/Res/rooms/test.png"));
        } catch (Exception e) {
            System.out.println("Room image not found");
            e.printStackTrace();
        }
    }
    public void removeItem(Item item){
        items.removeItem(item);
    }

    public void addItem(Item item){
        items.addItem(item);
    }

    @Override
    public void update() {
        for(Item item : items.getItems()){
            item.update();
        }
    }

    @Override
    public void draw(Graphics2D g2) {
        g2.drawImage(image, 0, 0, 700, 400, null);

        Hitbox(g2);

        for(Item item : items.getItems()){
            item.draw(g2);
        }
    }

    @Override
    public ArrayList<Rectangle> getCollisionRectangles() {
        return collisionRectangles;
    }
}