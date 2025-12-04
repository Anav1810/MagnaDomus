package Rooms;

import java.awt.*;

import Entity.Player;
import Main.KeyHandler;

public class RoomManager {
    private Room currentRoom;

    private final Room outsideArea = new OutsideArea();
    private final Room cellar = new Cellar();
    private final Room mainRoom = new MainRoom();
    private final Room generatorRoom = new GeneratorRoom();

    public RoomManager() {
        currentRoom = mainRoom;  // default starting room
    }


    public Room getRoom() {
        return currentRoom;
    }

    public void update(Player player, KeyHandler keyHandler) {
        currentRoom.update(player, keyHandler);

        int nextRoomId = currentRoom.getNextRoomID();

        if (nextRoomId != 0) {
            setRoomById(nextRoomId, player);
            currentRoom.setNextRoomID(0);
        }
    }

    private void setRoomById(int roomId, Player player) {
        switch (roomId) {
            case 1:
                currentRoom = outsideArea;
                player.setPosition(currentRoom.getStartPosition());
                break;
            case 2:
                currentRoom.startPosition[0] = 1400;
                currentRoom.startPosition[1] = 174;
                currentRoom = cellar;
                player.setPosition(currentRoom.getStartPosition());
                break;
            case 3:
                currentRoom.startPosition[0] = 740;
                currentRoom.startPosition[1] = 230;
                currentRoom = mainRoom;
                player.setPosition(currentRoom.getStartPosition());
                break;
            case 4:
                currentRoom.startPosition[0] = 1232;
                currentRoom.startPosition[1] = 382;
                currentRoom = generatorRoom;
                player.setPosition(currentRoom.getStartPosition());
                break;
            default:
                System.out.println("Unknown nextRoom id: " + roomId);
        }
    }

    public void draw(Graphics2D g2) {
        currentRoom.draw(g2);
    }
}
