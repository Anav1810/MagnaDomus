package Entity;

import java.awt.image.BufferedImage;

public class Character {
    public int x, y;
    public int speed;

    BufferedImage[][] sprites;

    Character(int x, int y, int speed) {
        this.x = x;
        this.y = y;
        this.speed = speed;
    }
}
