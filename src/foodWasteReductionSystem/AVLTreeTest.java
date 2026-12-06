
package foodWasteReductionSystem;

public class AVLTreeTest {

    public static void main(String[] args) {

        AVLTree tree = new AVLTree();

        FoodItem milk = new FoodItem(
                1, "Milk", "Dairy", 5, "2026-10-22", false);

        FoodItem bread = new FoodItem(
                2, "Bread", "Bakery", 10, "2026-10-21", false);

        FoodItem cheese = new FoodItem(
                3, "Cheese", "Dairy", 3, "2026-10-25", false);

        FoodItem eggs = new FoodItem(
                4, "Eggs", "Dairy", 12, "2026-10-20", false);

        // Test empty tree
        System.out.println("Is tree empty? " + tree.isEmpty());

        // Test insertion
        tree.insert(milk);
        tree.insert(bread);
        tree.insert(cheese);
        tree.insert(eggs);

        System.out.println("\nAll food items by expiration date:");
        tree.displayInOrder();

        // Test search
        System.out.println("\nSearching for Milk:");
        System.out.println(tree.search("2026-10-22", 1));

        // Test unsuccessful search
        System.out.println("\nSearching for missing item:");
        System.out.println(tree.search("2026-10-30", 99));

        // Test earliest expiration
        System.out.println("\nEarliest expiring item:");
        System.out.println(tree.getEarliestExpiringItem());

        // Test deletion
        tree.delete("2026-10-21", 2);

        System.out.println("\nAfter deleting Bread:");
        tree.displayInOrder();

        // Delete remaining items
        tree.delete("2026-10-22", 1);
        tree.delete("2026-10-25", 3);
        tree.delete("2026-10-20", 4);

        System.out.println("\nIs tree empty after deleting all items? "
                + tree.isEmpty());

        System.out.println("\nEarliest item in empty tree:");
        System.out.println(tree.getEarliestExpiringItem());
    }
}
