package Rooms;

import Collision.CollisionManager;
import Entity.Player;
import Items.Inventory;
import Items.Key;
import Items.Item;
import Items.ToolBar;
import Main.GameState;
import Main.KeyHandler;

import javax.imageio.ImageIO;
import java.awt.*;
import java.util.ArrayList;
import java.util.Arrays;

public class OutsideArea extends Room {
    Key decoy_white;
    Key actual_key;

    boolean fountain = false;

    Rectangle mansion_door = new Rectangle(708, 131, 63, 71);
    Rectangle secret_door = new Rectangle(1385, 71, 33, 53);
    boolean doorUnlocked = false;

    Rectangle fountain_rect = new Rectangle(550,470,375, 200);

    public OutsideArea() {
        id = "OutsideArea";
        hint = "Use, WASD to move around, E to pickup and R to drop, and finally space to interact. Try exploring all corners of the mansion.";

        startPosition[0] = 100;
        startPosition[1] = 550;

        collisionRectangles.add(fountain_rect);
        collisionRectangles.add(new Rectangle(164, 187, 339, 101));
        collisionRectangles.add(new Rectangle(955, 181, 348, 107));
        collisionRectangles.add(new Rectangle(502, 283, 126, 80));
        collisionRectangles.add(new Rectangle(845, 276, 128, 86));
        collisionRectangles.add(new Rectangle(1310, 306, 54, 93));
        collisionRectangles.add(new Rectangle(124, 302, 75, 110));
        collisionRectangles.add(new Rectangle(520, 5, 459, 126));
        collisionRectangles.add(new Rectangle(155, 2, 336, 55));
        collisionRectangles.add(new Rectangle(976, 3, 339, 51));


        decoy_white = new Key("Fake_key", 0, 100, 100, "white");
        decoy_white.isVisible = true;

        actual_key = new Key("Real_key", 1, 736, 580, "white");
        actual_key.isVisible = false;


        items = new Inventory();
        items.addItem(decoy_white);
        items.addItem(actual_key);

        try {
            image = ImageIO.read(getClass().getResource("/Res/rooms/Outside area/exterior_1.png"));
        } catch (Exception e) {
            System.out.println("Room image not found");
            e.printStackTrace();
        }

        try {
            overlays.add(ImageIO.read(getClass().getResource("/Res/rooms/Outside area/door.png")));
        } catch (Exception e) {
            System.out.println("Room image not found");
            e.printStackTrace();
        }
    }

    @Override
    public void removeItem(Item item){
        items.removeItem(item);
    }

    @Override
    public void addItem(Item item){
        items.addItem(item);
    }

    @Override
    public void update(Player player, KeyHandler keyHandler) {
        handleInteraction(player, keyHandler);
        for(Item item : items.getItems()){
            item.update();
        }
    }

    @Override
    public void draw(Graphics2D g2) {
        g2.drawImage(image, 0, 0, 1475, 730, null);

        g2.drawImage(overlays.get(0), 1350, 50, 100, 100, null);

        Hitbox(g2);

        for(Item item : items.getItems()){
            item.draw(g2);
        }
    }

    public void handleInteraction(Player player , KeyHandler keyHandler) {
        if (CollisionManager.checkPlayerCollisionWithRect(player, new ArrayList<Rectangle>(Arrays.asList(mansion_door))) && keyHandler.interact) {
            if (!doorUnlocked) {
                Item key = ToolBar.getSelectedItem();
                if (key != null && (key.id == 1)) {
                    doorUnlocked = true;
                    nextRoom = 3;
                    ToolBar.removeItem(key);
                }
            }
            else{
                nextRoom = 3;
            }
        }

        if(GameState.getBoolean("fountainDrained") && !fountain) {
            try {
                image = ImageIO.read(getClass().getResource("/Res/rooms/Outside area/exterior_2.png"));
            } catch (Exception e) {
                System.out.println("Room image not found");
                e.printStackTrace();
            }

            actual_key.isVisible = true;
            fountain = true;
            collisionRectangles.remove(fountain_rect);
        }

        if (CollisionManager.checkPlayerCollisionWithRect(player, new ArrayList<Rectangle>(Arrays.asList(secret_door))) && keyHandler.interact) {
            nextRoom = 2;
        }
    }


    @Override
    public ArrayList<Rectangle> getCollisionRectangles() {
        return collisionRectangles;
    }
}