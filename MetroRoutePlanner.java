import java.util.*;

class StationConnection {
    public String name;
    public int time;

    public StationConnection(String name, int time) {
        this.name = name;
        this.time = time;
    }
} 

public class MetroRoutePlanner {
    
    // Graph representation using a regular HashMap
    private Map<String, List<StationConnection>> graph;

    public MetroRoutePlanner() {
        graph = new HashMap<String, List<StationConnection>>();
    }

    public void addEdge(String s1, String s2, int time) {
        if (!graph.containsKey(s1)) {
            graph.put(s1, new ArrayList<StationConnection>());
        }
        if (!graph.containsKey(s2)) {
            graph.put(s2, new ArrayList<StationConnection>());
        }
        
        graph.get(s1).add(new StationConnection(s2, time));
        graph.get(s2).add(new StationConnection(s1, time));
    }

    // --- BFS Algorithm (Shortest path by number of stops) ---
    public List<String> solveBFS(String start, String end) {
        // Basic error check
        if (!graph.containsKey(start) || !graph.containsKey(end)) {
            return null;
        }

        Queue<String> queue = new LinkedList<>();
        Set<String> visited = new HashSet<>();
        Map<String, String> parent = new HashMap<>();

        queue.add(start);
        visited.add(start);

        boolean found = false;
        while (!queue.isEmpty()) {
            String current = queue.poll();

            if (current.equals(end)) {
                found = true;
                break;
            }

            List<StationConnection> neighbors = graph.get(current);
            if (neighbors != null) {
                for (int i = 0; i < neighbors.size(); i++) {
                    StationConnection conn = neighbors.get(i);
                    if (!visited.contains(conn.name)) {
                        visited.add(conn.name);
                        parent.put(conn.name, current);
                        queue.add(conn.name);
                    }
                }
            }
        }

        if (!found) return null;

        // Reconstruct path manually
        List<String> path = new ArrayList<>();
        String curr = end;
        while (curr != null) {
            path.add(0, curr);
            curr = parent.get(curr);
        }
        return path;
    }

    // --- Dijkstra's Algorithm (Shortest path by travel time) ---
    private class NodePair implements Comparable<NodePair> {
        String node;
        int distance;

        public NodePair(String node, int distance) {
            this.node = node;
            this.distance = distance;
        }

        @Override
        public int compareTo(NodePair other) {
            return Integer.compare(this.distance, other.distance);
        }
    }

    public List<String> solveDijkstra(String start, String end) {
        if (!graph.containsKey(start) || !graph.containsKey(end)) {
            return null;
        }

        Map<String, Integer> distances = new HashMap<>();
        Map<String, String> parent = new HashMap<>();
        PriorityQueue<NodePair> pq = new PriorityQueue<>();

        // Initialize all distances to Infinity
        for (String station : graph.keySet()) {
            distances.put(station, Integer.MAX_VALUE);
        }
        
        distances.put(start, 0);
        pq.add(new NodePair(start, 0));

        boolean reachedEnd = false;

        while (!pq.isEmpty()) {
            NodePair current = pq.poll();
            String u = current.node;
            int distU = current.distance;

            // Stop immediately if we found the target
            if (u.equals(end)) {
                reachedEnd = true;
                break;
            }

            // Skip if we already found a shorter way to process this node
            if (distU > distances.get(u)) {
                continue;
            }

            List<StationConnection> neighbors = graph.get(u);
            if (neighbors != null) {
                for (StationConnection edge : neighbors) {
                    int newDist = distances.get(u) + edge.time;
                    if (newDist < distances.get(edge.name)) {
                        distances.put(edge.name, newDist);
                        parent.put(edge.name, u);
                        pq.add(new NodePair(edge.name, newDist));
                    }
                }
            }
        }

        if (!reachedEnd) return null;

        // Reconstruct the fastest path
        List<String> path = new ArrayList<>();
        String curr = end;
        while (curr != null) {
            path.add(0, curr);
            curr = parent.get(curr);
        }
        
        // Print total time here just for tracking convenience, but return the path
        System.out.println("DEBUG -> Calculated Time: " + distances.get(end) + " mins.");
        return path;
    }

    // --- Main execution block ---
    public static void main(String[] args) {
        MetroRoutePlanner planner = new MetroRoutePlanner();
    
        planner.addEdge("Station A1", "Station A2", 4);
        planner.addEdge("Station A2", "Station A3", 5);
        planner.addEdge("Station A3", "Station A4", 3);
        planner.addEdge("Station A4", "Station A5", 6);
        planner.addEdge("Station A5", "Station Inter1", 4);
        
        planner.addEdge("Station B1", "Station B2", 3);
        planner.addEdge("Station B2", "Station B3", 4);
        planner.addEdge("Station B3", "Station Inter1", 5);
        planner.addEdge("Station Inter1", "Station B4", 6);
        planner.addEdge("Station B4", "Station B5", 2);

        // Simple loop to generate dummy network paths
        for (int i = 1; i <= 40; i++) {
            planner.addEdge("Station " + i, "Station " + (i + 1), (i % 5) + 2);
        }
        planner.addEdge("Station Inter1", "Station 10", 7);
        planner.addEdge("Station A3", "Station 25", 8);

        String src = "Station A1";
        String dest = "Station 15";

        System.out.println("--- TESTING METRO ROUTE SYSTEM ---");
        
        // Test BFS
        System.out.println("\nTesting BFS (Fewest Stops):");
        List<String> bfsRoute = planner.solveBFS(src, dest);
        if (bfsRoute != null) {
            System.out.println("Path: " + bfsRoute);
            System.out.println("Stops count: " + (bfsRoute.size() - 1));
        } else {
            System.out.println("No path found via BFS.");
        }

        // Test Dijkstra
        System.out.println("\nTesting Dijkstra (Fastest Time):");
        List<String> dijkstraRoute = planner.solveDijkstra(src, dest);
        if (dijkstraRoute != null) {
            System.out.println("Path: " + dijkstraRoute);
        } else {
            System.out.println("No path found via Dijkstra.");
        }
    }
}