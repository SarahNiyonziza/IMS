//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
        public static void main(String[] args) {
            InventoryManagementSystem ims = new InventoryManagementSystem();


            ims.addItem(new Item(1, "Dresses", 1200.50, "Dresses"));
            ims.addItem(new Item(2, "Phone", 800.00, "Electronics"));
            ims.addItem(new Item(3, "Shoes", 120.75, "Fashion"));
            ims.addItem(new Item(4, "Watch", 250.00, "Accessories"));


            System.out.println("All Items:");
            ims.printAllItems();


            ims.findMostExpensiveItem();

            // Remove an item
            ims.removeItemById(2);

            // Print all again
            System.out.println("\nAfter Removal:");
            ims.printAllItems();
        }
    }