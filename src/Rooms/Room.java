package Rooms;

import Items.Inventory;
import Items.ToolBar;
import Main.KeyHandler;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.*;

public abstract class Room {
    protected ToolBar toolbar = ToolBar.getInstance();
    protected String id;
    protected BufferedImage image;
    protected Inventory items;

    public abstract void update();
    public abstract void draw(Graphics2D g2);

    public String getId() {
        return id;
    }
}