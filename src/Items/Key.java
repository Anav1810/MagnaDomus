package Items;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;

public class Key extends Item {
    int frameCount = 12;
    int frame = 0;
    int frameDelay = 10;
    int delayCounter = 0;

    public Key(String name, int id, int x, int y, String colour) {
        super(name, id, x, y);

        image = new BufferedImage[frameCount];
        for (int i = 0; i < frameCount; i++) {
            String path = "/Res/key-white/key_" + (i+1) + ".png";
            try {
                image[i] = ImageIO.read(getClass().getResource(path));
            } catch (Exception e) {
                System.out.println("Item sprite not found: " + path);
                e.printStackTrace();
            }
        }
    }

    public void update() {
        delayCounter++;

        if (delayCounter >= frameDelay) {
            frame = (frame + 1) % frameCount;   // best way to loop frames
            delayCounter = 0;
        }
    }

    public void draw(Graphics2D g2) {
        g2.drawImage(image[frame], x, y, 128, 128, null);
    }
}
