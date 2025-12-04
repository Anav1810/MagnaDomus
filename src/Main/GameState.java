package Main;

import java.util.HashMap;

public class GameState {
    public static HashMap<String, Object> data = new HashMap<>();

    // Common game flags
    static {
        data.put("fountainDrained", true);
        data.put("generatorUnlocked", true);
        data.put("powerOn", false);
        data.put("won", false);
    }

    public static void set(String key, Object value) {
        data.put(key, value);
    }

    public static Object get(String key) {
        return data.get(key);
    }

    public static boolean getBoolean(String key) {
        return (Boolean) data.get(key);
    }

    public static void setBoolean(String key, boolean value) {
        data.put(key, value);
    }
}
