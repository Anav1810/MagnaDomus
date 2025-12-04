package Rooms;

import Collision.CollisionManager;
import Entity.Player;
import Items.Inventory;
import Items.Item;
import Items.Key;
import Items.ToolBar;
import Main.GameState;
import Main.KeyHandler;

import javax.imageio.ImageIO;
import java.awt.*;
import java.util.ArrayList;
import java.util.Arrays;

public class MainRoom extends Room {
    boolean cage = false;

    Rectangle cageBox;
    boolean itemInCage = false;

    Rectangle left_door;
    Rectangle right_door;
    Rectangle right_door_interact;
    Rectangle right_door_access;
    Rectangle back_door;

    Key generator_key;

    public MainRoom() {
        id = "MainRoom";
        hint = "If only you could replace the key with something else.";
        startPosition[0] = 750;
        startPosition[1] = 600;

        cageBox = new Rectangle(1056, 455, 245, 239);

        left_door = new Rectangle(162, 314, 17, 145);
        right_door = new Rectangle(1313, 312, 14, 154);
        back_door = new Rectangle(549, 708, 383, 17);
        right_door_interact = new Rectangle(1274, 314, 37, 150);
        right_door_access = new Rectangle(1302, 311, 37, 150);

        collisionRectangles.add(new Rectangle(211, 508, 122, 79));
        collisionRectangles.add(new Rectangle(619, 328, 408, 122));
        collisionRectangles.add(new Rectangle(144, 114, 1198, 101));
        collisionRectangles.add(new Rectangle(143, 51, 35, 261));
        collisionRectangles.add(new Rectangle(1303, 83, 38, 227));
        collisionRectangles.add(new Rectangle(1303, 471, 39, 253));
        collisionRectangles.add(new Rectangle(935, 694, 404, 33));
        collisionRectangles.add(new Rectangle(145, 460, 33, 260));
        collisionRectangles.add(new Rectangle(144, 696, 400, 26));
        collisionRectangles.add(new Rectangle(141, 312, 16, 146));

        if(!GameState.getBoolean("generatorUnlocked")){
            collisionRectangles.add(right_door_access);
        }

        generator_key = new Key("Generator_Key", 2, 1100, 500, "black");
        generator_key.isVisible = true;

        items = new Inventory();

        items.addItem(generator_key);

        try {
            image = ImageIO.read(getClass().getResource("/Res/rooms/Main Room/Main_Room.png"));
        } catch (Exception e) {
            System.out.println("Room image not found");
            e.printStackTrace();
        }

        try {
            overlays.add(ImageIO.read(getClass().getResource("/Res/rooms/Main Room/Cage.png")));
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
    public void update(Player player, KeyHandler keyHandler) {
        handleInteraction(player, keyHandler);
        for(Item item : items.getItems()){
            item.update();
        }
    }

    @Override
    public void draw(Graphics2D g2) {
        g2.drawImage(image, 0, 0, 1475, 730, null);

        if(cage){
            g2.drawImage(overlays.get(0), 1040, 450, 274, 279, null);
        }
        Hitbox(g2);

        for(Item item : items.getItems()){
            item.draw(g2);
        }
    }

    public void handleInteraction(Player player , KeyHandler keyHandler) {
        itemInCage = false;

        for(Item item : items.getItems()) {
            if(CollisionManager.checkItemCollisionWithRect(item,
                    new ArrayList<>(Arrays.asList(cageBox))) && item.isVisible) {
                itemInCage = true;
                break;
            }
        }

        // Only update if state changed
        if(itemInCage == cage) {
            // When itemInCage == true, cage should be false (inactive)
            // When itemInCage == false, cage should be true (active)
            if(itemInCage) {  // Item inside → remove collision, cage inactive
                collisionRectangles.remove(cageBox);
                cage = false;
            } else {          // Item not inside → add collision, cage active
                collisionRectangles.add(cageBox);
                cage = true;
            }
        }

        if(CollisionManager.checkPlayerCollisionWithRect(player, new ArrayList<>(Arrays.asList(right_door_interact))) && keyHandler.interact) {
            if(ToolBar.getSelectedItem().id == 2){
                collisionRectangles.remove(right_door_access);
            }
            else{
                System.out.println("The door appears to be locked.");
            }
        }

        if(CollisionManager.checkPlayerCollisionWithRect(player, new ArrayList<>(Arrays.asList(right_door)))) {
            nextRoom = 4;
        }

        if(CollisionManager.checkPlayerCollisionWithRect(player, new ArrayList<>(Arrays.asList(left_door))) && GameState.getBoolean("powerOn")) {
            nextRoom = 5;
        }

        if(CollisionManager.checkPlayerCollisionWithRect(player, new ArrayList<>(Arrays.asList(back_door)))) {
            nextRoom = 1;
        }

    }

    @Override
    public ArrayList<Rectangle> getCollisionRectangles() {
        return collisionRectangles;
    }
}
