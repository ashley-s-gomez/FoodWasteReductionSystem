
package foodWasteReductionSystem;

public class FoodInventorySystem {

    private FoodPriorityManager manager;
    private FoodHashTable hashTable;
    private AVLTree avlTree;

    public FoodInventorySystem() {
        manager = new FoodPriorityManager();
        hashTable = new FoodHashTable();
        avlTree = new AVLTree();
    }

    // Add the same food item to all three data structures
    public void addFood(FoodItem food) {

        if (food == null || food.getExpirationDate() == null) {
            throw new IllegalArgumentException(
                "Food item and expiration date cannot be null.");
        }

        if (hashTable.search(food.getFoodId()) != null) {
            throw new IllegalArgumentException(
                "A food item with this ID already exists.");
        }

        hashTable.insert(food);
        avlTree.insert(food);
        manager.addFood(food);
    }

    // Search for food by ID using the Hash Table
    public FoodItem searchFood(int foodId) {
        return hashTable.search(foodId);
    }

    // Display food in expiration-date order using the AVL Tree
    public void displayFoodByExpiration() {
        avlTree.displayInOrder();
    }

    // Find the earliest food using the Min Heap
    public FoodItem getNextFood() {
        return manager.getNextFood();
    }

    // Find the earliest food using the AVL Tree
    public FoodItem getEarliestFromAVL() {
        return avlTree.getEarliestExpiringItem();
    }

    // Remove the earliest food from all three structures
    public FoodItem removeNextFood() {

        FoodItem removed = manager.removeNextFood();

        if (removed != null) {
            hashTable.delete(removed.getFoodId());

            avlTree.delete(
                removed.getExpirationDate(),
                removed.getFoodId()
            );
        }

        return removed;
    }

    public int getSize() {
        return manager.getSize();
    }

    public boolean isEmpty() {
        return manager.isEmpty();
    }

    public void displayQueue() {
        manager.displayQueue();
    }

    // Check whether all three structures are empty
    public boolean allStructuresEmpty() {
        return hashTable.isEmpty() && avlTree.isEmpty()
                && manager.isEmpty();
    }
}
