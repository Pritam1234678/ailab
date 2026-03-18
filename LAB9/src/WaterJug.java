import java.util.*;

public class WaterJug {

    public boolean canMeasureWater(int x, int y, int z) {

        if (x + y < z) {
            return false;
        }

        int[] directions = {x, -x, y, -y};

        Queue<Integer> q = new ArrayDeque<>();
        Set<Integer> visited = new HashSet<>();

        q.offer(0);
        visited.add(0);

        while (!q.isEmpty()) {

            int curr = q.poll();

            if (curr == z) {
                return true;
            }

            for (int direction : directions) {

                int total = curr + direction;

                if (total == z) {
                    return true;
                }

                if (total < 0 || total > x + y) {
                    continue;
                }
           System.out.println(visited);
                if (!visited.contains(total)) {
                    visited.add(total);
                    q.offer(total);
                }
            }
        }

        return false;
    }

    public static void main(String[] args) {
        WaterJug obj = new WaterJug();
        System.out.println(obj.canMeasureWater(3, 5, 4));
    }
}