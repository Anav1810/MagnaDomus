package Main;

import java.awt.event.KeyEvent;
import java.util.HashMap;

public class Settings {
    private static boolean showHitBoxes;
    private static int volume;
    private static int speed;

    private static final HashMap<String, String> keybinds = new HashMap<>();

    static {
        showHitBoxes = false;
        volume = 100;
        speed = 4;

        keybinds.put("moveUp", "W");
        keybinds.put("moveDown", "S");
        keybinds.put("moveLeft", "A");
        keybinds.put("moveRight", "D");

        keybinds.put("pickup", "E");
        keybinds.put("drop", "R");
        keybinds.put("interact", "space");
    }

    public static boolean getShowHitBoxes() {
        return showHitBoxes;
    }

    public static int getVolume() {
        return volume;
    }

    public static int getSpeed() {
        return speed;
    }

    public static String getKeybind(String action) {
        return keybinds.get(action);
    }

    public static void setShowHitBoxes(boolean value) {
        showHitBoxes = value;
    }

    public static void setVolume(int value) {
        volume = value;
    }

    public static void setSpeed(int value) {
        speed = value;
    }

    public static void setKeybind(String action, String key) {
        keybinds.put(action, key);
    }

    public static int getKeyCode(String action) {
        if(action.equals("W")) return KeyEvent.VK_W;
        if(action.equals("S")) return KeyEvent.VK_S;
        if(action.equals("A")) return KeyEvent.VK_A;
        if(action.equals("D")) return KeyEvent.VK_D;

        if(action.equals("E")) return KeyEvent.VK_E;
        if(action.equals("R")) return KeyEvent.VK_R;
        if(action.equals("X")) return KeyEvent.VK_X;
        if(action.equals("C")) return KeyEvent.VK_C;
        if(action.equals("Q")) return KeyEvent.VK_Q;
        if(action.equals("F")) return KeyEvent.VK_F;

        if(action.equals("Arrow Up")) return KeyEvent.VK_UP;
        if(action.equals("Arrow Down")) return KeyEvent.VK_DOWN;
        if(action.equals("Arrow Left")) return KeyEvent.VK_LEFT;
        if(action.equals("Arrow Right")) return KeyEvent.VK_RIGHT;

        if(action.equals("Space")) return KeyEvent.VK_SPACE;
        if(action.equals("Shift")) return KeyEvent.VK_SHIFT;
        if(action.equals("Ctrl")) return KeyEvent.VK_CONTROL;
        if(action.equals("Alt")) return KeyEvent.VK_ALT;

        return KeyEvent.VK_UNDEFINED;
    }

    public static void printSettings() {
        System.out.println("=== SETTINGS ===");
        System.out.println("Show Hitboxes: " + showHitBoxes);
        System.out.println("Volume: " + volume);
        System.out.println("Speed: " + speed);

        System.out.println("--- Keybinds ---");
        for (String action : keybinds.keySet()) {
            System.out.println(action + " = " + keybinds.get(action));
        }
    }
}
