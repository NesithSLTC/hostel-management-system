/**
 * BookingQueue.java
 *
 * FIFO queue of pending booking requests. UPDATED: now stores full
 * BookingRequest objects (instead of a raw bookingId + residentId pair)
 * so BookingRequest.java is actually wired into the booking flow.
 */
public class BookingQueue {

    private static class Node {
        BookingRequest data;
        Node next;

        Node(BookingRequest data) {
            this.data = data;
        }
    }

    private Node front, rear;
    private int size;

    public BookingQueue() {
        front = null;
        rear = null;
        size = 0;
    }

    public void enqueueBooking(BookingRequest request) {
        Node newNode = new Node(request);
        if (rear == null) {
            front = rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
        size++;
    }

    public BookingRequest dequeueBooking() {
        if (front == null) return null;
        BookingRequest request = front.data;
        front = front.next;
        if (front == null) rear = null;
        size--;
        return request;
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

    public int size() {
        return size;
    }
}
