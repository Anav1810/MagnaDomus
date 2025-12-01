package Rooms;

import java.awt.*;
import Main.KeyHandler;

public class RoomManager {
    private Room currentRoom;

    public RoomManager() {
        currentRoom = new OutsideArea();  // default starting room
    }

    public void setRoom(Room newRoom) {
        currentRoom = newRoom;
    }

    public Room getRoom() {
        return currentRoom;
    }

    public void update() {
        currentRoom.update();
    }

    public void draw(Graphics2D g2) {
        currentRoom.draw(g2);
    }
}