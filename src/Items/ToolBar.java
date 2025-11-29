package Items;

import Main.Main;

import java.awt.*;

public class ToolBar {
    static int size = 3;
    static int items = 0;
    static Inventory inventory = new Inventory(10);
    static Color color;
    static int x;
    static int y = 650;

    private static ToolBar toolBar;

    private ToolBar() {

    }

    public static ToolBar getInstance(int new_size, Color new_color){
        size = new_size;
        color = new_color;
        calculate_x();

        if(toolBar == null){
            toolBar = new ToolBar();
        }
        return toolBar;
    }

    public static ToolBar getInstance(){
        return toolBar;
    }

    static int add(Item item){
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

    static public void changeSize(int new_size) {
        size = new_size;
        calculate_x();
    }

    static public void changeColor(Color new_color) {
        color = new_color;
    }

    static public void draw(Graphics2D g2){
        g2.setColor(color);
        for(int i = 0; i < size; i++){
            g2.drawRect(x + (i*50), y, 50, 50);
        }
        for(int j = 0; j<inventory.getItems().size(); j++){
            g2.drawImage(inventory.getItems().get(j).getPNG(), x + (j*50), y, 50, 50, null);
        }
    }
}
