class Solution {
    class Pair {
        int first;
        int second;

        public Pair(int first, int second) {
            this.first = first;
            this.second = second;
        }
    }

    class Node {
        Pair first;
        int second;

        public Node(Pair first, int second) {
            this.first = first;
            this.second = second;
        }
    }

    public int orangesRotting(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        boolean vis[][] = new boolean[m][n];

        Queue<Node> q = new LinkedList<>();
        int ans = 0;
        // 1. Add all initially rotten oranges to the queue with time = 0 (Multi-source BFS).
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 2) {
                    q.add(new Node(new Pair(i, j), 0));
                    // 2. Mark initially rotten oranges as visited.
                    vis[i][j] = true;
                }
            }
        }
        int dir[][] = { { 0, 1 }, { 0, -1 }, { 1, 0 }, { -1, 0 } };

        // 3. Process the queue and explore all 4 directions (up, down, left, right).
        while (!q.isEmpty()) {
            Node curr = q.poll();
            int i = curr.first.first;
            int j = curr.first.second;
            int time = curr.second;
            ans = Math.max(ans, time); // 6. Update ans with the maximum time whenever a node is popped.

            for (int d = 0; d < 4; d++) {
                int dx = i + dir[d][0];
                int dy = j + dir[d][1];
                // 4. If a neighbor is inside the grid, unvisited and fresh (1), mark it visited.
                // 5. Add the newly rotten orange to the queue with time + 1.
                if (dx >= 0 && dy >= 0 && dx < m && dy < n && !vis[dx][dy] && grid[dx][dy] == 1) {
                    vis[dx][dy] = true;
                    q.add(new Node(new Pair(dx, dy), time + 1));

                }
            }
        }
        // 7. After BFS, if any fresh orange remains unvisited, return -1.
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 1 && !vis[i][j]) {
                    return -1;
                }
            }
        }
        // 8. Otherwise, return ans (minimum time required to rot all oranges).
        return ans;
    }
}