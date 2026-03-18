import java.util.*;

public class GreedyBestFirstSearch {

    static Map<Character, List<Character>> graph = new HashMap<>();
    static Map<Character, Integer> heuristic = new HashMap<>();

    static class Node {
        char name;
        int h;

        Node(char name, int h) {
            this.name = name;
            this.h = h;
        }
    }
    static void greedyBestFirst(char start, char goal) {
        PriorityQueue<Node> pq =
                new PriorityQueue<>(Comparator.comparingInt(n -> n.h));

        Map<Character, Character> parent = new HashMap<>();
        Set<Character> visited = new HashSet<>();

        pq.add(new Node(start, heuristic.get(start)));
        visited.add(start);

        System.out.print("Expanded Nodes: ");

        while (!pq.isEmpty()) {
            Node current = pq.poll();
            char curr = current.name;
            System.out.print(curr + " ");

            if (curr == goal) {
                System.out.println();
                printPath(parent, start, goal);
                return;
            }

            for (char neighbor : graph.getOrDefault(curr, new ArrayList<>())) {
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    parent.put(neighbor, curr);
                    pq.add(new Node(neighbor, heuristic.get(neighbor)));
                }
            }
        }

        System.out.println("\nNo Path Found");
    }

    static void printPath(Map<Character, Character> parent, char start, char goal) {
        List<Character> path = new ArrayList<>();
        char curr = goal;

        while (curr != start) {
            path.add(curr);
            curr = parent.get(curr);
        }
        path.add(start);
        Collections.reverse(path);

        System.out.print("Path Found: ");
        for (char c : path) {
            System.out.print(c + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        graph.put('W', List.of('A', 'B'));
        graph.put('A', List.of('C'));
        graph.put('B', List.of('D'));
        graph.put('C', List.of('F'));
        graph.put('D', List.of('F'));
        heuristic.put('W', 7);
        heuristic.put('A', 6);
        heuristic.put('B', 3);
        heuristic.put('C', 4);
        heuristic.put('D', 2);
        heuristic.put('F', 0);

        greedyBestFirst('W', 'F');
    }
}
