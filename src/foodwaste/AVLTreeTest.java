
package foodwaste;

import java.time.LocalDate;

public class AVLTreeTest {

    public static void main(String[] args) {

        AVLTree tree = new AVLTree();

        FoodItem milk = new FoodItem(
            1, "Milk", "Dairy", 5,
            LocalDate.of(2026, 10, 22));

        FoodItem bread = new FoodItem(
            2, "Bread", "Bakery", 10,
            LocalDate.of(2026, 10, 21));

        FoodItem cheese = new FoodItem(
            3, "Cheese", "Dairy", 3,
            LocalDate.of(2026, 10, 25));

        // Test insertion
        tree.insert(milk);
        tree.insert(bread);
        tree.insert(cheese);

        System.out.println("All food items by expiration date:");
        tree.displayInOrder();

        // Test search
        System.out.println("\nSearching for Milk:");
        System.out.println(
            tree.search(LocalDate.of(2026, 10, 22), 1));

        // Test earliest expiration
        System.out.println("\nEarliest expiring item:");
        System.out.println(tree.getEarliestExpiringItem());

        // Test deletion
        tree.delete(LocalDate.of(2026, 10, 21), 2);

        System.out.println("\nAfter deleting Bread:");
        tree.displayInOrder();
    }
}


