package foodWasteReductionSystem;

public class FoodHashTable {

    private static final int DEFAULT_CAPACITY = 10;

    // Each node stores one item in a bucket's linked list.
    private static class Node {
        private FoodItem item;
        private Node next;

        private Node(FoodItem item, Node next) {
            this.item = item;
            this.next = next;
        }
    }

    // Buckets store items with matching hash indexes.
    private final Node[] buckets;
    private int size;

    // Create a table with the default number of buckets.
    public FoodHashTable() {
        this(DEFAULT_CAPACITY);
    }

    // Create a table with a chosen number of buckets.
    public FoodHashTable(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive.");
        }
        buckets = new Node[capacity];
    }

    // Add an item to its bucket, chaining it if the bucket already has items.
    public void insert(FoodItem item) {
        if (item == null) {
            throw new IllegalArgumentException("Food item cannot be null.");
        }

        int index = indexFor(item.getFoodId());
        for (Node current = buckets[index]; current != null; current = current.next) {
            if (current.item.getFoodId() == item.getFoodId()) {
                throw new IllegalArgumentException(
                        "A food item with this ID already exists.");
            }
        }

        buckets[index] = new Node(item, buckets[index]);
        size++;
    }

    // Find an item by its food ID.
    public FoodItem search(int foodId) {
        Node current = buckets[indexFor(foodId)];
        while (current != null) {
            if (current.item.getFoodId() == foodId) {
                return current.item;
            }
            current = current.next;
        }
        return null;
    }

    // Replace an item's details while keeping its food ID.
    public boolean update(int foodId, FoodItem updatedItem) {
        if (updatedItem == null) {
            throw new IllegalArgumentException("Food item cannot be null.");
        }
        if (updatedItem.getFoodId() != foodId) {
            throw new IllegalArgumentException(
                    "Updated food item must keep the same ID.");
        }

        Node current = buckets[indexFor(foodId)];
        while (current != null) {
            if (current.item.getFoodId() == foodId) {
                current.item = updatedItem;
                return true;
            }
            current = current.next;
        }
        return false;
    }

    // Remove an item by ID and reconnect the remaining bucket entries.
    public boolean delete(int foodId) {
        int index = indexFor(foodId);
        Node current = buckets[index];
        Node previous = null;

        while (current != null) {
            if (current.item.getFoodId() == foodId) {
                if (previous == null) {
                    buckets[index] = current.next;
                } else {
                    previous.next = current.next;
                }
                size--;
                return true;
            }
            previous = current;
            current = current.next;
        }
        return false;
    }

    // Get the number of items stored in the table.
    public int getSize() {
        return size;
    }

    // Check whether the table contains any items.
    public boolean isEmpty() {
        return size == 0;
    }

    // Convert a food ID into a valid bucket index.
    private int indexFor(int foodId) {
        return Math.floorMod(foodId, buckets.length);
    }
}
