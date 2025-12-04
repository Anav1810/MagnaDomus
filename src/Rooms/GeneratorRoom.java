package Rooms;

import Collision.CollisionManager;
import Entity.Player;
import Items.Inventory;
import Items.Item;
import Items.Keycard;
import Items.ToolBar;
import Main.GameState;
import Main.KeyHandler;

import javax.imageio.ImageIO;
import java.awt.*;
import java.util.ArrayList;
import java.util.Arrays;

public class GeneratorRoom extends Room {
    private boolean puzzleSolved = GameState.getBoolean("powerOn");
    private boolean showingClue = false;

    private Rectangle[] Readers = {
            new Rectangle(225, 152, 63, 34),
            new Rectangle(359, 152, 61, 38),
            new Rectangle(491, 154, 63, 34),
            new Rectangle(627, 155, 67, 35),
            new Rectangle(761, 153, 65, 35)
    };

    private Rectangle clueBoard = new Rectangle(1152, 77, 142, 73);

    Keycard keycard_blue;
    Keycard keycard_red;
    Keycard keycard_green;
    Keycard keycard_yellow;
    Keycard keycard_black;

    private Keycard[] solution = new Keycard[5];
    private Keycard[] readers = new Keycard[5];

    public GeneratorRoom() {
        id = "GeneratorRoom";

        startPosition[0] = 244;
        startPosition[1] = 384;

        collisionRectangles.add(new Rectangle(136, 8, 727, 124));
        collisionRectangles.add(new Rectangle(865, 40, 264, 147));
        collisionRectangles.add(new Rectangle(1125, 24, 214, 110));
        collisionRectangles.add(new Rectangle(1305, 6, 28, 710));
        collisionRectangles.add(new Rectangle(323, 557, 312, 143));
        collisionRectangles.add(new Rectangle(865, 558, 297, 139));
        collisionRectangles.add(new Rectangle(132, 696, 1208, 32));
        collisionRectangles.add(new Rectangle(132, 462, 39, 262));
        collisionRectangles.add(new Rectangle(133, 2, 34, 302));

        if(!puzzleSolved) {
            System.out.println("Puzzle Solved");
            keycard_blue = new Keycard(10, 500, 500, "blue");
            keycard_blue.isVisible = true;
            keycard_red = new Keycard(11, 550, 500, "red");
            keycard_red.isVisible = true;
            keycard_green = new Keycard(12, 600, 500, "green");
            keycard_green.isVisible = true;
            keycard_yellow = new Keycard(13, 650, 500, "yellow");
            keycard_yellow.isVisible = true;
            keycard_black = new Keycard(14, 700, 500, "black");
            keycard_black.isVisible = true;
        }

        solution[0] = keycard_yellow;
        solution[1] = keycard_blue;
        solution[2] = keycard_red;
        solution[3] = keycard_green;
        solution[4] = keycard_black;


        items = new Inventory();

        items.addItem(keycard_blue);
        items.addItem(keycard_red);
        items.addItem(keycard_green);
        items.addItem(keycard_yellow);
        items.addItem(keycard_black);

        try {
            image = ImageIO.read(getClass().getResource("/Res/rooms/Generator Room/Generator_Room.png"));
        } catch (Exception e) {
            System.out.println("Room image not found");
            e.printStackTrace();
        }
    }

    @Override
    public void removeItem(Item item) {
        items.removeItem(item);
    }

    @Override
    public void addItem(Item item) {
        items.addItem(item);
    }

    @Override
    public void update(Player player, KeyHandler keyHandler) {
        handleInteraction(player, keyHandler);
        for (Item item : items.getItems()) {
            item.update();
        }
    }

    @Override
    public void draw(Graphics2D g2) {
        g2.drawImage(image, 0, 0, 1475, 730, null);

        g2.setColor(new Color(139, 90, 43));
        g2.fillRect(clueBoard.x, clueBoard.y, clueBoard.width, clueBoard.height);
        g2.setColor(Color.WHITE);
        g2.setFont(new Font("Arial", Font.PLAIN, 12));
        g2.drawString("CLUE BOARD", clueBoard.x + 30, clueBoard.y + 25);
        g2.drawString("Press INTERACT to read", clueBoard.x + 5, clueBoard.y + 60);

        if (showingClue) {
            drawCluePopup(g2);
        }

        if (puzzleSolved) {
            g2.setColor(Color.GREEN);
            g2.setFont(new Font("Arial", Font.BOLD, 24));
            g2.drawString("GENERATOR ACTIVATED - POWER RESTORED", 400, 650);
        }

        Hitbox(g2);

        for (Item item : items.getItems()) {
            item.draw(g2);
        }
    }

    private void drawCluePopup(Graphics2D g2) {
        g2.setColor(new Color(0, 0, 0, 180));
        g2.fillRect(200, 150, 600, 400);

        g2.setColor(Color.WHITE);
        g2.drawRect(200, 150, 600, 400);

        g2.setFont(new Font("Arial", Font.BOLD, 24));
        g2.drawString("ID CARD SEQUENCE CLUES", 320, 200);

        g2.setFont(new Font("Arial", Font.PLAIN, 18));
        g2.setColor(Color.CYAN);
        g2.drawString("1. Yellow is at one of the ends.", 250, 260);
        g2.drawString("2. Blue is not in the first slot.", 250, 300);
        g2.drawString("3. Red is always next to Blue.", 250, 340);
        g2.drawString("4. Green is between Red and Black.", 250, 380);
        g2.drawString("5. Black is in the last position.", 250, 420);

        g2.setColor(Color.GRAY);
        g2.setFont(new Font("Arial", Font.ITALIC, 14));
        g2.drawString("Press INTERACT to close", 430, 520);
    }

    public void handleInteraction(Player player, KeyHandler keyHandler) {

        if (CollisionManager.checkPlayerCollisionWithRect(player,
                new ArrayList<>(Arrays.asList(clueBoard))) && keyHandler.interact) {
            showingClue = true;
            keyHandler.interact = false;
            return;
        }

        if (showingClue && keyHandler.interact) {
            showingClue = false;
            keyHandler.interact = false;
            return;
        }

        for (int i = 0; i<5; i++) {
            Rectangle reader = Readers[i];
            if (CollisionManager.checkPlayerCollisionWithRect(player,
                    new ArrayList<>(Arrays.asList(reader))) && keyHandler.interact) {
                if(ToolBar.getSelectedItem().name.equals("Keycard")){
                    Keycard keycard = (Keycard) ToolBar.getSelectedItem();
                    ToolBar.removeItem(keycard);

                    readers[i] = keycard;
                }
            }
        }
        boolean checkFull = true;

        for(int i = 0; i<5; i++){
            if(readers[i] == null){
                checkFull = false;
            }
        }

        if(checkFull && !puzzleSolved){
            if(Arrays.equals(readers, solution)){
                GameState.set("powerOn", true);
                puzzleSolved = true;
                System.out.println("DONE!!");
            }
            else{
                for(int i = 0; i<5; i++){
                    Item item = readers[i];
                    System.out.println(item.id);
                    items.addItem(item);
                    item.isVisible = true;
                    readers[i] = null;
                }
            }
        }
    }


        // Exit door (left side to room 2)
//        if (CollisionManager.checkPlayerCollisionWithRect(player,
//                new ArrayList<>(Arrays.asList(leftDoor)))) {
//            nextRoom = 2;
//        }


//    private void checkSolution() {
//        // Solution: YELLOW(5), BLUE(2), RED(1), GREEN(3), WHITE(4)
//        boolean correct = true;
//        for (int i = 0; i < 5; i++) {
//            if (cardSlots[i] != solution[i]) {
//                correct = false;
//                break;
//            }
//        }
//
//        if (correct) {
//            puzzleSolved = true;
//            GameState.set("powerRestored", true);
//            System.out.println("Generator activated! Power restored to the mansion.");
//        } else {
//            System.out.println("Incorrect sequence. The machine buzzes angrily.");
//        }
//    }

    @Override
    public ArrayList<Rectangle> getCollisionRectangles() {
        return collisionRectangles;
    }
}
