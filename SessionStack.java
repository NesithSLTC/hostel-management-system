import java.util.EmptyStackException;

public class SessionStack {

    public static class Event {
        String username;
        String action; // "LOGIN/LOGOUT"
        long timestamp;

        Event(String username, String action) {
            this.username = username;
            this.action = action;
            this.timestamp = System.currentTimeMillis();
        }

        @Override
        public String toString() {
            return "[" + timestamp + "] " + username + " -> " + action;
        }
    }

    private static class Node {
        Event data;
        Node next;

        Node(Event data) {
            this.data = data;
        }
    }

    private Node top;
    private int size;

    public SessionStack() {
        top = null;
        size = 0;
    }

    public void pushEvent(String username, String action) {
        Node newNode = new Node(new Event(username, action));
        newNode.next = top;
        top = newNode;
        size++;
    }

    public Event peek() {
        if (top == null) {
            throw new EmptyStackException();
        }
        return top.data;
    }

    public Event pop() {
        if (top == null) {
            throw new EmptyStackException();
        }
        Event data = top.data;
        top = top.next;
        size--;
        return data;
    }

    public boolean isCurrentlyLoggedIn(String username) {
        Node current = top;
        while (current != null) {
            if (current.data.username.equalsIgnoreCase(username)) {
                return current.data.action.equals("LOGIN");
            }
            current = current.next;
        }
        return false; // no event found - never logged in
    }

    public void printHistory() {
        Node current = top;
        if (current == null) {
            System.out.println("No activity recorded yet.");
            return;
        }
        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }

    public boolean isEmpty() {
        return top == null;
    }

    public int size() {
        return size;
    }
}
