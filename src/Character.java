import java.awt.image.BufferedImage;

public class Character {
    public int x, y;
    public int speed;

    BufferedImage north, northeast, east, southeast, south, southwest, west, northwest;

    Character(int x, int y, int speed) {
        this.x = x;
        this.y = y;
        this.speed = speed;
    }
}
