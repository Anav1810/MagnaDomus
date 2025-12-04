package Main;

import Entity.Player;
import Rooms.RoomManager;

import java.util.HashMap;
import java.io.*;

public class GameState {
    public static HashMap<String, Object> data = new HashMap<>();

    static {
        data.put("fountainDrained", false);
        data.put("generatorUnlocked", false);
        data.put("powerOn", false);
        data.put("won", false);
    }

    public static void set(String key, Object value) {
        data.put(key, value);
    }


    public static boolean getBoolean(String key) {
        return (Boolean) data.get(key);
    }

    public static void setBoolean(String key, boolean value) {
        data.put(key, value);
    }

    public static void saveGame(int playerX, int playerY, int roomId) {
        try (ObjectOutputStream out = new ObjectOutputStream(
                new FileOutputStream("savegame.dat"))) {
            out.writeObject(data);
            out.writeInt(playerX);
            out.writeInt(playerY);
            out.writeInt(roomId);
        } catch (IOException e) { e.printStackTrace(); }
    }

    @SuppressWarnings("unchecked")
    public static int[] loadGame() {
        try (ObjectInputStream in = new ObjectInputStream(
                new FileInputStream("savegame.dat"))) {
            data = (HashMap<String, Object>) in.readObject();
            int x = in.readInt();
            int y = in.readInt();
            int roomId = in.readInt();
            return new int[]{x, y, roomId};
        } catch (Exception e) { e.printStackTrace(); return null; }
    }

    // Changed Room to RoomManager
    public static void update(KeyHandler keyHandler, Player player, RoomManager roomManager) {
        if (keyHandler.save) {
            saveGame(player.x, player.y, roomManager.getCurrentRoomId());
            System.out.println("Game saved!");
            keyHandler.save = false;
        }

        if (keyHandler.load) {
            int[] saveData = loadGame();
            if (saveData != null) {
                roomManager.setRoomById(saveData[2], player);
                player.setPosition(new int[]{saveData[0], saveData[1]});
                System.out.println("Game loaded!");
            }
            keyHandler.load = false;
        }
    }
}
