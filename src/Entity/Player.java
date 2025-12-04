package Entity;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.ArrayList;

import Collision.Collidable;
import Collision.CollisionManager;
import Items.Item;
import Items.ToolBar;
import Main.KeyHandler;
import Main.GameArea;
import Main.Settings;
import Rooms.RoomManager;

public class Player extends Character implements Collidable {
    GameArea gameArea;
    KeyHandler keyHandler;
    ToolBar toolBar;
    CollisionManager collisionManager;
    RoomManager roomManager;

    int direction = 4; // 0 - north, 1 - north-east, 2 - east, 3 - south-east, 4 - south, 5 - south-west, 6 - west, 7 - north-west
    int framesPerFolder = 6;
    int frame = 0;
    int frame_delay = 4;
    int barSize = 3;
    boolean has_let_E_go = true;
    ArrayList<Rectangle> collisionRectangles;

    public Player(int x, int y, Rectangle rect, int speed, GameArea gameArea, KeyHandler keyHandler, CollisionManager collisionManager,  RoomManager roomManager) {
        super(x, y, speed);
        this.gameArea = gameArea;
        this.keyHandler = keyHandler;
        this.collisionManager = collisionManager;
        this.roomManager = roomManager;

        collisionRectangles = new ArrayList<>();
        collisionRectangles.add(rect);

        toolBar = ToolBar.getInstance(barSize, keyHandler);

        sprites = new BufferedImage[8][6];
        String[] directions = {"north", "north-east", "east", "south-east", "south", "south-west", "west", "north-west"};

        for(int i = 0; i < directions.length; i++){
            for(int j = 0; j<framesPerFolder; j++){
                String path = "/Res/"+directions[i]+"/"+directions[i]+"_"+(j+1)+".png";
                try{
                sprites[i][j] = (ImageIO.read(getClass().getResource(path)));
                }
                catch(Exception e){
                    System.out.println("Error loading sprite");
                    e.printStackTrace();
                }
            }
        }

    }


    public void update() {
        toolBar.update();

        int dx = 0;
        int dy = 0;

        if(keyHandler.pick_up && has_let_E_go){
            if(!collisionManager.checkPlayerCollisionWithItems(this, roomManager.getRoom()).isEmpty()) {
                Item item = collisionManager.checkPlayerCollisionWithItems(this, roomManager.getRoom()).getFirst();
                if(toolBar.add(item, roomManager) != -1){
                    item.isVisible = false;
                }
            }
            has_let_E_go = false;
        }

        if(!keyHandler.pick_up) {
            has_let_E_go = true;
        }

        if(keyHandler.drop && toolBar.getSelectedItem()!=null){
            Item item = toolBar.getSelectedItem();
            item.changePosition(x, y);
            item.isVisible = true;
            toolBar.removeItem(item, roomManager);
        }


        if (keyHandler.up && keyHandler.left) {
            dy -= speed;
            dx -= speed;
            if (direction != 7) {
                frame = 0;
                frame_delay = 8;
            } else {
                if (frame_delay == 0) {
                    if (frame == framesPerFolder - 1)
                        frame = -1;
                    frame++;
                    frame_delay = 8;
                } else frame_delay--;
            }
            direction = 7;

        } else if (keyHandler.up && keyHandler.right) {
            dy -= speed;
            dx += speed;
            if (direction != 1) {
                frame = 0;
                frame_delay = 8;
            } else {
                if (frame_delay == 0) {
                    if (frame == framesPerFolder - 1)
                        frame = -1;
                    frame++;
                    frame_delay = 8;
                } else frame_delay--;
            }
            direction = 1;

        } else if (keyHandler.down && keyHandler.left) {
            dy += speed;
            dx -= speed;
            if (direction != framesPerFolder - 1) {
                frame = 0;
                frame_delay = 8;
            } else {
                if (frame_delay == 0) {
                    if (frame == framesPerFolder - 1)
                        frame = -1;
                    frame++;
                    frame_delay = 8;
                } else frame_delay--;
            }
            direction = 5;

        } else if (keyHandler.down && keyHandler.right) {
            dy += speed;
            dx += speed;
            if (direction != 3) {
                frame = 0;
                frame_delay = 8;
            } else {
                if (frame_delay == 0) {
                    if (frame == framesPerFolder - 1)
                        frame = -1;
                    frame++;
                    frame_delay = 8;
                } else frame_delay--;
            }
            direction = 3;

        } else if (keyHandler.up) {
            dy -= speed;
            if (direction != 0) {
                frame = 0;
                frame_delay = 8;
            } else {
                if (frame_delay == 0) {
                    if (frame == framesPerFolder - 1)
                        frame = -1;
                    frame++;
                    frame_delay = 8;
                } else frame_delay--;
            }
            direction = 0;

        } else if (keyHandler.down) {
            dy += speed;
            if (direction != 4) {
                frame = 0;
                frame_delay = 8;
            } else {
                if (frame_delay == 0) {
                    if (frame == framesPerFolder - 1)
                        frame = -1;
                    frame++;
                    frame_delay = 8;
                } else frame_delay--;
            }
            direction = 4;

        } else if (keyHandler.left) {
            dx -= speed;
            if (direction != 6) {
                frame = 0;
                frame_delay = 8;
            } else {
                if (frame_delay == 0) {
                    if (frame == framesPerFolder - 1)
                        frame = -1;
                    frame++;
                    frame_delay = 8;
                } else frame_delay--;
            }
            direction = 6;

        } else if (keyHandler.right) {
            dx += speed;
            if (direction != 2) {
                frame = 0;
                frame_delay = 8;
            } else {
                if (frame_delay == 0) {
                    if (frame == framesPerFolder - 1)
                        frame = -1;
                    frame++;
                    frame_delay = 8;
                } else frame_delay--;
            }
            direction = 2;
        }


        for (Rectangle hitbox : collisionRectangles) {
            hitbox.x += dx;
            hitbox.y += dy;
        }

        if (collisionManager.checkPlayerCollisionWithRoom(this, roomManager.getRoom())){
            for (Rectangle hitbox : collisionRectangles) {
                hitbox.x -= dx;
                hitbox.y -= dy;
            }

            return;
        }

        x += dx;
        y += dy;
    }



    public void draw(Graphics2D g2){
        g2.drawImage(sprites[direction][frame], x, y, gameArea.finalSize, gameArea.finalSize, null);
        toolBar.draw(g2);
        if(Settings.getShowHitBoxes()) {
            for(Rectangle rectangle: collisionRectangles) {
                g2.draw(rectangle);
            }
        }
    }


    @Override
    public ArrayList<Rectangle> getCollisionRectangles() {
        return collisionRectangles;
    }

    public void setPosition(int[] coords) {
        if (coords.length >= 2) {
            int newX = coords[0];
            int newY = coords[1];

            int deltaX = newX - x;
            int deltaY = newY - y;

            // Move hitboxes with same delta
            for (Rectangle hitbox : collisionRectangles) {
                hitbox.x += deltaX;
                hitbox.y += deltaY;
            }

            // Move player position
            x = newX;
            y = newY;
        }
    }

}
