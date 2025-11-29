package Entity;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;

import Items.Inventory;
import Main.KeyHandler;
import Main.GameArea;

public class Player extends Character {
    GameArea gameArea;
    KeyHandler keyHandler;
    Inventory inventory;

    int direction = 4; // 0 - north, 1 - north-east, 2 - east, 3 - south-east, 4 - south, 5 - south-west, 6 - west, 7 - north-west
    int framesPerFolder = 6;
    int frame = 0;
    int frame_delay = 4;

    public Player(int x, int y, int speed, GameArea gameArea, KeyHandler keyHandler) {
        super(x, y, speed);
        this.gameArea = gameArea;
        this.keyHandler = keyHandler;

        inventory = new Inventory(3);

        sprites = new BufferedImage[8][6];
        String[] directions = {"north", "north-east", "east", "south-east", "south", "south-west", "west", "north-west"};

        for(int i = 0; i < directions.length; i++){
            for(int j = 0; j<framesPerFolder; j++){
                String path = "/Res/"+directions[i]+"/"+directions[i]+"_"+(j+1)+".png";
                try{
                sprites[i][j] = (ImageIO.read(getClass().getResource(path)));
                }
                catch(Exception e){
                    System.out.println("Error loading spite");
                    e.printStackTrace();
                }
            }
        }


    }


    public void update() {
        if (keyHandler.up && keyHandler.left) {
            y -= speed;
            x -= speed;
            if (direction != 7) {
                frame = 0;
                frame_delay = 8;
            } else {
                if (frame_delay == 0) {
                    if (frame == framesPerFolder-1)
                        frame = -1;
                    frame++;
                    frame_delay = 8;
                } else {
                    frame_delay--;
                }
            }
            direction = 7;

        } else if (keyHandler.up && keyHandler.right) {
            y -= speed;
            x += speed;
            if (direction != 1) {
                frame = 0;
                frame_delay = 8;
            } else {
                if (frame_delay == 0) {
                    if (frame == framesPerFolder-1)
                        frame = -1;
                    frame++;
                    frame_delay = 8;
                } else {
                    frame_delay--;
                }
            }
            direction = 1;

        } else if (keyHandler.down && keyHandler.left) {
            y += speed;
            x -= speed;
            if (direction != framesPerFolder-1) {
                frame = 0;
                frame_delay = 8;
            } else {
                if (frame_delay == 0) {
                    if (frame == framesPerFolder-1)
                        frame = -1;
                    frame++;
                    frame_delay = 8;
                } else {
                    frame_delay--;
                }
            }
            direction = 5;

        } else if (keyHandler.down && keyHandler.right) {
            y += speed;
            x += speed;
            if (direction != 3) {
                frame = 0;
                frame_delay = 8;
            } else {
                if (frame_delay == 0) {
                    if (frame == framesPerFolder-1)
                        frame = -1;
                    frame++;
                    frame_delay = 8;
                } else {
                    frame_delay--;
                }
            }
            direction = 3;

        } else if (keyHandler.up) {
            y -= speed;
            if (direction != 0) {
                frame = 0;
                frame_delay = 8;
            } else {
                if (frame_delay == 0) {
                    if (frame == framesPerFolder-1)
                        frame = -1;
                    frame++;
                    frame_delay = 8;
                } else {
                    frame_delay--;
                }
            }
            direction = 0;

        } else if (keyHandler.down) {
            y += speed;
            if (direction != 4) {
                frame = 0;
                frame_delay = 8;
            } else {
                if (frame_delay == 0) {
                    if (frame == framesPerFolder-1)
                        frame = -1;
                    frame++;
                    frame_delay = 8;
                } else {
                    frame_delay--;
                }
            }
            direction = 4;

        } else if (keyHandler.left) {
            x -= speed;
            if (direction != 6) {
                frame = 0;
                frame_delay = 8;
            } else {
                if (frame_delay == 0) {
                    if (frame == framesPerFolder-1)
                        frame = -1;
                    frame++;
                    frame_delay = 8;
                } else {
                    frame_delay--;
                }
            }
            direction = 6;

        } else if (keyHandler.right) {
            x += speed;
            if (direction != 2) {
                frame = 0;
                frame_delay = 8;
            } else {
                if (frame_delay == 0) {
                    if (frame == framesPerFolder-1)
                        frame = -1;
                    frame++;
                    frame_delay = 8;
                } else {
                    frame_delay--;
                }
            }
            direction = 2;
        }
    }


    public void draw(Graphics2D g2){
        g2.drawImage(sprites[direction][frame], x, y, gameArea.finalSize, gameArea.finalSize, null);
        g2.setColor(Color.white);
        g2.drawRect(600, 650, 50, 50);
    }
}
