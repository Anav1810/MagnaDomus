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
    private final Room finalRoom = new FinalRoom();

    public RoomManager() {
        currentRoom = outsideArea;  // default starting room
    }


    public Room getRoom() {
        return currentRoom;
    }

    public int getCurrentRoomId() {
        if (currentRoom == outsideArea) return 1;
        if (currentRoom == cellar) return 2;
        if (currentRoom == mainRoom) return 3;
        if (currentRoom == generatorRoom) return 4;
        if (currentRoom == finalRoom) return 5;
        return 1;
    }

    public void update(Player player, KeyHandler keyHandler) {
        currentRoom.update(player, keyHandler);

        int nextRoomId = currentRoom.getNextRoomID();

        if (nextRoomId != 0) {
            setRoomById(nextRoomId, player);
            currentRoom.setNextRoomID(0);
        }
    }

    public void setRoomById(int roomId, Player player) {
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
            case 5:
                currentRoom = finalRoom;
                player.setPosition(currentRoom.getStartPosition());
            default:
                System.out.println("Unknown nextRoom id: " + roomId);
        }
    }

    public void draw(Graphics2D g2) {
        currentRoom.draw(g2);
    }
}
