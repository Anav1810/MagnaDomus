package Items;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.ArrayList;

public class Key extends Item {
    int frameCount = 12;
    int frame = 0;
    int frameDelay = 10;
    int delayCounter = 0;

    ArrayList<Rectangle> collisionRectangles = new ArrayList<>();

    public Key(String name, int id, int x, int y, String color) {
        super(name, id, x, y);

        image = new BufferedImage[frameCount];
        for (int i = 0; i < frameCount; i++) {
            String path = "/Res/key-"+ color +"/key_" + (i+1) + ".png";
            try {
                image[i] = ImageIO.read(getClass().getResource(path));
            } catch (Exception e) {
                System.out.println("Item sprite not found: " + path);
                e.printStackTrace();
            }
        }
        collisionRectangle = new Rectangle(x+50, y+40, 30, 55);
        collisionRectangles.add(collisionRectangle);
    }

    //AI GENERATE FUNCTION
    public void update() {
        delayCounter++;

        if (delayCounter >= frameDelay) {
            frame = (frame + 1) % frameCount;   // best way to loop frames
            delayCounter = 0;
        }
    }

    public void draw(Graphics2D g2) {
        if(isVisible){
            g2.drawImage(image[frame], x, y, 128, 128, null);
        }
    }

    @Override
    public void changePosition(int x, int y) {
        for(Rectangle rect  : collisionRectangles){
            rect.x = rect.x + (x-this.x);
            rect.y = rect.y + (y-this.y);
        }
        this.x = x;
        this.y = y;

    }

    public BufferedImage getPNG() {
        return image[0];
    }

    @Override
    public ArrayList<Rectangle> GetCollisionRectangle() {
        return collisionRectangles;
    }
}
