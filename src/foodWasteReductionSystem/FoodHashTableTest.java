package foodWasteReductionSystem;

public class FoodHashTableTest {

    public static void main(String[] args) {
        FoodHashTable table = new FoodHashTable();

        FoodItem apples = new FoodItem(
                1, "Apples", "Fruit", 5, "2026-12-10", false);
        FoodItem milk = new FoodItem(
                11, "Milk", "Dairy", 2, "2026-12-08", false);

        // Test empty table
        System.out.println("Is table empty? " + table.isEmpty());

        // Test insertion, including two IDs that collide
        table.insert(apples);
        table.insert(milk);
        System.out.println("\nTable size after insertion: " + table.getSize());

        // Test search
        System.out.println("\nSearching for Apples:");
        System.out.println(table.search(1));
        System.out.println("\nSearching for Milk (same bucket as Apples):");
        System.out.println(table.search(11));

        // Test unsuccessful search
        System.out.println("\nSearching for missing item:");
        System.out.println(table.search(99));

        // Test update
        FoodItem updatedMilk = new FoodItem(
                11, "Milk", "Dairy", 4, "2026-12-09", false);
        table.update(11, updatedMilk);
        System.out.println("\nMilk after update:");
        System.out.println(table.search(11));

        // Test deletion of one item in a collision
        table.delete(1);
        System.out.println("\nAfter deleting Apples, Milk is still in the table:");
        System.out.println(table.search(11));
        System.out.println("\nTable size after deletion: " + table.getSize());

        table.delete(11);
        System.out.println("\nIs table empty after deleting all items? "
                + table.isEmpty());
    }
}
