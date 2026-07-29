import java.util.LinkedList;

public class UsernameSet {

    private static final int DEFAULT_CAPACITY = 16;
    private LinkedList<String>[] buckets;
    private int size;

    @SuppressWarnings("unchecked")
    public UsernameSet() {
        buckets = new LinkedList[DEFAULT_CAPACITY];
        for (int i = 0; i < DEFAULT_CAPACITY; i++) {
            buckets[i] = new LinkedList<>();
        }
        size = 0;
    }

    private int hash(String username) {
        int code = username.toLowerCase().hashCode();
        return Math.abs(code) % buckets.length;
    }

    public boolean add(String username) {
        if (contains(username)) {
            return false; // duplicate - collision resolved by chain check
        }
        int index = hash(username);
        buckets[index].add(username);
        size++;
        return true;
    }

    public boolean contains(String username) {
        int index = hash(username);
        for (String existing : buckets[index]) {
            if (existing.equalsIgnoreCase(username)) {
                return true;
            }
        }
        return false;
    }

    public int size() {
        return size;
    }
}
