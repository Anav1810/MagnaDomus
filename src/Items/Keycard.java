package Items;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.ArrayList;

public class Keycard extends Item {
    public Keycard(int id, int x, int y, String color) {
        super("Keycard", id, x, y);

        image = new BufferedImage[1];
        String path = "/Res/rooms/Generator Room/Keycard_"+ color +".png";
        try {
            image[0] = ImageIO.read(getClass().getResource(path));
        } catch (Exception e) {
            System.out.println("Item sprite not found: " + path);
            e.printStackTrace();
        }

        collisionRectangle = new Rectangle(x, y, 48, 48);
        collisionRectangles.add(collisionRectangle);
    }
    @Override
    public void update() {

    }

    @Override
    public void draw(Graphics2D g2) {
        if(isVisible){
            g2.drawImage(image[0], x, y, 48, 48, null);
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

    @Override
    public BufferedImage getPNG() {
        return image[0];
    }

    @Override
    public ArrayList<Rectangle> getCollisionRectangles() {
        return collisionRectangles;
    }
}
