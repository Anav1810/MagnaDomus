package Items;

import Main.Main;
import Main.KeyHandler;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;

public class ToolBar {
    static int size = 3;
    static int items = 0;
    static Inventory inventory = new Inventory(10);
    static Color color;
    static int x;
    static int y = 650;
    static int selected = 0;

    BufferedImage Selected;
    BufferedImage Non_Selected;

    private static ToolBar toolBar;
    static KeyHandler keyHandler;

    private ToolBar() {
        try {
            Selected = ImageIO.read(getClass().getResource("/Res/Hotbar/Selected.png"));
        } catch (Exception e) {
            e.printStackTrace();
        }

        try {
            Non_Selected = ImageIO.read(getClass().getResource("/Res/Hotbar/Non_Selected.png"));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static ToolBar getInstance(int size, KeyHandler keyHandler) {
        ToolBar.size = size;
        calculate_x();

        ToolBar.keyHandler = keyHandler;

        if(toolBar == null){
            toolBar = new ToolBar();
        }
        return toolBar;
    }

    public static ToolBar getInstance(){
        return toolBar;
    }

    public static int add(Item item){
        if(items == size){
            return -1;
        }
        inventory.addItem(item);
        items++;
        return 0;
    }

    //AI GENERATED function
    static public void calculate_x(){
        int windowWidth = Main.gui.width;
        int totalWidth = size * 50;
        x = (windowWidth - totalWidth) / 2;
    }

    public void changeSize(int size) {
        ToolBar.size = size;
        calculate_x();
    }

    public Item getSelectedItem(){
        try {
            return inventory.getItems().get(selected);
        }
        catch (IndexOutOfBoundsException e){
            return null;
        }
    }

    public void removeItem(Item item){
        inventory.removeItem(item);
        items--;
    }

    public void update(){
        if(keyHandler.one && size>0){
            selected = 0;
        }
        else if (keyHandler.two  && size>1) {
            selected = 1;
        }
        else if (keyHandler.three  && size>2) {
            selected = 2;
        }
        else if (keyHandler.four && size>3) {
            selected = 3;
        }
    }

     public void draw(Graphics2D g2){
        g2.setColor(color);
        for(int i = 0; i < size; i++){
            g2.drawImage(Non_Selected,x + (i*50), y, 50, 50, null);
            if(i==selected){
                g2.drawImage(Selected,x + (i*50), y, 50, 50, null);
            }
        }
        for(int j = 0; j<inventory.getItems().size(); j++){
            g2.drawImage(inventory.getItems().get(j).getPNG(), x + (j*50), y, 50, 50, null);
        }
    }
}
