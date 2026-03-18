import java.util.*;

class Cell {
    int x, y;
    int heuristic;

    Cell(int x, int y, int heuristic) {
        this.x = x;
        this.y = y;
        this.heuristic = heuristic;
    }
}

public class BestFirstSearchMaze {

    static int manhattanDistance(int x1, int y1, int x2, int y2) {
        return Math.abs(x1 - x2) + Math.abs(y1 - y2);
    }

    
    static int[][] generateMaze(int rows, int cols) {
        Random rand = new Random();
        int[][] grid = new int[rows][cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                grid[i][j] = rand.nextInt(2); 
            }
        }

        return grid;
    }

    static void bestFirstSearch(int[][] grid, int startX, int startY, 
        int goalX, int goalY) {

        int rows = grid.length;
        int cols = grid[0].length;

        boolean[][] visited = new boolean[rows][cols];

        PriorityQueue<Cell> pq = new PriorityQueue<>(
                Comparator.comparingInt(c -> c.heuristic)
        );

        pq.add(new Cell(startX, startY,
                manhattanDistance(startX, startY, goalX, goalY)));

        while (!pq.isEmpty()) {

            Cell current = pq.poll();
            int x = current.x;
            int y = current.y;

            if (visited[x][y])
                continue;

            visited[x][y] = true;

            System.out.println("Visiting: (" + x + "," + y + 
                               ") Heuristic=" + current.heuristic);

            if (x == goalX && y == goalY) {
                System.out.println("🎉 Treasure Found!");
                return;
            }

            int[] dx = {-1, 1, 0, 0};
            int[] dy = {0, 0, -1, 1};

            for (int i = 0; i < 4; i++) {
                int nx = x + dx[i];
                int ny = y + dy[i];

                if (nx >= 0 && ny >= 0 && nx < rows && ny < cols &&
                        !visited[nx][ny] && grid[nx][ny] == 0) {

                    int h = manhattanDistance(nx, ny, goalX, goalY);
                    pq.add(new Cell(nx, ny, h));
                }
            }
        }

        System.out.println(" Treasure Not Found");
    }

    static void printMaze(int[][] grid) {
        System.out.println("\nMaze (0=Free, 1=Blocked):");
        for (int[] row : grid) {
            for (int cell : row) {
                System.out.print(cell + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {

        int rows = 4, cols = 4;
        int[][] grid = generateMaze(rows, cols);
        int startX = 0, startY = 0;
        int goalX = rows - 1, goalY = cols - 1;
        grid[startX][startY] = 0;
        grid[goalX][goalY] = 0;
        printMaze(grid);
        bestFirstSearch(grid, startX, startY, goalX, goalY);
    }
}
