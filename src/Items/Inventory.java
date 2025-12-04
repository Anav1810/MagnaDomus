package Items;

import java.util.ArrayList;

public class Inventory<T extends Item> {
    int capacity = 99; // 999 means no limit
    ArrayList<T> items;

    public Inventory(int limit) {
        this.capacity = limit;
        items = new ArrayList<>();
    }

    public Inventory() {
        items = new ArrayList<>();
    }

    public int addItem(T item) {
        if (items.size() < capacity) {
            items.add(item);
            return 0;
        }
        return -1;
    }

    public void removeItem(T item) {
        items.remove(item);
    }

    @SuppressWarnings("unchecked")
    public void replaceItem(T item1, T item2) {
        int index = items.indexOf(item1);
        if (index != -1) {
            items.set(index, item2);
        }
    }

    public ArrayList<T> getItems() {
        return items;
    }
}
