package Rooms;

import Entity.Player;
import Items.Item;
import Main.KeyHandler;

import javax.imageio.ImageIO;
import java.awt.*;
import java.util.ArrayList;

public class FinalRoom extends Room{
    public FinalRoom() {
        id = "FinalRoom";
        hint = "You are done! Thank you for playing";
        startPosition[0] = 1300;
        startPosition[1] = 350;

        try {
            image = ImageIO.read(getClass().getResource("/Res/rooms/FinalRoom/Final Room.png"));
        } catch (Exception e) {
            System.out.println("Room image not found");
            e.printStackTrace();
        }
    }
    @Override
    public void update(Player player, KeyHandler keyHandler) {

    }

    @Override
    public void draw(Graphics2D g2) {
        g2.drawImage(image, 0, 0, 1475, 730, null);
    }

    @Override
    public void addItem(Item item) {

    }

    @Override
    public void removeItem(Item item) {

    }

    @Override
    public ArrayList<Rectangle> getCollisionRectangles() {
        return null;
    }
}
