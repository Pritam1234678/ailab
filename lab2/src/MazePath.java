import java.util.*;

class Cell {
    int x, y;
    Cell parent;

    Cell(int x, int y, Cell p) {
        this.x = x;
        this.y = y;
        this.parent = p;
    }
}

public class MazePath {

    static int n = 4, m = 4;
    static int[][] maze = generateMaze(n, m);

    static int[] dx = { -1, 1, 0, 0 };
    static int[] dy = { 0, 0, -1, 1 };

    static int[][] generateMaze(int rows, int cols) {
        Random rand = new Random();
        int[][] grid = new int[rows][cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                grid[i][j] = rand.nextInt(2);
            }
        }

        grid[0][0] = 0;
        grid[rows - 1][cols - 1] = 0;

        return grid;
    }

    static void printMaze(int[][] grid) {
        System.out.println("\nMaze (0=Free, 1=Blocked):");
        for (int[] row : grid) {
            for (int cell : row) {
                System.out.print(cell + " ");
            }
            System.out.println();
        }
        System.out.println();
    }

    static Cell findPath(int[][] maze, int n, int m) {
        boolean[][] visited = new boolean[n][m];
        Queue<Cell> q = new LinkedList<>();

        q.add(new Cell(0, 0, null));
        visited[0][0] = true;

        while (!q.isEmpty()) {
            Cell cur = q.poll();

            if (cur.x == n - 1 && cur.y == m - 1) {
                return cur;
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

        return null;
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

    public static void main(String[] args) {
        printMaze(maze);

        Cell endCell = findPath(maze, n, m);

        if (endCell == null) {
            System.out.println("No Path Found");
        } else {
            System.out.println("Path Found:");
            printPath(endCell);
        }
    }
}