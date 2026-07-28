/*
 * =========================================================================
 *  HOSTEL MANAGEMENT SYSTEM - TASK 1 (MEMBER 1): RESIDENT MANAGEMENT MODULE
 * =========================================================================
 *
 *  STRICT DSA COMPLIANCE NOTE:
 *  - No java.util Collections/Data Structures are used anywhere below.
 *  - The "database" of residents is a fully custom Singly Linked List
 *    built from scratch using node references (StudentNode.next).
 *  - Room categories are stored in a fixed-size plain Object/array
 *    (RoomCategory[]), not an ArrayList.
 * =========================================================================
 */

/**
 * RoomCategory
 * ------------
 * Represents one fixed hostel room configuration: which Hub, the sharing
 * type, cooling type, and the monthly price. These are pre-defined by the
 * campus hostel system, so we store them in a FIXED-SIZE array (Requirement 1)
 * rather than a growable structure.
 */
class RoomCategory {
    String hub;              // e.g. "Hub 1"
    String sharingType;      // e.g. "2-Sharing (Fan)"
    double monthlyPrice;     // e.g. 9000.00

    public RoomCategory(String hub, String sharingType, double monthlyPrice) {
        this.hub = hub;
        this.sharingType = sharingType;
        this.monthlyPrice = monthlyPrice;
    }

    @Override
    public String toString() {
        return hub + " | " + sharingType + " | Rs. " + String.format("%,.2f", monthlyPrice) + " / month";
    }
}

/**
 * StudentNode
 * -----------
 * A single node of our custom Singly Linked List. Each node holds the full
 * resident record AND a reference ("next") to the following node. This
 * "next" pointer is what makes the list a linked list rather than an array.
 */
class StudentNode {
    int studentId;
    String name;
    String studentMail;
    String homeAddress;
    String phoneNumber;
    int roomNumber;
    RoomCategory category;   // reference back into the fixed RoomCategory[] array
    StudentNode next;        // pointer to the next node (null if this is the last node)

    public StudentNode(int studentId, String name, String studentMail, String homeAddress,
                       String phoneNumber, int roomNumber, RoomCategory category) {
        this.studentId = studentId;
        this.name = name;
        this.studentMail = studentMail;
        this.homeAddress = homeAddress;
        this.phoneNumber = phoneNumber;
        this.roomNumber = roomNumber;
        this.category = category;
        this.next = null; // new node always starts with no successor
    }
}

/**
 * CustomStudentLinkedList
 * ------------------------
 * A manually implemented Singly Linked List (Requirement 2) that manages
 * StudentNode objects using only a "head" pointer and manual pointer
 * traversal/rewiring. No java.util.LinkedList is used anywhere.
 */
class CustomStudentLinkedList {

    private StudentNode head; // entry point of the list; null when list is empty
    private int size;         // optional counter, purely for convenience/O(1) reporting

    public CustomStudentLinkedList() {
        this.head = null;
        this.size = 0;
    }

    /**
     * addResident
     * -----------
     * Inserts a new student record at the END of the linked list.
     *
     * Logic:
     *  1. Create a new node from the given fields.
     *  2. If the list is empty (head == null), the new node BECOMES the head.
     *  3. Otherwise, walk ("traverse") from head until we find the last node
     *     (the node whose "next" is null), then attach the new node there.
     *
     * TIME COMPLEXITY:  O(n) - we must walk to the end of the list to find
     *                    the last node (since we don't keep a separate
     *                    "tail" pointer here). With n existing residents,
     *                    up to n pointer hops are needed.
     *                    (This can be optimized to O(1) by maintaining a
     *                    tail reference, but O(n) end-insertion is kept here
     *                    to clearly demonstrate manual traversal logic.)
     * SPACE COMPLEXITY:  O(1) additional space - only one new node is
     *                    allocated; no extra structures are created.
     */
    public void addResident(int studentId, String name, String studentMail, String homeAddress,
                            String phoneNumber, int roomNumber, RoomCategory category) {
        StudentNode newNode = new StudentNode(studentId, name, studentMail, homeAddress,
                phoneNumber, roomNumber, category);

        if (head == null) {
            // Case 1: Empty list -> new node is both head and tail
            head = newNode;
        } else {
            // Case 2: Traverse manually to the last node
            StudentNode temp = head;
            while (temp.next != null) {
                temp = temp.next; // move pointer forward one node at a time
            }
            temp.next = newNode; // attach new node after the last node
        }
        size++;
    }

    /**
     * displayAllResidents
     * --------------------
     * Traverses the entire linked list from head to tail, printing each
     * student's full record.
     *
     * TIME COMPLEXITY:  O(n) - every node must be visited exactly once.
     * SPACE COMPLEXITY: O(1) additional space - only a single traversal
     *                    pointer ("temp") is used, regardless of list size.
     */
    public void displayAllResidents() {
        System.out.println("\n===== ALL REGISTERED RESIDENTS (" + size + ") =====");

        if (head == null) {
            System.out.println("No residents registered yet.");
            return;
        }

        StudentNode temp = head; // start traversal at the head
        int count = 1;
        while (temp != null) {
            System.out.println("\n--- Resident #" + count + " ---");
            printStudent(temp);
            temp = temp.next; // advance pointer to next node
            count++;
        }
    }

    /**
     * searchStudentById
     * ------------------
     * LINEAR SEARCH ALGORITHM (Requirement 3).
     * Manually traverses the linked list one node at a time, starting from
     * head, comparing each node's studentId against the target searchId.
     * Stops and prints the record as soon as a match is found.
     *
     * TIME COMPLEXITY:
     *   - Best Case:  O(1)  -> the target is the very first node (head).
     *   - Worst Case: O(n)  -> the target is the last node, or is not
     *                          present at all (must check all n nodes).
     *   - Average Case: O(n)
     * SPACE COMPLEXITY: O(1) - only a single traversal pointer ("temp") is
     *                    used; no extra memory grows with input size.
     */
    public void searchStudentById(int searchId) {
        StudentNode temp = head; // start from the head of the list

        while (temp != null) { // manual node-by-node traversal
            if (temp.studentId == searchId) {
                System.out.println("\n[FOUND] Student with ID " + searchId + " located:");
                printStudent(temp);
                return; // stop as soon as we find the match
            }
            temp = temp.next; // move to next node
        }

        // If we exit the while loop, temp reached null -> not found
        System.out.println("\n[NOT FOUND] No student exists with ID " + searchId + ".");
    }

    /** Helper method to neatly print one student's full record. */
    private void printStudent(StudentNode s) {
        System.out.println("Student ID   : " + s.studentId);
        System.out.println("Name         : " + s.name);
        System.out.println("Email        : " + s.studentMail);
        System.out.println("Home Address : " + s.homeAddress);
        System.out.println("Phone Number : " + s.phoneNumber);
        System.out.println("Room Number  : " + s.roomNumber);
        System.out.println("Room Category: " + s.category);
    }
}

/**
 * ResidentManager
 * ---------------
 * Main driver class demonstrating:
 *   1. A fixed-size RoomCategory array.
 *   2. A custom singly linked list of residents.
 *   3. Linear search by student ID.
 */
public class ResidentManager {
    public static void main(String[] args) {

        // -----------------------------------------------------------------
        // 1) FIXED-SIZE ARRAY: Room Categories & Prices
        // -----------------------------------------------------------------
        // A plain fixed-size array (NOT ArrayList) since the campus hostel
        // configurations are constant and known in advance.
        //
        // ARRAY ACCESS COMPLEXITY:
        //   TIME:  O(1) - any element is reached directly via its index,
        //          e.g. roomCategories[2], with no traversal needed.
        //   SPACE: O(n) - where n is the fixed number of categories (5 here);
        //          the array itself is the only storage used.
        RoomCategory[] roomCategories = new RoomCategory[5];
        roomCategories[0] = new RoomCategory("Hub 1", "2-Sharing (Fan)", 9000);
        roomCategories[1] = new RoomCategory("Hub 2", "2-Sharing (Fan)", 15000);
        roomCategories[2] = new RoomCategory("Hub 1", "4-Sharing (Fan)", 7500);
        roomCategories[3] = new RoomCategory("Hub 2", "4-Sharing (Fan)", 9500);
        roomCategories[4] = new RoomCategory("Hub 2", "6-Sharing (Fan)", 8000);

        System.out.println("===== AVAILABLE ROOM CATEGORIES =====");
        // Simple index-based loop -> demonstrates O(1) per-access, O(n) full scan
        for (int i = 0; i < roomCategories.length; i++) {
            System.out.println((i + 1) + ". " + roomCategories[i]);
        }

        // -----------------------------------------------------------------
        // 2) CUSTOM SINGLY LINKED LIST: Resident Details
        // -----------------------------------------------------------------
        CustomStudentLinkedList residentList = new CustomStudentLinkedList();

        // Adding sample resident records (each addResident call = O(n) end-insert)
        residentList.addResident(
                101, "Nimal Perera", "nimal.p@campus.edu.lk",
                "No. 12, Galle Road, Colombo", "0771234567",
                204, roomCategories[0] // Hub 1, 2-Sharing
        );

        residentList.addResident(
                102, "Kavindi Silva", "kavindi.s@campus.edu.lk",
                "No. 45, Kandy Road, Kurunegala", "0719876543",
                310, roomCategories[3] // Hub 2, 4-Sharing
        );

        residentList.addResident(
                103, "Ashan Fernando", "ashan.f@campus.edu.lk",
                "No. 8, Negombo Road, Gampaha", "0752345678",
                118, roomCategories[4] // Hub 2, 6-Sharing
        );

        // -----------------------------------------------------------------
        // Display all residents -> full O(n) traversal
        // -----------------------------------------------------------------
        residentList.displayAllResidents();

        // -----------------------------------------------------------------
        // 3) LINEAR SEARCH ALGORITHM: Search by Student ID
        // -----------------------------------------------------------------
        System.out.println("\n===== LINEAR SEARCH DEMONSTRATION =====");

        // Case A: Existing ID (found somewhere in the middle of the list)
        residentList.searchStudentById(102);

        // Case B: Non-existing ID (forces full O(n) traversal to confirm absence)
        residentList.searchStudentById(999);
    }
}
