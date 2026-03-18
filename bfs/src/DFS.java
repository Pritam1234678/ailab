import java.util.*;

public class DFS {
    public static void main(String[] args) {
        System.out.println("DFS traversal starting from node 0:");

        Map<Integer, List<Integer>> graph = new HashMap<>();
        graph.put(0, Arrays.asList(1, 2));
        graph.put(1, Arrays.asList(0, 3, 4));
        graph.put(2, Arrays.asList(0));
        graph.put(3, Arrays.asList(1));
        graph.put(4, Arrays.asList(1));

        Set<Integer> visited = new HashSet<>();

        dfs(graph, 0, visited);
    }
    static void dfs(Map<Integer, List<Integer>> graph, 
        int node, Set<Integer> visited) {
        if (visited.contains(node))
            return;

        visited.add(node);
        System.out.print(node + " ");

        for (int neighbor : graph.get(node)) {
            if (!visited.contains(neighbor)) {
                dfs(graph, neighbor, visited);
            }
        }
    }
}
