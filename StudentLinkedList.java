public class StudentLinkedList {

    private static class Node {
        Student data;
        Node next;

        Node(Student data) {
            this.data = data;
        }
    }

    private Node head;
    private Node tail;
    private int size;

    public StudentLinkedList() {
        head = null;
        tail = null;
        size = 0;
    }

    public void append(Student student) {
        Node newNode = new Node(student);
        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }
        size++;
    }

    public Student search(String username) {
        Node current = head;
        while (current != null) {
            if (current.data.getUsername().equalsIgnoreCase(username)) {
                return current.data;
            }
            current = current.next;
        }
        return null; // not found
    }

    public boolean remove(String username) {
        Node current = head;
        Node previous = null;

        while (current != null) {
            if (current.data.getUsername().equalsIgnoreCase(username)) {
                if (previous == null) {
                    head = current.next;
                } else {
                    previous.next = current.next;
                }
                if (current == tail) {
                    tail = previous;
                }
                size--;
                return true;
            }
            previous = current;
            current = current.next;
        }
        return false;
    }

    public void traverse() {
        Node current = head;
        if (current == null) {
            System.out.println("No students registered yet.");
            return;
        }
        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }

    public int size() {
        return size;
    }
}
