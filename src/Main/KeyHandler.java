package Main;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class KeyHandler implements KeyListener {

    public boolean up, down, left, right, interact, pick_up, escape, one, two, three, four, drop;

    @Override
    public void keyPressed(KeyEvent e) {
        int code = e.getKeyCode();

        if (code == KeyEvent.VK_W) up = true;
        if (code == KeyEvent.VK_S) down = true;
        if (code == KeyEvent.VK_A) left = true;
        if (code == KeyEvent.VK_D) right = true;
        if (code == KeyEvent.VK_SPACE) interact = true;
        if (code == KeyEvent.VK_E) pick_up = true;
        if (code == KeyEvent.VK_ESCAPE) escape = true;
        if (code == KeyEvent.VK_1) one = true;
        if (code == KeyEvent.VK_2) two = true;
        if (code == KeyEvent.VK_3) three = true;
        if (code == KeyEvent.VK_4) four = true;
        if (code == KeyEvent.VK_R) drop = true;
    }

    @Override
    public void keyReleased(KeyEvent e) {
        int code = e.getKeyCode();

        if (code == KeyEvent.VK_W) up = false;
        if (code == KeyEvent.VK_S) down = false;
        if (code == KeyEvent.VK_A) left = false;
        if (code == KeyEvent.VK_D) right = false;
        if (code == KeyEvent.VK_SPACE) interact = false;
        if (code == KeyEvent.VK_E) pick_up = false;
        if (code == KeyEvent.VK_ESCAPE) escape = false;
        if (code == KeyEvent.VK_1) one = false;
        if (code == KeyEvent.VK_2) two = false;
        if (code == KeyEvent.VK_3) three = false;
        if (code == KeyEvent.VK_4) four = false;
        if (code == KeyEvent.VK_R) drop = false;
    }

    @Override
    public void keyTyped(KeyEvent e) {}
}