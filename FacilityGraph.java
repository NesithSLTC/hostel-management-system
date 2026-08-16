/**
 * FacilityGraph.java
 *
 * Custom undirected graph (Non-Linear Data Structure) representing how
 * hostel facilities/blocks are physically connected — e.g. Block A links
 * to the Cafeteria, the Cafeteria links to the Library, etc. Used to
 * find how many "hops" a student walks between two facilities.
 *
 * Implemented as an adjacency list using a hand-rolled linked list per
 * node (same style as your other custom linked lists) — no java.util
 * Map/List/Queue used for the core structure.
 */
public class FacilityGraph {

    private static class Neighbor {
        int facilityIndex;
        Neighbor next;
        Neighbor(int facilityIndex) { this.facilityIndex = facilityIndex; }
    }

    private String[] facilityNames;
    private Neighbor[] adjacencyList;
    private int capacity;
    private int facilityCount;

    public FacilityGraph(int capacity) {
        this.capacity = capacity;
        facilityNames = new String[capacity];
        adjacencyList = new Neighbor[capacity];
        facilityCount = 0;
    }

    /** Adds a facility node. Returns its index, or -1 if full/duplicate. */
    public int addFacility(String name) {
        if (getIndex(name) != -1) return -1;
        if (facilityCount >= capacity) return -1;
        facilityNames[facilityCount] = name;
        facilityCount++;
        return facilityCount - 1;
    }

    /** Adds an undirected edge/path between two facilities by name. */
    public boolean addPath(String facilityA, String facilityB) {
        int a = getIndex(facilityA);
        int b = getIndex(facilityB);
        if (a == -1 || b == -1) return false;

        Neighbor nodeForA = new Neighbor(b);
        nodeForA.next = adjacencyList[a];
        adjacencyList[a] = nodeForA;

        Neighbor nodeForB = new Neighbor(a);
        nodeForB.next = adjacencyList[b];
        adjacencyList[b] = nodeForB;

        return true;
    }

    private int getIndex(String name) {
        for (int i = 0; i < facilityCount; i++) {
            if (facilityNames[i].equalsIgnoreCase(name)) return i;
        }
        return -1;
    }

    /** Prints every facility and what it directly connects to. */
    public void displayGraph() {
        if (facilityCount == 0) { System.out.println("No facilities configured yet."); return; }
        for (int i = 0; i < facilityCount; i++) {
            StringBuilder sb = new StringBuilder(facilityNames[i] + " -> ");
            Neighbor n = adjacencyList[i];
            if (n == null) sb.append("(no direct connections)");
            while (n != null) {
                sb.append(facilityNames[n.facilityIndex]);
                n = n.next;
                if (n != null) sb.append(", ");
            }
            System.out.println(sb);
        }
    }

    /** Breadth-first traversal from a starting facility, printed in visit order. */
    public void bfsTraversal(String startFacility) {
        int start = getIndex(startFacility);
        if (start == -1) { System.out.println("Facility not found: " + startFacility); return; }

        boolean[] visited = new boolean[facilityCount];
        int[] queue = new int[facilityCount];
        int head = 0, tail = 0;

        queue[tail++] = start;
        visited[start] = true;

        System.out.print("BFS from " + startFacility + ": ");
        while (head < tail) {
            int current = queue[head++];
            System.out.print(facilityNames[current]);
            if (head < tail) System.out.print(" -> ");

            Neighbor n = adjacencyList[current];
            while (n != null) {
                if (!visited[n.facilityIndex]) {
                    visited[n.facilityIndex] = true;
                    queue[tail++] = n.facilityIndex;
                }
                n = n.next;
            }
        }
        System.out.println();
    }

    /** Depth-first traversal from a starting facility, printed in visit order. */
    public void dfsTraversal(String startFacility) {
        int start = getIndex(startFacility);
        if (start == -1) { System.out.println("Facility not found: " + startFacility); return; }
        boolean[] visited = new boolean[facilityCount];
        System.out.print("DFS from " + startFacility + ": ");
        dfsHelper(start, visited, true);
        System.out.println();
    }

    private void dfsHelper(int current, boolean[] visited, boolean isFirst) {
        visited[current] = true;
        if (!isFirst) System.out.print(" -> ");
        System.out.print(facilityNames[current]);
        Neighbor n = adjacencyList[current];
        while (n != null) {
            if (!visited[n.facilityIndex]) dfsHelper(n.facilityIndex, visited, false);
            n = n.next;
        }
    }

    /** Shortest hop-count path between two facilities using BFS + predecessor tracking. */
    public void shortestPath(String startFacility, String endFacility) {
        int start = getIndex(startFacility);
        int end = getIndex(endFacility);
        if (start == -1 || end == -1) { System.out.println("Facility not found."); return; }

        boolean[] visited = new boolean[facilityCount];
        int[] predecessor = new int[facilityCount];
        int[] queue = new int[facilityCount];
        int head = 0, tail = 0;

        for (int i = 0; i < facilityCount; i++) predecessor[i] = -1;
        queue[tail++] = start;
        visited[start] = true;

        while (head < tail) {
            int current = queue[head++];
            if (current == end) break;
            Neighbor n = adjacencyList[current];
            while (n != null) {
                if (!visited[n.facilityIndex]) {
                    visited[n.facilityIndex] = true;
                    predecessor[n.facilityIndex] = current;
                    queue[tail++] = n.facilityIndex;
                }
                n = n.next;
            }
        }

        if (!visited[end]) {
            System.out.println("No path exists between " + startFacility + " and " + endFacility);
            return;
        }

        // Walk predecessors backwards, then reverse for a readable path
        int[] path = new int[facilityCount];
        int pathLen = 0;
        for (int at = end; at != -1; at = predecessor[at]) path[pathLen++] = at;

        System.out.print("Shortest path (" + (pathLen - 1) + " hops): ");
        for (int i = pathLen - 1; i >= 0; i--) {
            System.out.print(facilityNames[path[i]]);
            if (i > 0) System.out.print(" -> ");
        }
        System.out.println();
    }

    public int size() { return facilityCount; }
}
