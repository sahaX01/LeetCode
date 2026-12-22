class Solution {
    int parent[];
    int rank[];
    int size[];

    // 1. Find ultimate parent with path compression
    public int find(int x) {
        if (parent[x] == x)
            return x;
        return find(parent[x]);
    }

    // 2. Union by Rank
    public void union(int a, int b) {
        int parA = find(a);
        int parB = find(b);

        // Already in the same component
        if (parA == parB)
            return;

        if (rank[parA] == rank[parB]) {
            parent[parB] = parA;
            rank[parA]++;
            updateSize(parA, parB);
        } else if (rank[parA] > rank[parB]) {
            parent[parB] = parA;
            updateSize(parA, parB);
        } else {
            parent[parA] = parB;
            updateSize(parB, parA);
        }
    }

    // 3. Update component size
    public void updateSize(int root, int child) {
        size[root] += size[child];
    }

    public int largestIsland(int[][] grid) {
        int n = grid.length;
        int total = n * n;

        parent = new int[total];
        rank = new int[total];
        size = new int[total];

        // 4. Initialize DSU
        for (int i = 0; i < total; i++) {
            parent[i] = i;
            size[i] = 1;
        }

        int dir[][] = {
                { 0, 1 }, { 0, -1 },
                { 1, 0 }, { -1, 0 }
        };

        // 5. Connect adjacent 1s
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {

                if (grid[i][j] == 1) {
                    int node = i * n + j;

                    for (int d = 0; d < 4; d++) {
                        int nx = i + dir[d][0];
                        int ny = j + dir[d][1];

                        if (nx >= 0 && ny >= 0 &&
                                nx < n && ny < n &&
                                grid[nx][ny] == 1) {

                            int neighbour = nx * n + ny;
                            union(node, neighbour);
                        }
                    }
                }
            }
        }

        int ans = 0;

        // 6. Try changing every 0 to 1
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {

                if (grid[i][j] == 0) {

                    HashSet<Integer> set = new HashSet<>();
                    int currentSize = 1;

                    for (int d = 0; d < 4; d++) {
                        int nx = i + dir[d][0];
                        int ny = j + dir[d][1];

                        if (nx >= 0 && ny >= 0 &&
                                nx < n && ny < n &&
                                grid[nx][ny] == 1) {

                            int neighbour = nx * n + ny;
                            int root = find(neighbour);

                            // 7. Count each island only once
                            if (set.add(root)) {
                                currentSize += size[root];
                            }
                        }
                    }

                    // 8. Update maximum island size
                    ans = Math.max(ans, currentSize);
                }
            }
        }

        // 9. All cells are already 1
        if (ans == 0) {
            return total;
        }

        return ans;
    }
}