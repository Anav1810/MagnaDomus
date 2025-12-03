package Items;

import java.util.ArrayList;
public class Inventory {
    int capacity = 99; // 999 means no limit
    ArrayList<Item> items;
    public Inventory(int limit) {
        this.capacity = limit;
        items = new ArrayList<>();
    }

    public Inventory() {
        items = new ArrayList<>();
    }

    public int addItem(Item item) {
        if(items.size() < capacity) {
            items.add(item);
            return 0;
        }
        else{
            return -1;
        }
    }

    public void removeItem(Item item) {
        items.remove(item);
    }

    public void replaceItem(Item item1, Item item2) {
        items.set(items.indexOf(item1), item2);
    }

    public ArrayList<Item> getItems() {
        return items;
    }
}
