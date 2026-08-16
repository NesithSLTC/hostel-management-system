import java.util.LinkedList;

public class UsernameSet {
    private static final int DEFAULT_CAPACITY = 16;
    private LinkedList[] buckets;
    private int size;

    @SuppressWarnings("unchecked")
    public UsernameSet() {
        buckets = new LinkedList[DEFAULT_CAPACITY];
        for (int i = 0; i < DEFAULT_CAPACITY; i++) buckets[i] = new LinkedList<>();
        size = 0;
    }

    private int hash(String username) {
        return Math.abs(username.toLowerCase().hashCode()) % buckets.length;
    }

    public boolean add(String username) {
        if (contains(username)) return false;
        int index = hash(username);
        buckets[index].add(username);
        size++;
        return true;
    }

    public boolean contains(String username) {
        int index = hash(username);
        for (Object existingObj : buckets[index]) {
            String existing = (String) existingObj;
            if (existing.equalsIgnoreCase(username)) return true;
        }
        return false;
    }
    public int size() { return size; }
}
