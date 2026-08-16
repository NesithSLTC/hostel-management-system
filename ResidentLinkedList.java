import java.util.ArrayList;
import java.util.List;

public class ResidentLinkedList {
    private static class Node {
        Resident data;
        Node next;
        Node(Resident data) { this.data = data; }
    }
    private Node head, tail;
    private int size;
    public ResidentLinkedList() { head = null; tail = null; size = 0; }

    public void addResident(Resident resident) {
        Node newNode = new Node(resident);
        if (head == null) { head = tail = newNode; }
        else { tail.next = newNode; tail = newNode; }
        size++;
    }

    public Resident searchResident(String residentId) {
        Node current = head;
        while (current != null) {
            if (current.data.getResidentId().equalsIgnoreCase(residentId)) return current.data;
            current = current.next;
        }
        return null;
    }

    public boolean removeResident(String residentId) {
        Node current = head, previous = null;
        while (current != null) {
            if (current.data.getResidentId().equalsIgnoreCase(residentId)) {
                if (previous == null) head = current.next;
                else previous.next = current.next;
                if (current == tail) tail = previous;
                size--;
                return true;
            }
            previous = current;
            current = current.next;
        }
        return false;
    }

    public boolean updateRoom(String residentId, int roomNumber) {
        Resident resident = searchResident(residentId);
        if (resident == null) return false;
        resident.setRoomNumber(roomNumber);
        return true;
    }

    public void traverse() {
        Node current = head;
        if (current == null) { System.out.println("No residents recorded yet."); return; }
        while (current != null) { System.out.println(current.data); current = current.next; }
    }

    public List<Resident> findResidentsByRoom(int roomNumber) {
        List<Resident> matches = new ArrayList<>();
        Node current = head;
        while (current != null) {
            if (current.data.getRoomNumber() == roomNumber) matches.add(current.data);
            current = current.next;
        }
        return matches;
    }
    public int size() { return size; }

    /**
     * NEW - returns a plain array snapshot of all residents, in current
     * linked-list order. Used by ResidentSortAlgorithms so the sorting
     * demo/benchmark menu can sort a copy without disturbing the
     * linked list's own insertion order.
     */
    public Resident[] toArray() {
        Resident[] array = new Resident[size];
        Node current = head;
        int i = 0;
        while (current != null) {
            array[i++] = current.data;
            current = current.next;
        }
        return array;
    }
}
