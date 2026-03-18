import java.util.*;

public class RandomMazeSolver {

    static int n = 6, m = 6;
    static int[][] maze = new int[n][m];

    static int[] dx = {-1, 1, 0, 0};
    static int[] dy = {0, 0, -1, 1};

    static List<List<Cell>> allPaths = new ArrayList<>();

    static class Cell {
        int x, y;
        Cell(int x, int y) {
            this.x = x;
            this.y = y;
        }
    }

    public static void main(String[] args) {

        int startX = 0, startY = 0;
        int endX = n - 1, endY = m - 1;

       
        while (true) {
            generateMaze();
            maze[startX][startY] = 0;
            maze[endX][endY] = 0;
            if (hasPath(startX, startY, endX, endY)) break;
        }

        System.out.println("Maze:");
        printMaze();

        boolean[][] visited = new boolean[n][m];
        allPaths.clear();
        findAllPaths(startX, startY, endX, endY, visited, new ArrayList<>());

        
        System.out.println("All possible paths:");
        int count = 1;
        for (List<Cell> path : allPaths) {
            System.out.print("Path " + count++ + " (Len=" + path.size() + "): ");
            printPath(path);
        }

       
        if (!allPaths.isEmpty()) {
            List<Cell> smallest = getSmallestPath();
            System.out.println("\nSmallest Path (Shortest):");
            System.out.print("Len=" + smallest.size() + ": ");
            printPath(smallest);
        } else {
            System.out.println("No path found!");
        }
    }

    static void generateMaze() {
        Random rand = new Random();
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                maze[i][j] = rand.nextInt(2);
            }
        }
    }

    static boolean hasPath(int sx, int sy, int ex, int ey) {
        boolean[][] visited = new boolean[n][m];
        Queue<Cell> q = new LinkedList<>();
        q.add(new Cell(sx, sy));
        visited[sx][sy] = true;

        while (!q.isEmpty()) {
            Cell cur = q.poll();
            if (cur.x == ex && cur.y == ey) return true;

            for (int i = 0; i < 4; i++) {
                int nx = cur.x + dx[i];
                int ny = cur.y + dy[i];
                if (nx >= 0 && ny >= 0 && nx < n && ny < m &&
                        maze[nx][ny] == 0 && !visited[nx][ny]) {
                    visited[nx][ny] = true;
                    q.add(new Cell(nx, ny));
                }
            }
        }
        return false;
    }

    static void printMaze() {
        for (int[] row : maze) {
            for (int cell : row) {
                System.out.print(cell + " ");
            }
            System.out.println();
        }
        System.out.println();
    }

    static void findAllPaths(int x, int y, int ex, int ey,
                             boolean[][] visited,
                             List<Cell> path) {

        if (x < 0 || y < 0 || x >= n || y >= m ||
                maze[x][y] == 1 || visited[x][y])
            return;

        visited[x][y] = true;
        path.add(new Cell(x, y));

        if (x == ex && y == ey) {
            allPaths.add(new ArrayList<>(path));
        } else {
            for (int i = 0; i < 4; i++) {
                findAllPaths(x + dx[i], y + dy[i], ex, ey, visited, path);
            }
        }

        path.remove(path.size() - 1);
        visited[x][y] = false;
    }

    static List<Cell> getSmallestPath() {
        List<Cell> smallest = allPaths.get(0);
        for (List<Cell> p : allPaths) {
            if (p.size() < smallest.size()) {
                smallest = p;
            }
        }
        return smallest;
    }

    static void printPath(List<Cell> path) {
        for (Cell c : path) {
            System.out.print("(" + c.x + "," + c.y + ") ");
        }
        System.out.println();
    }
}
