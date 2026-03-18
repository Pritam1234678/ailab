import java.util.*;

class DLSExample {

    static void dls(String node, int limit,
                    Map<String, List<String>> graph,
                    Set<String> visited) {

       
        if (limit < 0) return;

        visited.add(node);
        System.out.print(node + " ");

       
        for (String nbr : graph.get(node)) {
            if (!visited.contains(nbr)) {
                dls(nbr, limit - 1, graph, visited);
            }
        }
    }

    public static void main(String[] args) {

        Map<String, List<String>> graph = new HashMap<>();

        graph.put("A", Arrays.asList("B", "C"));
        graph.put("B", Arrays.asList("A", "D"));
        graph.put("C", Arrays.asList("A", "D", "F"));
        graph.put("D", Arrays.asList("B", "C", "E"));
        graph.put("E", Arrays.asList("D", "F", "G"));
        graph.put("F", Arrays.asList("C", "E"));
        graph.put("G", Arrays.asList("E"));         

        Set<String> visited = new HashSet<>();

        int depthLimit = 3;
        

        dls("A", depthLimit, graph, visited);
    }
}
