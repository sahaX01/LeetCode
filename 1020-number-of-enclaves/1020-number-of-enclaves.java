class Solution {
    int m;
    int n;

    class Pair {
        int first;
        int second;

        public Pair(int i, int j) {
            first = i;
            second = j;
        }
    }

    public void bfs(int[][] grid, int vis[][], int i, int j) {
        Queue<Pair> q = new LinkedList<>();

        q.add(new Pair(i, j));
        vis[i][j] = 1; // Mark visited immediately

        int dir[][] = {
                { -1, 0 }, { 1, 0 }, { 0, 1 }, { 0, -1 }
        };

        while (!q.isEmpty()) {
            Pair curr = q.poll();

            int x = curr.first;
            int y = curr.second;

            for (int d = 0; d < 4; d++) {
                int nx = x + dir[d][0];
                int ny = y + dir[d][1];

                // Check valid boundary, land and unvisited
                if (nx >= 0 && ny >= 0 && nx < m && ny < n
                        && grid[nx][ny] == 1 && vis[nx][ny] == 0) {
                    vis[nx][ny] = 1;
                    q.add(new Pair(nx, ny));
                }
            }
        }
    }

    public int numEnclaves(int[][] grid) {
        m = grid.length;
        n = grid[0].length;

        int vis[][] = new int[m][n];

        // 1. Start BFS from all boundary land cells
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (i == 0 || i == m - 1 || j == 0 || j == n - 1) {
                    if (grid[i][j] == 1 && vis[i][j] == 0) {
                        bfs(grid, vis, i, j);
                    }
                }
            }
        }

        // 2. Count remaining unvisited land cells
        int count = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 1 && vis[i][j] == 0) {
                    count++;
                }
            }
        }

        return count;
    }
}