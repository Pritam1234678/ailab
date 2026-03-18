import java.util.*;

class Edge {
    String to;
    int cost;

    Edge(String to, int cost) {
        this.to = to;
        this.cost = cost;
    }
}
class Node implements Comparable<Node> {
    String name;
    int cost;

    Node(String name, int cost) {
        this.name = name;
        this.cost = cost;
    }

    @Override
    public int compareTo(Node other) {
        return this.cost - other.cost;
    }
}
public class UniformCostSearch {

   
    private Map<String, List<Edge>> graph = new HashMap<>();

   
    void addEdge(String from, String to, int cost) {
        graph.putIfAbsent(from, new ArrayList<>());
        graph.get(from).add(new Edge(to, cost));
    }

    void uniformCostSearch(String start, String goal) {
        PriorityQueue<Node> pq = new PriorityQueue<>();
        Map<String, Integer> visitedCost = new HashMap<>();

        pq.add(new Node(start, 0));
        visitedCost.put(start, 0);

        while (!pq.isEmpty()) {
            Node current = pq.poll();

            if (current.name.equals(goal)) {
                System.out.println("UCS: Minimum cost from "
                 + start + " to " + goal + " = " + current.cost);
                return;
            }

            for (Edge edge : graph.getOrDefault(current.name, new ArrayList<>())) {
                int newCost = current.cost + edge.cost;

                if (!visitedCost.containsKey(edge.to) || newCost < visitedCost.get(edge.to)) {
                    visitedCost.put(edge.to, newCost);
                    pq.add(new Node(edge.to, newCost));
                }
            }
        }

        System.out.println("UCS: No path found");
    }


    void bfs(String start, String goal) {
        Queue<String> queue = new LinkedList<>();
        Set<String> visited = new HashSet<>();

        queue.add(start);
        visited.add(start);

        while (!queue.isEmpty()) {
            String current = queue.poll();

            if (current.equals(goal)) {
                System.out.println("BFS: Path found from " + 
                start + " to " + goal);
                return;
            }

            for (Edge edge : graph.getOrDefault(current, new ArrayList<>())) {
                if (!visited.contains(edge.to)) {
                    visited.add(edge.to);
                    queue.add(edge.to);
                }
            }
        }

        System.out.println("BFS: No path found");
    }

 
    public static void main(String[] args) {

        UniformCostSearch ucs = new UniformCostSearch();

       
        ucs.addEdge("A", "B", 1);
        ucs.addEdge("A", "C", 4);
        ucs.addEdge("B", "C", 2);
        ucs.addEdge("B", "D", 5);
        ucs.addEdge("C", "D", 1);

        
        ucs.uniformCostSearch("A", "D");
        ucs.bfs("A", "D");
    }
}
