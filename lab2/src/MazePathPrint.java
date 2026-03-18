import java.util.*;

public class MazePathPrint {

    static int[][] maze = {
            { 0, 1, 0, 0 },
            { 0, 0, 0, 1 },
            { 0, 0, 0, 1 },
            { 0, 0, 0, 0 }

    };

    static int n = 4, m =4;
    static int[] dx = { -1, 1, 0, 0 };
    static int[] dy = { 0, 0, -1, 1 };

    static class Cell {
        int x, y;
        Cell parent;

        Cell(int x, int y, Cell p) {
            this.x = x;
            this.y = y;
            this.parent = p;
        }
    }

    public static void main(String[] args) {

        boolean[][] visited = new boolean[n][m];
        Queue<Cell> q = new LinkedList<>();

        q.add(new Cell(0, 0, null));
        visited[0][0] = true;

        Cell endCell = null;

        while (!q.isEmpty()) {

            Cell cur = q.poll();
            if (cur.x == n - 1 && cur.y == m - 1) {
                endCell = cur;
                break;
            }

            for (int i = 0; i < 4; i++) {

                int nx = cur.x + dx[i];
                int ny = cur.y + dy[i];

                if (nx >= 0 && ny >= 0 &&
                        nx < n && ny < m &&
                        maze[nx][ny] == 0 &&
                        !visited[nx][ny]) {

                    visited[nx][ny] = true;
                    q.add(new Cell(nx, ny, cur));
                }
            }
        }

        if (endCell == null) {
            System.out.println("No Path");
        } else {
            System.out.println(" Path ");
            printPath(endCell);
        }
    }

    static void printPath(Cell end) {

        Stack<Cell> stack = new Stack<>();

        while (end != null) {
            stack.push(end);
            end = end.parent;
        }
        while (!stack.isEmpty()) {
            Cell c = stack.pop();
            System.out.println("(" + c.x + ", " + c.y + ")");
        }
    }
}
