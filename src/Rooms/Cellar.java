package Rooms;

import Collision.CollisionManager;
import Entity.Player;
import Items.Inventory;
import Items.Item;
import Main.GameState;
import Main.KeyHandler;

import javax.imageio.ImageIO;
import java.awt.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

public class Cellar extends Room{
    Rectangle[] leverRect;
    private HashMap<Rectangle, Boolean> levers = new HashMap<>();
    private Rectangle mainValveRect;
    private Rectangle exit;


    public Cellar() {
        id = "Cellar";
        hint = "The barrels seem to be in an interesting shape";
        startPosition[0] = 100;
        startPosition[1] = 550;

        exit = new Rectangle(4, 708, 1401, 16);

        leverRect = new Rectangle[] {
                new Rectangle(150, 600, 40, 80),
                new Rectangle(437, 600, 40, 80),
                new Rectangle(725, 600, 40, 80),
                new Rectangle(1012, 600, 40, 80),
                new Rectangle(1300, 600, 40, 80)
        };

        levers.put(leverRect[0], false);
        levers.put(leverRect[1], false);
        levers.put(leverRect[2], false);
        levers.put(leverRect[3], false);
        levers.put(leverRect[4], false);

        mainValveRect = new Rectangle(659, 496, 156, 78);

        collisionRectangles.add(new Rectangle(641, 348, 223, 61));
        collisionRectangles.add(new Rectangle(264, 207, 376, 131));
        collisionRectangles.add(new Rectangle(825, 214, 392, 117));
        collisionRectangles.add(new Rectangle(1057, 316, 145, 137));
        collisionRectangles.add(new Rectangle(364, -59, 116, 60));
        collisionRectangles.add(new Rectangle(240, 304, 175, 176));
        collisionRectangles.add(new Rectangle(3, 273, 272, 203));
        collisionRectangles.add(new Rectangle(1190, 262, 276, 210));



        items = new Inventory();

        try {
            image = ImageIO.read(getClass().getResource("/Res/rooms/Basement/Wine_Cellar.png"));
        } catch (Exception e) {
            System.out.println("Room image not found");
            e.printStackTrace();
        }

        try {
            overlays.add(ImageIO.read(getClass().getResource("/Res/rooms/Basement/Lever_OFF.png")));
            overlays.add(ImageIO.read(getClass().getResource("/Res/rooms/Basement/Lever_ON.png")));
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

        for (Rectangle leverRect : levers.keySet()) {
            int overlayIndex = levers.get(leverRect) ? 1 : 0;
            g2.drawImage(overlays.get(overlayIndex),
                    leverRect.x, leverRect.y, leverRect.width, leverRect.height, null);
        }

        Hitbox(g2);

        for(Item item : items.getItems()){
            item.draw(g2);
        }
    }

    public void handleInteraction(Player player , KeyHandler keyHandler) {
        for (Rectangle leverRect : levers.keySet()) {
            if (CollisionManager.checkPlayerCollisionWithRect(player, new ArrayList<Rectangle>(Arrays.asList(leverRect))) && keyHandler.interact) {
                levers.put(leverRect, !levers.get(leverRect));
                keyHandler.interact = false;
                return;
            }
        }
        if (CollisionManager.checkPlayerCollisionWithRect(player, new ArrayList<>(Arrays.asList(mainValveRect))) && keyHandler.interact) {
            boolean correct = levers.get(leverRect[0]) == true &&
                    levers.get(leverRect[1]) == false &&
                    levers.get(leverRect[2]) == true &&
                    levers.get(leverRect[3]) == false &&
                    levers.get(leverRect[4]) == true;

            if (correct) {
                GameState.set("fountainDrained", true);
            }
            keyHandler.interact = false;
        }

        if(CollisionManager.checkPlayerCollisionWithRect(player, new ArrayList<>(Arrays.asList(exit)))){
            nextRoom = 1;
        }
    }

    @Override
    public ArrayList<Rectangle> getCollisionRectangles() {
        return collisionRectangles;
    }
}
