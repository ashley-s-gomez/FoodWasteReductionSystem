
package foodWasteReductionSystem;

public class AVLTree {

    private class Node {
        FoodItem item;
        Node left;
        Node right;
        int height;

        Node(FoodItem item) {
            this.item = item;
            this.height = 1;
        }
    }

    private Node root;

    // Get height of node
    private int height(Node node) {
        if (node == null) {
            return 0;
        }
        return node.height;
    }

    // Get balance factor
    private int getBalance(Node node) {
        if (node == null) {
            return 0;
        }
        return height(node.left) - height(node.right);
    }

    // Update node height
    private void updateHeight(Node node) {
        node.height = 1 + Math.max(height(node.left), height(node.right));
    }

    // Compare expiration dates, then food IDs
    private int compare(FoodItem a, FoodItem b) {
        int result = a.getExpirationDate()
                .compareTo(b.getExpirationDate());

        if (result == 0) {
            result = Integer.compare(a.getFoodId(), b.getFoodId());
        }

        return result;
    }

    // Right rotation
    private Node rotateRight(Node y) {
        Node x = y.left;
        Node middle = x.right;

        x.right = y;
        y.left = middle;

        updateHeight(y);
        updateHeight(x);

        return x;
    }

    // Left rotation
    private Node rotateLeft(Node x) {
        Node y = x.right;
        Node middle = y.left;

        y.left = x;
        x.right = middle;

        updateHeight(x);
        updateHeight(y);

        return y;
    }

    // Balance tree
    private Node balance(Node node) {
        if (node == null) {
            return null;
        }

        updateHeight(node);
        int factor = getBalance(node);

        // Left-heavy tree
        if (factor > 1) {
            if (getBalance(node.left) < 0) {
                node.left = rotateLeft(node.left);
            }
            return rotateRight(node);
        }

        // Right-heavy tree
        if (factor < -1) {
            if (getBalance(node.right) > 0) {
                node.right = rotateRight(node.right);
            }
            return rotateLeft(node);
        }

        return node;
    }

    // Insert food item
    public void insert(FoodItem item) {
        if (item == null || item.getExpirationDate() == null) {
            throw new IllegalArgumentException(
                    "Food item and expiration date cannot be null.");
        }

        root = insert(root, item);
    }

    private Node insert(Node node, FoodItem item) {
        if (node == null) {
            return new Node(item);
        }

        int comparison = compare(item, node.item);

        if (comparison < 0) {
            node.left = insert(node.left, item);
        } else if (comparison > 0) {
            node.right = insert(node.right, item);
        } else {
            throw new IllegalArgumentException(
                    "Duplicate food ID and expiration date.");
        }

        return balance(node);
    }

    // Search by expiration date and food ID
    public FoodItem search(String expirationDate, int id) {
        if (expirationDate == null) {
            return null;
        }

        FoodItem target = new FoodItem(
                id, "", "", 0, expirationDate, false);

        Node current = root;

        while (current != null) {
            int comparison = compare(target, current.item);

            if (comparison == 0) {
                return current.item;
            } else if (comparison < 0) {
                current = current.left;
            } else {
                current = current.right;
            }
        }

        return null;
    }

    // Delete by expiration date and food ID
    public void delete(String expirationDate, int id) {
        if (expirationDate == null) {
            return;
        }

        FoodItem target = new FoodItem(
                id, "", "", 0, expirationDate, false);

        root = delete(root, target);
    }

    private Node delete(Node node, FoodItem target) {
        if (node == null) {
            return null;
        }

        int comparison = compare(target, node.item);

        if (comparison < 0) {
            node.left = delete(node.left, target);
        } else if (comparison > 0) {
            node.right = delete(node.right, target);
        } else {

            // Node has zero or one child
            if (node.left == null) {
                return node.right;
            } else if (node.right == null) {
                return node.left;
            }

            // Node has two children
            Node successor = minimumNode(node.right);
            node.item = successor.item;
            node.right = delete(node.right, successor.item);
        }

        return balance(node);
    }

    // Find node with earliest expiration date
    private Node minimumNode(Node node) {
        while (node.left != null) {
            node = node.left;
        }
        return node;
    }

    // Get earliest expiring item
    public FoodItem getEarliestExpiringItem() {
        if (root == null) {
            return null;
        }

        return minimumNode(root).item;
    }

    // Display items from earliest to latest expiration
    public void displayInOrder() {
        inOrder(root);
    }

    private void inOrder(Node node) {
        if (node != null) {
            inOrder(node.left);
            System.out.println(node.item);
            inOrder(node.right);
        }
    }

    // Check whether tree is empty
    public boolean isEmpty() {
        return root == null;
    }
}
