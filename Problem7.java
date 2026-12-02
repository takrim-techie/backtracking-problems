class Problem7 {
    public static void printResult(boolean visited[][]) {
        for (int i = 0; i < visited.length; i++) {
            for (int j = 0; j < visited.length; j++) {
                System.out.print((visited[i][j] ? 1 : 0) + " ");
            }
            System.out.println();
        }
        System.out.println();
    }

    public static boolean isSafe(int maze[][], int row, int col, boolean visited[][]) {
        int N = maze.length;

        return (row >= 0 && row < N && col >= 0 && col < N && maze[row][col] == 1 && !visited[row][col]);
    }

    public static void findPath(int maze[][], int row, int col, boolean visited[][], String path) {
        int N = maze.length;

        if (!isSafe(maze, row, col, visited)) {
            return;
        }
        visited[row][col] = true;
        // base case
        if (row == N - 1 && col == N - 1) {
            printResult(visited);
            System.out.println(path);
            visited[row][col] = false;
            return;
        }

        // recursion
        // Up
        findPath(maze, row - 1, col, visited, path + "U ");
        // Down
        findPath(maze, row + 1, col, visited, path + "D ");
        // Left
        findPath(maze, row, col - 1, visited, path + "L ");
        // Right
        findPath(maze, row, col + 1, visited, path + "R ");

        // backtrack
        visited[row][col] = false;
    }

    public static void main(String args[]) {
        int maze[][] = {
                { 1, 0, 0, 0 },
                { 1, 1, 0, 1 },
                { 0, 1, 0, 0 },
                { 1, 1, 1, 1 }
        };

        int N = maze.length;

        findPath(maze, 0, 0, new boolean[N][N], "");
    }
}
