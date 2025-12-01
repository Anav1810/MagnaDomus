package Collision;

import Items.Item;
import Rooms.Room;

import java.awt.Rectangle;
import java.util.ArrayList;

// AI GENERATED class with a lot of changes
public class CollisionManager {
    public boolean checkPlayerCollisionWithRoom(Collidable player, Room room) {

        ArrayList<Rectangle> playerRects = player.getCollisionRectangles();


        if (checkRectListCollision(playerRects, room.getCollisionRectangles())) {
            return true;
        }


        return false;
    }

    public ArrayList<Item> checkPlayerCollisionWithItems (Collidable player, Room room) {
        ArrayList<Item> items = new  ArrayList<>();
        ArrayList<Rectangle> playerRects = player.getCollisionRectangles();

        for(Item item: room.getItems()) {
            if(checkRectListCollision(playerRects, item.GetCollisionRectangle()) && item.isVisible){
                items.add(item);
            }
        }

        return items;
    }

    private boolean checkRectListCollision(ArrayList<Rectangle> a,
                                           ArrayList<Rectangle> b) {
        for (Rectangle ra : a) {
            for (Rectangle rb : b) {
                if (ra.intersects(rb)) {
                    return true;
                }
            }
        }
        return false;
    }
}
