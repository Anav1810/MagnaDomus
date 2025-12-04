package Main;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class KeyHandler implements KeyListener {

    public boolean up, down, left, right, interact, pick_up, drop;
    public boolean escape, one, two, three, four;
    public boolean save, load;
    public boolean hint;

    private int keyUp;
    private int keyDown;
    private int keyLeft;
    private int keyRight;
    private int keyInteract;
    private int keyPickup;
    private int keyDrop;

    public KeyHandler() {
        loadKeysFromSettings();
    }

    /** Reload keys whenever settings change */
    public void loadKeysFromSettings() {
        keyUp       = Settings.getKeyCode(Settings.getKeybind("moveUp"));
        keyDown     = Settings.getKeyCode(Settings.getKeybind("moveDown"));
        keyLeft     = Settings.getKeyCode(Settings.getKeybind("moveLeft"));
        keyRight    = Settings.getKeyCode(Settings.getKeybind("moveRight"));

        keyInteract = Settings.getKeyCode(Settings.getKeybind("interact"));
        keyPickup   = Settings.getKeyCode(Settings.getKeybind("pickup"));
        keyDrop     = Settings.getKeyCode(Settings.getKeybind("drop"));
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int code = e.getKeyCode();

        if (code == keyUp)    up = true;
        if (code == keyDown)  down = true;
        if (code == keyLeft)  left = true;
        if (code == keyRight) right = true;

        if (code == keyInteract) interact = true;
        if (code == keyPickup)   pick_up = true;
        if (code == keyDrop)     drop = true;

        if (code == KeyEvent.VK_ESCAPE) escape = true;
        if (code == KeyEvent.VK_1) one = true;
        if (code == KeyEvent.VK_2) two = true;
        if (code == KeyEvent.VK_3) three = true;
        if (code == KeyEvent.VK_4) four = true;

        if (code == KeyEvent.VK_F5) save = true;
        if (code == KeyEvent.VK_F9) load = true;
        if (code == KeyEvent.VK_P) hint = true;
    }

    @Override
    public void keyReleased(KeyEvent e) {
        int code = e.getKeyCode();

        if (code == keyUp)    up = false;
        if (code == keyDown)  down = false;
        if (code == keyLeft)  left = false;
        if (code == keyRight) right = false;

        if (code == keyInteract) interact = false;
        if (code == keyPickup)   pick_up = false;
        if (code == keyDrop)     drop = false;

        if (code == KeyEvent.VK_ESCAPE) escape = false;
        if (code == KeyEvent.VK_1) one = false;
        if (code == KeyEvent.VK_2) two = false;
        if (code == KeyEvent.VK_3) three = false;
        if (code == KeyEvent.VK_4) four = false;

        if (code == KeyEvent.VK_F5) save = false;
        if (code == KeyEvent.VK_F9) load = false;

        if (code == KeyEvent.VK_P) hint = false;
    }

    @Override
    public void keyTyped(KeyEvent e) {}
}
