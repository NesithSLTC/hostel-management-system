import java.util.NoSuchElementException;

public class BookingQueue {

    private static class Node {
        BookingRequest data;
        Node next;

        Node(BookingRequest data) {
            this.data = data;
        }
    }

    private Node front;
    private Node rear;
    private int size;

    public BookingQueue() {
        front = null;
        rear = null;
        size = 0;
    }

    public void enqueueBooking(BookingRequest request) {
        Node newNode = new Node(request);
        if (rear == null) {
            front = newNode;
            rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
        size++;
    }

    public BookingRequest dequeueBooking() {
        if (front == null) {
            throw new NoSuchElementException("Booking queue is empty.");
        }
        BookingRequest data = front.data;
        front = front.next;
        if (front == null) {
            rear = null;
        }
        size--;
        return data;
    }


    public BookingRequest peek() {
        if (front == null) {
            throw new NoSuchElementException("Booking queue is empty.");
        }
        return front.data;
    }


    public void displayQueue() {
        Node current = front;
        if (current == null) {
            System.out.println("No pending bookings.");
            return;
        }
        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }

    public boolean isEmpty() {
        return front == null;
    }

    public int size() {
        return size;
    }
}
