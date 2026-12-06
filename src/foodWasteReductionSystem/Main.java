
package foodWasteReductionSystem;

public class Main {

    public static void main(String[] args) {

        FoodInventorySystem inventory = new FoodInventorySystem();

        System.out.println("===== FOOD WASTE REDUCTION SYSTEM =====");

        // Add food items to all three data structures
        System.out.println("\n1. ADDING FOOD ITEMS");

        inventory.addFood(new FoodItem(1, "Milk", "Dairy", 5,
                "2026-10-22", false));

        inventory.addFood(new FoodItem(2, "Apple", "Fruit", 10,
                "2026-11-15", false));

        inventory.addFood(new FoodItem(3, "Cheese", "Dairy", 2,
                "2026-10-18", false));

        inventory.addFood(new FoodItem(4, "Bread", "Bakery", 4,
                "2026-10-20", false));

        inventory.addFood(new FoodItem(5, "Yogurt", "Dairy", 6,
                "2026-10-19", false));

        inventory.addFood(new FoodItem(6, "Chicken", "Meat", 8,
                "2026-10-17", false));

        inventory.addFood(new FoodItem(7, "Lettuce", "Vegetable", 3,
                "2026-10-21", false));

        System.out.println("Food items added successfully.");
        System.out.println("Inventory size: " + inventory.getSize());

        // Test Hash Table
        System.out.println("\n2. HASH TABLE SEARCH");

        FoodItem found = inventory.searchFood(1);

        System.out.println("Searching for food ID 1:");

        if (found != null) {
            System.out.println("Found: " + found);
        } else {
            System.out.println("Food item not found.");
        }

        System.out.println("Searching for missing food ID 99:");
        System.out.println(inventory.searchFood(99));

        // Test AVL Tree
        System.out.println("\n3. AVL TREE - FOOD BY EXPIRATION DATE");

        inventory.displayFoodByExpiration();

        System.out.println("\nEarliest item from AVL Tree:");
        System.out.println(inventory.getEarliestFromAVL());

        // Test Min Heap / Priority Queue
        System.out.println("\n4. MIN HEAP - NEXT FOOD TO USE");

        System.out.println("Next food to use:");
        System.out.println(inventory.getNextFood());

        // Remove earliest food from all three structures
        System.out.println("\n5. REMOVING EARLIEST FOOD");

        FoodItem removed = inventory.removeNextFood();

        System.out.println("Removed food:");
        System.out.println(removed);

        // Verify removal from all three structures
        System.out.println("\n6. VERIFYING REMOVAL");

        if (removed != null) {
            System.out.println("Hash Table search after removal:");
            System.out.println(inventory.searchFood(removed.getFoodId()));
        }

        System.out.println("\nAVL Tree after removal:");
        inventory.displayFoodByExpiration();

        System.out.println("\nNext food after removal:");
        System.out.println(inventory.getNextFood());

        System.out.println("\nRemaining inventory size:");
        System.out.println(inventory.getSize());

        System.out.println("\nAll structures empty? "
                + inventory.allStructuresEmpty());

        System.out.println("\n===== TEST COMPLETE =====");
    }
}
