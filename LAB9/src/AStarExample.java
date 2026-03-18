import java.util.*;

class Node {
    String name;
    int g;
    int h;
    int f;
    Node parent;

    Node(String name, int g, int h) {
        this.name = name;
        this.g = g;
        this.h = h;
        this.f = g + h;
    }
}

public class AStarExample {

    static Map<String, Map<String, Integer>> graph = new HashMap<>();
    static Map<String, Integer> heuristic = new HashMap<>();

    public static void main(String[] args) {

        graph.put("S", Map.of("A",1,"B",4));
        graph.put("A", Map.of("C",2));
        graph.put("B", Map.of("C",1));
        graph.put("C", Map.of("G",3));
        graph.put("G", Map.of());

        heuristic.put("S",7);
        heuristic.put("A",6);
        heuristic.put("B",2);
        heuristic.put("C",1);
        heuristic.put("G",0);

        aStar("S","G");
    }

    static void aStar(String start,String goal){

        PriorityQueue<Node> open =
            new PriorityQueue<>(Comparator.comparingInt(n->n.f));

        Set<String> closed = new HashSet<>();

        open.add(new Node(start,0,heuristic.get(start)));

        while(!open.isEmpty()){

            Node current = open.poll();

            if(current.name.equals(goal)){
                printPath(current);
                return;
            }

            closed.add(current.name);

            for(String neighbor : graph.get(current.name).keySet()){

                int cost = graph.get(current.name).get(neighbor);

                Node next = new Node(
                        neighbor,
                        current.g + cost,
                        heuristic.get(neighbor)
                );

                next.parent = current;

                if(!closed.contains(neighbor))
                    open.add(next);
            }
        }
    }

    static void printPath(Node node){

        List<String> path = new ArrayList<>();

        while(node != null){
            path.add(node.name);
            node = node.parent;
        }

        Collections.reverse(path);
        System.out.println(path);
    }
}