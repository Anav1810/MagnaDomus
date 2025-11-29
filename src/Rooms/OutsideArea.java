package Rooms;

import Items.Inventory;
import Items.Key;
import Items.Item;

import javax.imageio.ImageIO;
import java.awt.*;

public class OutsideArea extends Room {
    Boolean has_let_go = true;
    Key white_key;

    public OutsideArea() {
        id = "OutsideArea";

        white_key = new Key("Outside_key", 123, 100, 100, "white");
        white_key.isVisible = true;

        // adding items
        items = new Inventory();
        items.addItem(white_key);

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
        for(Item item : items.getItems()){
            item.draw(g2);
        }
    }
}