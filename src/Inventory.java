
import java.util.ArrayList;

class InventoryManagementSystem {
    private ArrayList<Item> items;

    public InventoryManagementSystem() {
        items = new ArrayList<>();
    }


    public void addItem(Item item) {
        items.add(item);
    }

    // Print all items
    public void printAllItems() {
        if (items.isEmpty()) {
            System.out.println("No items in inventory.");
        } else {
            for (Item item : items) {
                System.out.println(item);
            }
        }
    }


    public void findMostExpensiveItem() {
        if (items.isEmpty()) {
            System.out.println("Inventory is empty.");
            return;
        }

        Item expensive = items.get(0);
        for (Item item : items) {
            if (item.price > expensive.price) {
                expensive = item;
            }
        }
        System.out.println("Most Expensive Item: " + expensive);
    }

    // Remove item by id
    public void removeItemById(int id) {
        boolean removed = items.removeIf(item -> item.id == id);
        if (removed) {
            System.out.println("Item with ID " + id + " removed.");
        } else {
            System.out.println("Item with ID " + id + " not found.");
        }
    }
}
