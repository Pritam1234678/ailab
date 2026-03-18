import java.util.*;

public class BiDirectionalBFS {    
    static Map<String, List<String>> graph = new HashMap<>();
    static void addEdge(String u, String v) {
        graph.putIfAbsent(u, new ArrayList<>());
        graph.putIfAbsent(v, new ArrayList<>());
        graph.get(u).add(v);
        graph.get(v).add(u);
    }
    static void biBFS(String start, String end) {
        Queue<String> qStart = new LinkedList<>();
        Queue<String> qEnd   = new LinkedList<>();

        Set<String> visStart = new HashSet<>();
        Set<String> visEnd   = new HashSet<>();
    
        qStart.add(start);   
        qEnd.add(end);       
        visStart.add(start);
        visEnd.add(end);    
        while (!qStart.isEmpty() && !qEnd.isEmpty()) {

            String s = qStart.poll();
            for (String nei : graph.get(s)) {
                if (!visStart.contains(nei)) {
                    visStart.add(nei);
                    qStart.add(nei);                    
                    if (visEnd.contains(nei)) {
                        System.out.println("Meeting at node: " + nei);
                        return;
                    }
                }
            }

            String e = qEnd.poll();
            for (String nei : graph.get(e)) {
                if (!visEnd.contains(nei)) {
                    visEnd.add(nei);
                    qEnd.add(nei);

                    
                    if (visStart.contains(nei)) {
                        System.out.println("Meeting at node: " + nei);
                        return;
                    }
                }
            }
        }
    }

    public static void main(String[] args) {

        
        addEdge("A", "B");
        addEdge("A", "D");
        addEdge("B", "C");
        addEdge("B", "E");
        addEdge("C", "F");
        addEdge("D", "E");
        addEdge("E", "F");

       
        biBFS("A", "F");
    }
}
