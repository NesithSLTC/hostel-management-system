/**
 * RoomBST.java
 *
 * Custom Binary Search Tree (Task 5 - Non-Linear Data Structure).
 * Stores Room objects keyed by roomNumber, giving O(log n) average-case
 * insert/search/delete instead of the O(n) linear scan used by RoomArray.
 *
 * No java.util collection classes are used anywhere in this file.
 */
public class RoomBST {

    // ---- Internal node -----------------------------------------------
    private static class Node {
        Room room;
        Node left, right;

        Node(Room room) {
            this.room = room;
        }
    }

    private Node root;
    private int size;

    public RoomBST() {
        root = null;
        size = 0;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return root == null;
    }

    // ---- Insert --------------------------------------------------------

    /**
     * Inserts a room into the tree, keyed by roomNumber.
     * Duplicate room numbers are rejected (returns false) so the map
     * stays 1:1 with RoomArray.
     */
    public boolean insert(Room room) {
        if (room == null) return false;
        if (contains(room.getRoomNumber())) return false;
        root = insertRec(root, room);
        size++;
        return true;
    }

    private Node insertRec(Node node, Room room) {
        if (node == null) return new Node(room);
        if (room.getRoomNumber() < node.room.getRoomNumber()) {
            node.left = insertRec(node.left, room);
        } else if (room.getRoomNumber() > node.room.getRoomNumber()) {
            node.right = insertRec(node.right, room);
        }
        // equal case already filtered out by contains() check above
        return node;
    }

    private boolean contains(int roomNumber) {
        return search(roomNumber) != null;
    }

    // ---- Search : O(log n) average -------------------------------------

    public Room search(int roomNumber) {
        Node current = root;
        while (current != null) {
            if (roomNumber == current.room.getRoomNumber()) {
                return current.room;
            } else if (roomNumber < current.room.getRoomNumber()) {
                current = current.left;
            } else {
                current = current.right;
            }
        }
        return null;
    }

    // ---- Delete ----------------------------------------------------------

    public boolean delete(int roomNumber) {
        if (!contains(roomNumber)) return false;
        root = deleteRec(root, roomNumber);
        size--;
        return true;
    }

    private Node deleteRec(Node node, int roomNumber) {
        if (node == null) return null;

        if (roomNumber < node.room.getRoomNumber()) {
            node.left = deleteRec(node.left, roomNumber);
        } else if (roomNumber > node.room.getRoomNumber()) {
            node.right = deleteRec(node.right, roomNumber);
        } else {
            // Found the node to delete
            if (node.left == null && node.right == null) {
                return null;
            }
            if (node.left == null) {
                return node.right;
            }
            if (node.right == null) {
                return node.left;
            }
            // Two children: replace with in-order successor
            // (smallest value in the right subtree)
            Node successor = findMin(node.right);
            node.room = successor.room;
            node.right = deleteRec(node.right, successor.room.getRoomNumber());
        }
        return node;
    }

    private Node findMin(Node node) {
        while (node.left != null) {
            node = node.left;
        }
        return node;
    }

    // ---- Traversals (required for Task 5 / viva demo) ---------------------

    public void inorder() {
        if (root == null) {
            System.out.println("Room tree is empty.");
            return;
        }
        inorderRec(root);
    }

    private void inorderRec(Node node) {
        if (node == null) return;
        inorderRec(node.left);
        System.out.println(node.room);
        inorderRec(node.right);
    }

    public void preorder() {
        if (root == null) {
            System.out.println("Room tree is empty.");
            return;
        }
        preorderRec(root);
    }

    private void preorderRec(Node node) {
        if (node == null) return;
        System.out.println(node.room);
        preorderRec(node.left);
        preorderRec(node.right);
    }

    public void postorder() {
        if (root == null) {
            System.out.println("Room tree is empty.");
            return;
        }
        postorderRec(root);
    }

    private void postorderRec(Node node) {
        if (node == null) return;
        postorderRec(node.left);
        postorderRec(node.right);
        System.out.println(node.room);
    }

    // ---- Find first available room via traversal ---------------------

    /**
     * Walks the tree in-order (i.e. by ascending room number) and returns
     * the first room that still has free capacity, or null if the hostel
     * is full.
     */
    public Room findAvailableRoom() {
        return findAvailableRec(root);
    }

    private Room findAvailableRec(Node node) {
        if (node == null) return null;

        Room fromLeft = findAvailableRec(node.left);
        if (fromLeft != null) return fromLeft;

        if (node.room.isAvailable()) return node.room;

        return findAvailableRec(node.right);
    }

    // ---- Utility: height, used for O(log n) sanity-checking on the viva ---

    public int height() {
        return heightRec(root);
    }

    private int heightRec(Node node) {
        if (node == null) return -1;
        return 1 + Math.max(heightRec(node.left), heightRec(node.right));
    }
}
